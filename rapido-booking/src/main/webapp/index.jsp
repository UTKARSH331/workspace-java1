
<!DOCTYPE html>
<html>
<head>
    <title>Rapido Booking</title>
</head>
<body>

    <h2>Rapido Booking</h2>

    <form action="${pageContext.request.contextPath}/booking/book"
          method="post">

        Customer Name:
        <input type="text" name="customerName" required/>
        <br><br>

        Pickup Location:
        <input type="text" name="pickupLocation" required/>
        <br><br>

        Drop Location:
        <input type="text" name="dropLocation" required/>
        <br><br>

        Vehicle Type:
        <input type="text" name="vehicleType" required/>
        <br><br>

        Estimated Fare:
        <input type="text" name="estimatedFare" required/>
        <br><br>

        <input type="submit" value="Book Ride"/>

    </form>

</body>
</html>
