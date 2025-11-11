<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 11/10/2025
  Time: 3:14 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thống kê mặt hàng</title>
    <style>
        html, body {
            height: 100%;
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            background-color: #ffffff;
            padding-bottom: 64px;
        }
        .message {
            margin-bottom: 24px;
            font-size: 16px;
            color: #c0392b;
        }
        .table-wrapper {
            width: 100%;
            max-width: 960px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 16px;
        }
        thead {
            background-color: #3b6ec6;
            color: #ffffff;
        }
        tfoot td {
            background-color: #ffffff;
            color: #000000;
            font-weight: 600;
        }
        tfoot td.total-label {
            text-align: center;
        }
        th, td {
            padding: 12px 16px;
            border: 1px solid #d6dff5;
            font-size: 16px;
        }
        th {
            text-align: left;
        }
        tbody tr:nth-child(even) {
            background-color: #ffffff;
        }
        tbody tr.link-row {
            cursor: pointer;
            transition: background-color 0.2s ease;
        }
        tbody tr.link-row:hover {
            background-color: #f3f6fe;
        }
        tbody td.numeric {
            text-align: right;
        }
        .empty-state {
            margin-top: 32px;
            font-size: 18px;
            color: #555555;
        }
        .page-wrapper {
            box-sizing: border-box;
            height: 100%;
            padding: 32px 48px;
        }
        .back-link {
            color: #2f67c8;
            text-decoration: none;
            font-size: 16px;
        }
        .back-link:hover {
            text-decoration: underline;
        }
        .content {
            display: flex;
            flex-direction: column;
            align-items: center;
            margin-top: 32px;
        }
        h1 {
            font-size: 36px;
            font-weight: 600;
            margin: 0 0 48px;
            color: #000000;
        }
        .filters {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 48px;
            margin-bottom: 16px;
        }
        .fields-row {
            display: flex;
            gap: 72px;
            align-items: flex-end;
        }
        .field {
            display: flex;
            flex-direction: column;
            gap: 12px;
        }
        .filters .btn-primary {
            align-self: center;
        }
        .field label {
            font-size: 18px;
            font-weight: 500;
            color: #000000;
        }
        .field input[type="date"] {
            padding: 10px 12px;
            font-size: 16px;
            border: 1px solid #9fb3d3;
            border-radius: 2px;
            width: 200px;
        }
        .btn-primary {
            background-color: #3b6ec6;
            color: #ffffff;
            border: none;
            padding: 16px 56px;
            font-size: 18px;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn-primary:hover {
            background-color: #2e5cad;
        }
    </style>
</head>
<body>
<div class="page-wrapper">
    <a href="chooseReport" class="back-link">&lt; Quay lại</a>
    <div class="content">
        <h1>Thống kê mặt hàng</h1>
        <form id="filters" class="filters" action="productStat" method="post">
            <div class="fields-row">
                <div class="field">
                    <label for="startDate">Ngày bắt đầu</label>
                    <input type="date" id="startDate" name="startDate" placeholder="dd/mm/yyyy"
                           value="${startDateValue}">
                </div>
                <div class="field">
                    <label for="endDate">Ngày kết thúc</label>
                    <input type="date" id="endDate" name="endDate" placeholder="dd/mm/yyyy"
                           value="${endDateValue}">
                </div>
            </div>
            <button type="submit" class="btn-primary">Thống kê</button>
        </form>
        <c:if test="${not empty error}">
            <div class="message">${error}</div>
        </c:if>
        <c:if test="${not empty lstProductStat}">
            <div class="table-wrapper">
                <table>
                    <thead>
                    <tr>
                        <th>STT</th>
                        <th>Mặt hàng</th>
                        <th>Số lượng bán</th>
                        <th>Doanh thu (VNĐ)</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="product" items="${lstProductStat}" varStatus="loop">
                        <c:url var="transactionUrl" value="transactionStatOfProduct">
                            <c:param name="productId" value="${product.id}"/>
                            <c:param name="productName" value="${product.name}"/>
                            <c:param name="startDate" value="${startDateValue}"/>
                            <c:param name="endDate" value="${endDateValue}"/>
                        </c:url>
                        <tr class="link-row" onclick="window.location.href='${transactionUrl}'">
                            <td>${loop.index + 1}</td>
                            <td><c:out value="${product.name}" default="(Không tên)"/></td>
                            <td class="numeric"><c:out value="${product.amountSell}" default="0"/></td>
                            <td class="numeric"><fmt:formatNumber value="${product.totalRevenue}" type="number" pattern="#,##0"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                    <tfoot>
                    <tr>
                        <td colspan="3" class="total-label">Tổng</td>
                        <td class="numeric">
                            <fmt:formatNumber value="${totalProductRevenue}" type="number" pattern="#,##0"/>
                        </td>
                    </tr>
                    </tfoot>
                </table>
            </div>
        </c:if>
        <c:if test="${hasProductStatResult and (empty lstProductStat or not empty emptyMessage)}">
            <div class="empty-state">
                <c:out value="${emptyMessage}" default="Không có dữ liệu thống kê cho khoảng thời gian đã chọn."/>
            </div>
        </c:if>
    </div>
</div>
</body>
</html>
