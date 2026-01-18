<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Failed</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&family=Poppins:wght@300;500;700&display=swap');

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #000000, #1a0000);
            font-family: 'Poppins', sans-serif;
        }

        .card {
            background: rgba(255, 255, 255, 0.08);
            backdrop-filter: blur(15px);
            border-radius: 20px;
            padding: 40px;
            width: 100%;
            max-width: 500px;
            text-align: center;
            border: 1px solid rgba(255, 0, 0, 0.3);
            box-shadow: 0 0 40px rgba(255, 0, 0, 0.4);
            animation: fadeIn 0.7s ease;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        h2 {
            font-family: 'Orbitron', sans-serif;
            color: #ff4d4d;
            letter-spacing: 3px;
            margin-bottom: 15px;
            text-shadow: 0 0 10px red;
        }

        p {
            color: #fff;
            font-size: 15px;
            margin-bottom: 25px;
        }

        .btn {
            display: inline-block;
            padding: 14px 24px;
            background: linear-gradient(90deg, #ff4d4d, #ff0000);
            border-radius: 10px;
            color: #000;
            font-weight: 800;
            text-decoration: none;
            text-transform: uppercase;
            transition: 0.3s;
            box-shadow: 0 0 20px rgba(255,0,0,0.4);
        }

        .btn:hover {
            background: #fff;
            color: #000;
            box-shadow: 0 0 30px red;
            transform: scale(1.05);
        }
    </style>
</head>
<body>

<div class="card">
    <h2>Registration Failed</h2>
    <p>❌ Something went wrong while booking your service.<br>
       Please try again or contact support.</p>

    <a href="index.jsp" class="btn">Try Again</a>
</div>

</body>
</html>
