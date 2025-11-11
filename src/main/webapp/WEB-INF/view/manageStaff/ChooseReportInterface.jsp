<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/10/2025
  Time: 3:14 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Xem báo cáo</title>
    <style>
        html, body {
            height: 100%;
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            background-color: #ffffff;
        }
        .container {
            box-sizing: border-box;
            height: 100%;
            padding: 20px;
            border: 2px solid #2f67c8;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
        }
        h1 {
            margin-top: -60px;
            margin-bottom: 60px;
            font-size: 32px;
            font-weight: 600;
            color: #000;
        }
        .actions {
            display: flex;
            gap: 16px;
        }
        .btn-primary {
            background-color: #3b6ec6;
            color: #fff;
            border: none;
            padding: 14px 36px;
            font-size: 18px;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
        }
        .btn-primary:hover {
            background-color: #2e5cad;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Xem báo cáo</h1>
    <div class="actions">
        <a href="manage" class="btn-primary">Quay lại</a>
        <a href="productStat" class="btn-primary">Thống kê mặt hàng</a>
    </div>
</div>
</body>
</html>
