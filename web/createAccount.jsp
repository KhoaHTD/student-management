<%-- 
    Document   : createAccount
    Created on : Jun 30, 2025, 8:01:08 AM
    Author     : Dang Khoa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sign Up</title>
    </head>
    <body>
        <h1>Create Account</h1>
        <form action="DispatchServlet" method="POST">
            <c:set var="errors" value="${requestScope.CREATE_ERROR}"/>
            Username <input type="text" name="txtUsername" value="${param.txtUsername}" /> (6 - 12 characters)<br/>
            <c:if test="${not empty errors.usernameLengthError}">
                <font color ="red">
                    ${errors.usernameLengthError}
                </font><br/>
            </c:if>
            Password <input type="password" name="txtPassword" value="" /> (8 - 20 characters)<br/>    
            <c:if test="${not empty errors.passwordLengthError}">
                <font color ="red">
                    ${errors.passwordLengthError}
                </font><br/>
            </c:if>
            Confirm <input type="password" name="txtConfirm" value="" /><br/>
            <c:if test="${not empty errors.confirmNotMatched}">
                <font color ="red">
                    ${errors.confirmNotMatched}
                </font><br/>
            </c:if>
            Full Name <input type="text" name="txtFullname" value="${param.txtFullname}" /> (2 - 50 characters)<br/>    
            <c:if test="${not empty errors.fullNameLengthError}">
                <font color ="red">
                    ${errors.fullNameLengthError}
                </font><br/>
            </c:if>
            <c:if test="${not empty errors.usernameIsExisted}">
                <font color ="red">
                    ${errors.usernameIsExisted}
                </font><br/>
            </c:if>
            <input type="submit" value="Create New Account" name="btAction" />
            <input type="reset" value="Reset" />
        </form>
    </body>
</html>
