<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng ký người dùng</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #ffffff;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .register-container {
            border: 1px solid #1a4fa3;
            padding: 30px 50px;
            border-radius: 4px;
            width: 500px;
        }

        h2 {
            text-align: center;
            margin-bottom: 30px;
        }

        form {
            display: flex;
            flex-direction: column;
            gap: 15px;
        }

        label {
            display: inline-block;
            width: 120px;
        }

        input {
            padding: 6px;
            width: calc(100% - 130px);
            border: 1px solid #1a4fa3;
            border-radius: 3px;
        }

        .form-group {
            display: flex;
            align-items: center;
        }

        button {
            background-color: #3367d6;
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 3px;
            cursor: pointer;
            align-self: center;
            font-size: 15px;
        }

        button:hover {
            background-color: #2851a3;
        }

        .button-group {
            display: flex;
            gap: 10px;
            justify-content: center;
        }

        .btn-login {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 3px;
            cursor: pointer;
            font-size: 15px;
            text-decoration: none;
            display: inline-block;
        }

        .btn-login:hover {
            background-color: #218838;
        }

        .alert {
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 4px;
            text-align: center;
        }

        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .alert-error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
    </style>
</head>
<body>
<div class="register-container">
    <h2>Đăng ký người dùng</h2>
    
    <% if (request.getAttribute("success") != null) { %>
        <div class="alert alert-success">
            <%= request.getAttribute("success") %>
        </div>
    <% } %>
    
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>
    
    <form action="register" method="post">
        <div class="form-group">
            <label for="username">Tên đăng nhập</label>
            <input type="text" id="username" name="username" required>
        </div>

        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input type="password" id="password" name="password" required>
        </div>

        <div class="form-group">
            <label for="name">Họ tên</label>
            <input type="text" id="name" name="name">
        </div>

        <div class="form-group">
            <label for="location">Địa chỉ</label>
            <input type="text" id="location" name="location">
        </div>

        <div class="form-group">
            <label for="birth">Ngày sinh</label>
            <input type="date" id="birth" name="birth">
        </div>

        <div class="form-group">
            <label for="email">Email</label>
            <input type="email" id="email" name="email">
        </div>

        <div class="form-group">
            <label for="phone">Số điện thoại</label>
            <input type="text" id="phone" name="phone">
        </div>

        <div class="button-group">
            <button type="button" onclick="history.back()">Quay lại</button>
            <button type="submit">Đăng ký</button>
        </div>
    </form>
</div>
</body>
</html>
