<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
    <style>
        body {
            background: linear-gradient(120deg, #e0eafc 0%, #cfdef3 100%);
            font-family: 'Segoe UI', Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        .login-container {
            width: 370px;
            max-width: 95vw;
            margin: 70px auto;
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 6px 24px rgba(0, 0, 0, 0.12);
            padding: 36px 38px 30px 38px;
        }
        .login-container h2 {
            text-align: center;
            color: #0072c6;
            margin-bottom: 28px;
            font-weight: 500;
            font-size: 2rem;
            letter-spacing: 1px;
        }
        .login-container label {
            display: block;
            margin-bottom: 7px;
            color: #333;
            font-size: 15px;
            font-weight: 500;
            letter-spacing: 0.5px;
        }
        .login-container input[type="text"], .login-container input[type="password"] {
            width: 100%;
            padding: 11px 13px;
            margin-bottom: 20px;
            border: 1px solid #b6c7d6;
            border-radius: 5px;
            font-size: 16px;
            background: #f7fbff;
            transition: border 0.2s;
        }
        .login-container input[type="text"]:focus, .login-container input[type="password"]:focus {
            border-color: #0072c6;
            outline: none;
        }
        .login-container input[type="submit"] {
            width: 100%;
            background: linear-gradient(90deg, #0072c6 60%, #005fa3 100%);
            color: #fff;
            border: none;
            padding: 13px 0;
            border-radius: 5px;
            font-size: 17px;
            font-weight: 600;
            cursor: pointer;
            box-shadow: 0 2px 8px rgba(0, 114, 198, 0.09);
            transition: background 0.2s;
            margin-top: 8px;
        }
        .login-container input[type="submit"]:hover {
            background: linear-gradient(90deg, #005fa3 60%, #0072c6 100%);
        }
        .register-link {
            display: block;
            text-align: center;
            margin-top: 22px;
            color: #0072c6;
            text-decoration: none;
            font-size: 15px;
            font-weight: 500;
            transition: text-decoration 0.2s;
        }
        .register-link:hover {
            text-decoration: underline;
        }
        .error-message {
            color: #d8000c;
            background: #ffd2d2;
            padding: 10px 12px;
            border-radius: 5px;
            margin-bottom: 18px;
            text-align: center;
            font-size: 15px;
            font-weight: 500;
            box-shadow: 0 1px 4px rgba(216, 0, 12, 0.06);
        }
        .alert {
            background-color: #e0f7fa;
            color: #0072c6;
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 5px;
            text-align: center;
            font-weight: bold;
        }
        @media (max-width: 500px) {
            .login-container {
                padding: 18px 8vw;
            }
        }
    </style>
    <script>
        history.pushState(null, null, location.href);
        window.onpopstate = function () {
            history.go(1);
        };
    </script>
</head>
<body>
    <div class="login-container">

        <%
            String logoutMessage = (String) session.getAttribute("logoutMessage");
            if (logoutMessage != null) {
        %>
            <div class="error-message">
                <%= logoutMessage %>
            </div>
        <%
                session.removeAttribute("logoutMessage");
            }
        %>

        <h2>User Login</h2>

        <% 
            String error = (String) request.getAttribute("error");
            String username = (String) request.getAttribute("username");
            if (error != null) { 
        %>
            <div class="error-message"><%= error %></div>
        <% } %>

        <form method="post" action="LoginServlet">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" required value="<%= username != null ? username : "" %>" />
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required />
            <input type="submit" value="Login" />
        </form>

        <a class="register-link" href="register.jsp">New user? Register here</a>
    </div>
</body>
</html>
