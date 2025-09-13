<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>User Registration</title>
<meta charset="UTF-8">
<meta name="viewport" content="width=350, initial-scale=1">

<style>
body {
	background: linear-gradient(120deg, #e0eafc 0%, #cfdef3 100%);
	font-family: 'Segoe UI', Arial, sans-serif;
	margin: 0;
	padding: 0;
}

.register-container {
	width: 370px;
	max-width: 95vw;
	margin: 70px auto;
	background: #fff;
	border-radius: 10px;
	box-shadow: 0 6px 24px rgba(0, 0, 0, 0.12);
	padding: 36px 38px 30px 38px;
}

.register-container h2 {
	text-align: center;
	color: #0072c6;
	margin-bottom: 28px;
	font-weight: 500;
	font-size: 2rem;
	letter-spacing: 1px;
}

.register-container label {
	display: block;
	margin-bottom: 7px;
	color: #333;
	font-size: 15px;
	font-weight: 500;
	letter-spacing: 0.5px;
}

.register-container input[type="text"], .register-container input[type="password"]
	{
	width: 100%;
	padding: 11px 13px;
	margin-bottom: 20px;
	border: 1px solid #b6c7d6;
	border-radius: 5px;
	font-size: 16px;
	background: #f7fbff;
	transition: border 0.2s;
}

.register-container input[type="text"]:focus, .register-container input[type="password"]:focus
	{
	border-color: #0072c6;
	outline: none;
}

.register-container input[type="submit"] {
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

.register-container input[type="submit"]:hover {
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

@media ( max-width : 500px) {
	.register-container {
		padding: 18px 8vw;
	}
}
</style>

<script>
		function validateRegisterForm() {
			var name = document.getElementById("name").value.trim();
			var username = document.getElementById("username").value.trim();
			var password = document.getElementById("password").value;
			var errorDiv = document.getElementById("clientError");
			errorDiv.style.display = "none";
			errorDiv.innerHTML = "";
			var errors = [];

				// Name: only letters, spaces, hyphens, apostrophes
				if (!/^[a-zA-Z\s'-]+$/.test(name)) {
					errors.push("Name must contain only letters, spaces, hyphens, or apostrophes.");
				}
			
				// Username: min 4 chars, only letters/numbers/underscores
				if (username.length < 4 || !/^[a-zA-Z0-9_]+$/.test(username)) {
					errors.push("Username must be at least 4 characters and contain only letters, numbers, or underscores.");
				}
			
				// Password: min 6 chars
				if (password.length < 6) {
					errors.push("Password must be at least 6 characters.");
				}
			
				// Required fields
				if (!name || !username || !password) {
					errors.push("All fields are required.");
				}
			
				if (errors.length > 0) {
					errorDiv.innerHTML = errors.join("<br>");
					errorDiv.style.display = "block";
					return false;
				}
				return true;
			}
		
			window.onload = function() {
				var errorDiv = document.getElementById("clientError");
					if (errorDiv && errorDiv.textContent.trim() !== "") {
						errorDiv.style.display = "block";
					}
				};
	</script>
</head>

<body>
	<div class="register-container">
		<h2>User Registration</h2>

		<c:if test="${not empty error}">
			<div class="error-message">${error}</div>
		</c:if>

		<form action="RegisterServlet" method="post"
			onsubmit="return validateRegisterForm();">
			<label for="name">Name</label> <input type="text" id="name"
				name="name" value="${name}" required autocomplete="name" /> <label
				for="username">Username</label> <input type="text" id="username"
				name="username" value="${username}" required autocomplete="username" />
			<label for="password">Password</label> <input type="password"
				id="password" name="password" required autocomplete="new-password" />
			<input type="submit" value="Register" />
			<div id="clientError" class="error-message" style="display: none;"></div>
		</form>

		<a class="register-link" href="index.jsp">Already have an account?
			Login here</a>
	</div>
</body>
</html>
