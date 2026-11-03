<%@page import="java.util.List"%>
<%@page import="java.util.Iterator"%>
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
	List<UserBean> list =(List )request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<UserBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>
<form action ="UserListCtl" method="post">
<input type ="hidden" name="pageNo" value="<%=pageNo%>">
	<div align="center">

		<h1>User List</h1>

		<form>

			<table border="1px" width="100%">


				<tr>
					<th>S No.</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Login</th>
					<th>Dob</th>
				</tr>

				<%
				while (it.hasNext()) {
					UserBean bean = it.next();
				%>
				<tr>
					<td><%=index++%></td>
					<td><%=bean.getFirstname()%></td>
					<td><%=bean.getLastname()%></td>
					<td><%=bean.getLoginid()%></td>
					<td><%=bean.getDob()%></td>
				</tr>
				<%
				}
				%>

			</table>
			<table width="100%">
				<tr>
				<input type ="hidden" name="pageNo" value="<%=pageNo%>">
				
					<td><input type="submit" name="operation" value="previous"
						<%=pageNo == 1 ? "disabled" : ""%>></td>
					<td align="right"><input type="submit" name="operation"
						value="next" <%=list.size() < 5 ? "disabled" : ""%>></td>
				</tr>


			</table>
		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>