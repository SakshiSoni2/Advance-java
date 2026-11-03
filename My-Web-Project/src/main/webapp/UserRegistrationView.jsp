<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String succMsg = (String) request.getAttribute("succMsg");
	%>
	
	<form action="UserRegistrationCtl" method="post">

		<div align="center">
			
			<div align="center">
         <h1 >User Registration</h1>
</div>
			<h1 style="colour:#ffffff"><%=succMsg != null ? succMsg : ""%></h1>
			<table>
				<tr>
				
					<th>FirstName</th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter yuor FirstName"></td>
				</tr>
				<tr>
				
					<th>LastName</th>
					<td><input type="text" name="lastName" value=""
						placeholder="enter your LastName"></td>
				</tr>
				<tr>
				
					<th>LoginID</th>
					<td><input type="email" name="loginId" value=""
						placeholder="enter your email"></td>
				</tr>
				<tr>
				
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="enter your password"></td>
				</tr>
				<tr>
				
					<th>Dob</th>
					<td><input type="date" name="dob" value=""
						placeholder="enter your YYYY-MM-dd"></td>
				<tr>
				
					<th></th>
					<td><input type ="submit" name ="opretion" value ="singUp"></td>
			</table>
		</div>
	</form>
	<%@ include file="Footer.jsp"%>
</body>
</html>