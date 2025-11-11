package com.demo.assignment.dao;

import com.demo.assignment.model.TransactionStatOfProduct;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransactionStatOfProductDAO extends DAO{

    public TransactionStatOfProductDAO() {
        super();
    }

    public List<TransactionStatOfProduct> getTransactionStatOfProduct(Date startDate, Date endDate, Integer idProduct) {
        if (startDate == null || endDate == null || idProduct == null) {
            throw new IllegalArgumentException("startDate, endDate, idProduct không được null");
        }

        String sql =
                "SELECT COALESCE(m.name, 'Không xác định') AS customer_name, " +
                "       detail.quantity                     AS quantity, " +
                "       detail.unitprice                    AS unit_price, " +
                "       inv.date                            AS buy_date, " +
                "       inv.type                            AS transaction_type, " +
                "       detail.quantity * detail.unitprice  AS total_money " +
                "FROM tblinvoicedetail detail " +
                "JOIN tblinvoice inv ON detail.tblinvoiceid = inv.id " +
                "LEFT JOIN tbldirectinvoice di ON inv.id = di.tblinvoiceid " +
                "LEFT JOIN tblonlineinvoice oi ON inv.id = oi.tblinvoiceid " +
                "LEFT JOIN tblmember m ON m.id = COALESCE(di.tblcustomerid, oi.tblcustomerid) " +
                "WHERE detail.tblproductid = ? " +
                "  AND inv.date BETWEEN ? AND ? " +
                "  AND (di.tblinvoiceid IS NOT NULL OR oi.tblinvoiceid IS NOT NULL) " +
                "ORDER BY inv.date ASC";

        List<TransactionStatOfProduct> result = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProduct);
            ps.setTimestamp(2, new Timestamp(startDate.getTime()));
            ps.setTimestamp(3, new Timestamp(endDate.getTime()));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TransactionStatOfProduct transaction = new TransactionStatOfProduct();
                    transaction.setCustomerName(rs.getString("customer_name"));
                    transaction.setAmount(rs.getInt("quantity"));
                    transaction.setBuyDate(rs.getTimestamp("buy_date"));
                    transaction.setUnitPrice(rs.getDouble("unit_price"));
                    transaction.setTotal(rs.getDouble("total_money"));
                    transaction.setType(rs.getString("transaction_type"));
                    result.add(transaction);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Không thể lấy thống kê giao dịch của sản phẩm", e);
        }

        return result;
    }
}
