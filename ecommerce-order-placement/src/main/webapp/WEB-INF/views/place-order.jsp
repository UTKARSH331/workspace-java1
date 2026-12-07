<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Place Order</title>
    <style>
        body{font-family:Arial,sans-serif;background:#f4f6f9;margin:0;padding:35px}
        .container{max-width:560px;margin:auto;background:white;padding:28px;border-radius:9px;box-shadow:0 2px 12px #0001}
        h2{color:#173b63;margin-top:0} label{display:block;margin-top:14px;font-weight:bold}
        input,textarea{width:100%;box-sizing:border-box;padding:10px;margin-top:6px;border:1px solid #bbb;border-radius:4px}
        button{margin-top:20px;padding:11px 18px;background:#173b63;color:white;border:0;border-radius:4px;cursor:pointer}
        .error{color:#b00020;background:#fff0f0;padding:10px;border-radius:4px}
        a{color:#173b63}
    </style>
</head>
<body>
<div class="container">
    <h2>Place Your Order</h2>
    <p class="error">${errorMessage}</p>
    <form action="${pageContext.request.contextPath}/place-order" method="post">
        <label>Customer Name</label>
        <input type="text" name="customerName" value="${order.customerName}" required maxlength="100">

        <label>Mobile Number</label>
        <input type="tel" name="mobileNumber" value="${order.mobileNumber}" required maxlength="15">

        <label>Product Name</label>
        <input type="text" name="productName" value="${order.productName}" required maxlength="150">

        <label>Quantity</label>
        <input type="number" name="quantity" value="${order.quantity}" min="1" required>

        <label>Delivery Address</label>
        <textarea name="deliveryAddress" rows="3" maxlength="500" required>${order.deliveryAddress}</textarea>

        <button type="submit">Place Order</button>
    </form>
    <p><a href="${pageContext.request.contextPath}/track-order">Track an existing order</a></p>
</div>
</body>
</html>
