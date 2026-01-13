<%-- 
    Document   : verify-otp
    Created on : May 31, 2025, 8:57:25 PM
    Author     : LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Verify OTP</title>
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
                        <h2 class="title-head">Verify <span>OTP</span></h2>
                        <p>Enter the code sent to your email</p>
                    </div>	
                    <form class="contact-bx" method="post" action="ForgotPassword">
                        <div class="row placeani">
                            <div class="col-lg-12">
                                <div class="form-group">
                                    <div class="input-group">
                                        <label>Enter OTP Code</label>
                                        <input name="otp" type="text" required class="form-control">
                                    </div>
                                </div>
                            </div>

                            <%-- Thông báo lỗi nếu có --%>
                            <c:if test="${not empty error}">
                                <div class="col-lg-12">
                                    <div style="color:red;">${error}</div>
                                </div>
                            </c:if>

                            <div class="col-lg-12 m-b30">
                                <button type="submit" class="btn button-md">Verify</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
