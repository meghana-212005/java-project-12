<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Register</title>
</head>
<body>

<h2>Employee Registration Form</h2>

<form action="register" method="post">
<table>

<tr>
    <td>ID:</td>
    <td><input type="text" name="id" required></td>
</tr>

<tr>
    <td>First Name:</td>
    <td><input type="text" name="firstName" required></td>
</tr>

<tr>
    <td>Last Name:</td>
    <td><input type="text" name="lastName" required></td>
</tr>

<tr>
    <td>Username:</td>
    <td><input type="text" name="username" required></td>
</tr>

<tr>
    <td>Password:</td>
    <td><input type="password" name="password" required></td>
</tr>

<tr>
    <td>Address:</td>
    <td><input type="text" name="address"></td>
</tr>

<tr>
    <td>Contact:</td>
    <td><input type="text" name="contact"></td>
</tr>

</table>

<br>
<input type="submit" value="Register">

</form>

</body>
</html>