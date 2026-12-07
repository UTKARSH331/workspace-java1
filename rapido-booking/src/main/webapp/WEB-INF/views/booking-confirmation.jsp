
<!DOCTYPE html>
<html>
<head>
    <title>Booking Confirmation</title>
</head>
<body>

    <h2>Rapido Booking Confirmation</h2>

    <h3>${booking.message}</h3>

    <p>Booking ID: ${booking.bookingId}</p>

    <p>Customer Name: ${booking.customerName}</p>

    <p>Driver Name: ${booking.driverName}</p>

    <p>Booking Status: ${booking.bookingStatus}</p>

    <a href="${pageContext.request.contextPath}/">
        Book Another Ride
    </a>

</body>
</html>
