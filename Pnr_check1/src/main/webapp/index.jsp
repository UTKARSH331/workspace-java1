 ```jsp
<!DOCTYPE html>
<html>
<head>
    <title>PNR Check Form</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f5f9;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 60px auto;
            padding: 30px;
            background-color: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #1e3a5f;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-bottom: 7px;
            font-weight: bold;
            color: #333;
        }

        input[type="text"],
        input[type="date"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 6px;
            box-sizing: border-box;
        }

        input:focus {
            outline: none;
            border-color: #2874a6;
        }

        input[type="submit"] {
            width: 100%;
            padding: 12px;
            background-color: #2874a6;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #1b4f72;
        }
    </style>
</head>

<body>

    <div class="container">

        <h2>Train Passenger Details</h2>

        <form action="bookingTicket" method="post">

            <label>To:</label>
            <input type="text" name="to" required>

            <label>From:</label>
            <input type="text" name="from" required>

            <label>Passenger Name:</label>
            <input type="text" name="paxName" required>

            <label>Date of Birth:</label>
            <input type="date" name="dob" required>

            <label>Train Name:</label>
            <input type="text" name="trainName" required>

            <input type="submit" value="Book Ticket">

        </form>

    </div>

</body>
</html>
```