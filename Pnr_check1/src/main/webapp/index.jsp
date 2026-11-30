```jsp
<!DOCTYPE html>
<html>
<head>
    <title>PNR Check Form</title>
</head>
<body>

    <h2>Train Passenger Details</h2>

    <form action="bookingTicket" method="post">

        To: <input type="text" name="to" /><br><br>

        From: <input type="text" name="from" /><br><br>

        Passenger Name: <input type="text" name="paxName" /><br><br>

        Date of Birth: <input type="date" name="dob" /><br><br>

        Train Name: <input type="text" name="trainName" /><br><br>

        <input type="submit" value="Book ticket" />

    </form>

</body>
</html>
```