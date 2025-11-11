package com.demo.assignment.servlet;

import com.demo.assignment.dao.TransactionStatOfProductDAO;
import com.demo.assignment.model.TransactionStatOfProduct;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@WebServlet("/transactionStatOfProduct")
public class TransactionStatOfProductServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String productIdValue = request.getParameter("productId");
		String startDateValue = request.getParameter("startDate");
		String endDateValue = request.getParameter("endDate");
		String productName = Optional.ofNullable(request.getParameter("productName")).orElse("");

		request.setAttribute("productName", productName);
		request.setAttribute("startDateValue", startDateValue);
		request.setAttribute("endDateValue", endDateValue);

		if (productIdValue == null || productIdValue.isBlank()
				|| startDateValue == null || startDateValue.isBlank()
				|| endDateValue == null || endDateValue.isBlank()) {
			request.setAttribute("error", "Thiếu tham số thống kê bắt buộc.");
		} else {
			try {
				Integer productId = Integer.parseInt(productIdValue);
				SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd");
				parser.setLenient(false);
				Date startDate = parser.parse(startDateValue);
				Date endDate = parser.parse(endDateValue);

				if (startDate.after(endDate)) {
					request.setAttribute("error", "Ngày bắt đầu không được lớn hơn ngày kết thúc.");
				} else {
					TransactionStatOfProductDAO dao = new TransactionStatOfProductDAO();
					List<TransactionStatOfProduct> transactions =
							dao.getTransactionStatOfProduct(startDate, endDate, productId);

					request.setAttribute("transactions", transactions);
					request.setAttribute("totalAmount", transactions.stream()
							.map(TransactionStatOfProduct::getTotal)
							.filter(value -> value != null)
							.mapToDouble(Double::doubleValue)
							.sum());
					request.setAttribute("productId", productId);
					request.setAttribute("startDate", startDate);
					request.setAttribute("endDate", endDate);
				}
			} catch (NumberFormatException e) {
				request.setAttribute("error", "Mã sản phẩm không hợp lệ.");
			} catch (ParseException e) {
				request.setAttribute("error", "Định dạng ngày không hợp lệ.");
			}
		}

		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/manageStaff/TransactionStatOfProductInterface.jsp");
		dispatcher.forward(request, response);
	}
}
