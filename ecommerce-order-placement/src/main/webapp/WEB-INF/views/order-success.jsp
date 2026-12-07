<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Successful</title>
    <style>
        body{font-family:Arial,sans-serif;background:#f4f6f9;padding:35px}
        .container{max-width:560px;margin:auto;background:white;padding:28px;border-radius:9px}
        h2{color:#176b3a}.order-id{font-size:22px;font-weight:bold;color:#173b63}
        a{color:#173b63}
    </style>
</head>
<body>
<div class="container">
    <h2>Order placed successfully!</h2>
    <p>Your Order ID is:</p>
    <p class="order-id">${order.orderId}</p>
    <p>Please save this Order ID to track your order.</p>
    <p><a href="${pageContext.request.contextPath}/track-order">Track Order</a></p>
    <p><a href="${pageContext.request.contextPath}/">Place another order</a></p>
</div>
</body>
</html>
