package com.demo.assignment.servlet;

import com.demo.assignment.dao.ProductStatDAO;
import com.demo.assignment.model.ProductStat;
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

@WebServlet("/productStat")
public class ProductStatServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/manageStaff/ProductStatInterface.jsp");
		dispatcher.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String startDateValue = request.getParameter("startDate");
		String endDateValue = request.getParameter("endDate");
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

		request.setAttribute("startDateValue", startDateValue);
		request.setAttribute("endDateValue", endDateValue);

		try {
			Date startDate = dateFormat.parse(startDateValue);
			Date endDate = dateFormat.parse(endDateValue);

			if (startDate.after(endDate)) {
				request.setAttribute("error", "Ngày bắt đầu không được lớn hơn ngày kết thúc.");
			} else {
				ProductStatDAO productStatDAO = new ProductStatDAO();
				List<ProductStat> stats = productStatDAO.getProductStat(startDate, endDate);

				request.setAttribute("lstProductStat", stats);
				request.setAttribute("hasProductStatResult", true);
				if (stats == null || stats.isEmpty()) {
					request.setAttribute("emptyMessage", "Không có dữ liệu thống kê cho khoảng thời gian đã chọn.");
				} else {
					double totalRevenue = stats.stream()
							.map(ProductStat::getTotalRevenue)
							.filter(value -> value != null)
							.mapToDouble(Double::doubleValue)
							.sum();
					request.setAttribute("totalProductRevenue", totalRevenue);
				}
			}
		} catch (ParseException | IllegalArgumentException e) {
			request.setAttribute("error", "Vui lòng chọn khoảng thời gian hợp lệ.");
		}

		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/manageStaff/ProductStatInterface.jsp");
		dispatcher.forward(request, response);
	}
}
