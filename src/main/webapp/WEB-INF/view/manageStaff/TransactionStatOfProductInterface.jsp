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
    <title>Thống kê giao dịch sản phẩm</title>
    <style>
        html, body {
            height: 100%;
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            background-color: #ffffff;
            padding-bottom: 64px;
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
            margin-top: 28px;
            gap: 16px;
        }
        h1 {
            font-size: 32px;
            font-weight: 600;
            margin: 0;
            color: #000000;
        }
        .filters {
            display: flex;
            gap: 160px;
            font-size: 18px;
        }
        .filters span {
            display: inline-block;
        }
        table {
            width: 100%;
            max-width: 960px;
            border-collapse: collapse;
            margin-top: 24px;
            font-size: 16px;
        }
        thead {
            background-color: #2f67c8;
            color: #ffffff;
        }
        th, td {
            border: 1px solid #2f67c8;
            padding: 12px 16px;
            text-align: left;
        }
        tbody tr:nth-child(even) {
            background-color: #ffffff;
        }
        tbody td.numeric, tfoot td.numeric {
            text-align: right;
        }
        tfoot td {
            font-weight: 600;
            background-color: #ffffff;
            color: #000000;
        }
        tfoot td.total-label {
            text-align: center;
        }
        .message {
            margin-top: 24px;
            font-size: 16px;
            color: #c0392b;
        }
        .empty-state {
            margin-top: 24px;
            font-size: 18px;
            color: #555555;
        }
    </style>
</head>
<body>
<div class="page-wrapper">
    <a href="javascript:history.back()" class="back-link">&lt; Quay lại</a>
    <div class="content">
        <h1>Thống kê giao dịch <c:out value="${productName}" default="mặt hàng"/></h1>
        <div class="filters">
            <span>Ngày bắt đầu&nbsp;
                <strong>
                    <c:choose>
                        <c:when test="${not empty startDate}">
                            <fmt:formatDate value="${startDate}" pattern="dd/MM/yyyy"/>
                        </c:when>
                        <c:otherwise>-</c:otherwise>
                    </c:choose>
                </strong>
            </span>
            <span>Ngày kết thúc&nbsp;
                <strong>
                    <c:choose>
                        <c:when test="${not empty endDate}">
                            <fmt:formatDate value="${endDate}" pattern="dd/MM/yyyy"/>
                        </c:when>
                        <c:otherwise>-</c:otherwise>
                    </c:choose>
                </strong>
            </span>
        </div>
        <c:if test="${not empty error}">
            <div class="message">${error}</div>
        </c:if>
        <c:if test="${empty error}">
            <c:if test="${not empty transactions}">
                <table>
                    <thead>
                    <tr>
                        <th>TT</th>
                        <th>Tên khách hàng</th>
                        <th>Số lượng</th>
                        <th>Ngày mua</th>
                        <th>Hình thức</th>
                        <th>Đơn giá (VNĐ)</th>
                        <th>Tổng tiền (VNĐ)</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="transaction" items="${transactions}" varStatus="loop">
                        <tr>
                            <td>${loop.index + 1}</td>
                            <td><c:out value="${transaction.customerName}" default="(Không tên)"/></td>
                            <td class="numeric"><c:out value="${transaction.amount}" default="0"/></td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty transaction.buyDate}">
                                        <fmt:formatDate value="${transaction.buyDate}" pattern="dd/MM/yyyy HH:mm:ss"/>
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </td>
                            <td><c:out value="${transaction.type}" default="-"/></td>
                            <td class="numeric"><fmt:formatNumber value="${transaction.unitPrice}" type="number" pattern="#,##0"/></td>
                            <td class="numeric"><fmt:formatNumber value="${transaction.total}" type="number" pattern="#,##0"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                    <tfoot>
                    <tr>
                        <td colspan="6" class="total-label">Tổng</td>
                        <td class="numeric"><fmt:formatNumber value="${totalAmount}" type="number" pattern="#,##0"/></td>
                    </tr>
                    </tfoot>
                </table>
            </c:if>
            <c:if test="${empty transactions}">
                <div class="empty-state">Không có giao dịch nào trong khoảng thời gian đã chọn.</div>
            </c:if>
        </c:if>
    </div>
</div>
</body>
</html>
