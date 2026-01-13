<%-- 
    Document   : reset-password
    Created on : May 31, 2025, 9:08:11 PM
    Author     : LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Reset Password</title>
    <link rel="stylesheet" type="text/css" href="assets/css/assets.css">
    <link rel="stylesheet" type="text/css" href="assets/css/style.css">
</head>
<body id="bg">
<div class="page-wraper">
    <div class="account-form">
        <div class="account-head" style="background-image:url(assets/images/background/bg2.jpg);">
            <a href="index.html"><img src="assets/images/logo-white-2.png" alt=""></a>
        </div>
        <div class="account-form-inner">
            <div class="account-container">
                <div class="heading-bx left">
                    <h2 class="title-head">Reset <span>Password</span></h2>
                    <p>Back to <a href="login.jsp">Login</a></p>
                </div>
                <form class="contact-bx" method="post" action="ForgotPassword">
                    <div class="row placeani">
                        <div class="col-lg-12">
                            <div class="form-group">
                                <div class="input-group">
                                    <label>New Password</label>
                                    <input name="newPassword" type="password" required class="form-control">
                                </div>
                            </div>
                        </div>
                        <div class="col-lg-12">
                            <div class="form-group">
                                <div class="input-group">
                                    <label>Confirm Password</label>
                                    <input name="confirmPassword" type="password" required class="form-control">
                                </div>
                            </div>
                        </div>

                        <% if (request.getAttribute("error") != null) { %>
                            <div class="col-lg-12">
                                <div style="color:red;"><%= request.getAttribute("error") %></div>
                            </div>
                        <% } %>

                        <div class="col-lg-12 m-b30">
                            <button type="submit" class="btn button-md">Submit</button>
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
</body>
</html>