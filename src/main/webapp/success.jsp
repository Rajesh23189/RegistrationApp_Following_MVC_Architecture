<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&family=Poppins:wght@300;500;700&display=swap');

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #000000, #001a1a);
            font-family: 'Poppins', sans-serif;
        }

        .card {
            background: rgba(255, 255, 255, 0.08);
            backdrop-filter: blur(15px);
            border-radius: 24px;
            padding: 40px;
            width: 100%;
            max-width: 520px;
            text-align: center;
            border: 1px solid rgba(0, 255, 200, 0.3);
            box-shadow: 0 0 45px rgba(0, 255, 200, 0.4);
            animation: popIn 0.7s ease;
        }

        @keyframes popIn {
            from { opacity: 0; transform: scale(0.9); }
            to { opacity: 1; transform: scale(1); }
        }

        h2 {
            font-family: 'Orbitron', sans-serif;
            color: #00fbff;
            letter-spacing: 3px;
            margin-bottom: 15px;
            text-shadow: 0 0 12px #00fbff;
        }

        p {
            color: #fff;
            font-size: 15px;
            margin-bottom: 25px;
        }

        .success-icon {
            font-size: 60px;
            color: #00ff9c;
            margin-bottom: 15px;
            text-shadow: 0 0 15px #00ff9c;
        }

        .btn {
            display: inline-block;
            padding: 14px 28px;
            background: linear-gradient(90deg, #00fbff, #00ff9c);
            border-radius: 12px;
            color: #000;
            font-weight: 900;
            text-decoration: none;
            text-transform: uppercase;
            transition: 0.3s;
            box-shadow: 0 0 25px rgba(0,255,200,0.5);
        }

        .btn:hover {
            background: #fff;
            color: #000;
            box-shadow: 0 0 35px #00fbff;
            transform: scale(1.05);
        }
    </style>
</head>
<body>

<div class="card">
    <div class="success-icon">✅</div>
    <h2>Booking Confirmed</h2>
    <p>Your garage service appointment has been successfully registered.<br>
       Our team will contact you shortly.</p>
    <%
       String name = (String)session.getAttribute("fullname");
    %>
    <h2>Hey <%= name %> you have register to this web app</h2>
    <a href="index.html" class="btn">Book Another Slot</a>
</div>

</body>
</html>
