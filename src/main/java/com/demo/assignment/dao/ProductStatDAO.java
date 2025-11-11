package com.demo.assignment.dao;

import com.demo.assignment.model.ProductStat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ProductStatDAO extends DAO{
    public ProductStatDAO() {
        super();
    }

    public List<ProductStat> getProductStat(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("startDate và endDate không được null");
        }

        List<ProductStat> productStats = new ArrayList<>();
        String query =
                "SELECT p.id, p.name, " +
                        "SUM(i.quantity) AS total_quantity, " +
                        "SUM(i.quantity * i.unitprice) AS total_revenue " +
                "FROM tblproduct p " +
                "JOIN tblinvoicedetail i ON p.id = i.tblproductid " +
                "JOIN tblinvoice inv ON i.tblinvoiceid = inv.id " +
                "WHERE inv.date BETWEEN ? AND ? " +
                "GROUP BY p.id, p.name " +
                "ORDER BY total_revenue DESC";

        try (PreparedStatement preparedStatement = con.prepareStatement(query)) {
            preparedStatement.setDate(1, new java.sql.Date(startDate.getTime()));
            preparedStatement.setDate(2, new java.sql.Date(endDate.getTime()));

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    ProductStat productStat = new ProductStat();
                    productStat.setId(resultSet.getInt("id"));
                    productStat.setName(resultSet.getString("name"));
                    productStat.setAmountSell(resultSet.getInt("total_quantity"));
                    productStat.setTotalRevenue(resultSet.getDouble("total_revenue"));
                    productStats.add(productStat);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Không thể lấy thống kê mặt hàng", e);
        }

        return productStats;
    }
}
