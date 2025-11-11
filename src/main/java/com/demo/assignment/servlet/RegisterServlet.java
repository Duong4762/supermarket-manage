package com.demo.assignment.servlet;

import com.demo.assignment.dao.CustomerDAO;
import com.demo.assignment.model.Customer;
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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/generalSystem/RegisterInterface.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String location = request.getParameter("location");
        String birth = request.getParameter("birth");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        Customer customer = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date birthDate = sdf.parse(birth);
            customer = new Customer(0, name, username, password, birthDate, location, email, phone);
        } catch (ParseException e) {
            System.out.println("❌ Lỗi định dạng ngày sinh: " + e.getMessage());
            request.setAttribute("error", "Định dạng ngày sinh không hợp lệ!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/generalSystem/RegisterInterface.jsp");
            dispatcher.forward(request, response);
            return;
        }

        CustomerDAO dao = new CustomerDAO();
        boolean success = dao.register(customer);

        if (success) {
            System.out.println("✅ Đăng ký thành công cho user: " + username);
            request.setAttribute("success", "Đăng ký thành công! Bạn có thể đăng nhập ngay bây giờ.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/generalSystem/RegisterInterface.jsp");
            dispatcher.forward(request, response);
        } else {
            System.out.println("⚠️ Đăng ký thất bại cho user: " + username);
            request.setAttribute("error", "Đăng ký thất bại, vui lòng thử lại!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/generalSystem/RegisterInterface.jsp");
            dispatcher.forward(request, response);
        }
    }
}
