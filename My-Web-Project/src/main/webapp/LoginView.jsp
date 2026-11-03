<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	String errorMsg = (String) request.getAttribute("errorMsg");
	String succMsg  = (String) request.getAttribute("succMsg");
	%>
	<%@ include file="Header.jsp"%>
	

	<form action="LoginCtl" method="post">
		<div align="center">
		
			
			<div align="center">
    <h1 style="color: #2c3e50;">Login Page</h1>
</div>
			<h2 style="color:Orange"><%=errorMsg != null ? errorMsg : ""%></h2>
			<h2 style="color: Purple"><%=succMsg != null ? succMsg : ""%></h2>


			<table>
				<tr>
				<tr style="color:#2c3e50;">
					<th>Login</th>
					<td><input type="email" name="loginId" value=""
						placeholder="enter your gmail"></td>
				</tr>
				<tr>
				<tr style="color: #2c3e50;">
					<th>password</th>
					<td><input type="password" name="password" value=""
						placeholder="enter your password"></td>
				<tr>
					<th></th>
					<td><input type="submit" name="opretion" value="singIn"></td>
				</tr>


			</table>
		</div>
	</form>
	<%@ include file="Footer.jsp"%>
</body>
</html>