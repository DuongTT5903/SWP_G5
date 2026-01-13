<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="model.User" %>
<header class="header rs-nav" style="position: fixed; top: 0; left: 0; width: 100%; z-index: 1000; background-color: #000; color: #fff; margin: 0;">
    <div class="top-bar" style="background-color: #000; color: #fff; padding: 10px 0;">
        <div class="container">
            <div class="row d-flex justify-content-between align-items-center">
                <div class="topbar-left">
                    <ul style="margin: 0; padding: 0; list-style: none;">
                        <li style="display: inline-block; margin-right: 15px;"><a href="faq-1.html" style="color: #fff; text-decoration: none;"><i class="fa fa-question-circle"></i> Ask a Question</a></li>
                        <li style="display: inline-block;"><a href="javascript:;" style="color: #fff; text-decoration: none;"><i class="fa fa-envelope-o"></i> Support@website.com</a></li>
                    </ul>
                </div>
                <div class="topbar-right">
                    <ul style="margin: 0; padding: 0; list-style: none;">
                        <%
                            User user = (User) session.getAttribute("user");
                            if (user != null) {
                        %>
                        <li style="display: inline-block; margin-right: 15px;"><a href="profile" style="color: #fff; text-decoration: none;">Hi, <%= user.getFullName() %></a></li>
                        <li style="display: inline-block;"><a href="LogoutServlet" style="color: #fff; text-decoration: none;">Logout</a></li>
                        <%
                            } else {
                        %>
                        <li style="display: inline-block; margin-right: 15px;"><a href="login" style="color: #fff; text-decoration: none;">Login</a></li>
                        <li style="display: inline-block;"><a href="register" style="color: #fff; text-decoration: none;">Register</a></li>
                        <%
                            }
                        %>
                    </ul>
                </div>
            </div>
        </div>
    </div>
    <div class="sticky-header navbar-expand-lg" style="background-color: #000; color: #fff; padding: 10px 0;">
        <div class="menu-bar" style="background-color: #000;">
            <div class="container">
                <div class="menu-logo">
                    <a href="index.html"><img src="${pageContext.request.contextPath}/assets/images/logo.png" alt="Logo" style="max-height: 40px;"></a>
                </div>
                <button class="navbar-toggler collapsed" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                    <span style="background-color: #fff; display: block; height: 3px; margin: 5px 0;"></span>
                    <span style="background-color: #fff; display: block; height: 3px; margin: 5px 0;"></span>
                    <span style="background-color: #fff; display: block; height: 3px; margin: 5px 0;"></span>
                </button>
                <div class="secondary-menu">
                    <div class="secondary-inner">
                        <ul style="margin: 0; padding: 0; list-style: none;">
                            <li style="display: inline-block;"><a href="javascript:;" class=" btn-link" style="color: #fff; text-decoration: none;"><i class="fa fa-facebook"></i></a></li>
                            <li style="display: inline-block;"><a href="javascript:;" class="btn-link" style="color: #fff; text-decoration: none;"><i class="fa fa-google-plus"></i></a></li>
                            <li style="display: inline-block;"><a href="javascript:;" class="btn-link" style="color: #fff; text-decoration: none;"><i class="fa fa-linkedin"></i></a></li>
                            <li class="search-btn" style="display: inline-block;"><button id="quik-search-btn" type="button" class="btn-link" style="color: #fff; background: none; border: none;"><i class="fa fa-search"></i></button></li>
                        </ul>
                    </div>
                </div>
                <div class="nav-search-bar" style="background-color: #333;">
                    <form action="#" style="margin: 0;">
                        <input name="search" value="" type="text" class="form-control" placeholder="Type to search" style="background-color: #333; color: #fff; border-color: #fff; margin: 10px 0;">
                        <span><i class="ti-search" style="color: #fff;"></i></span>
                    </form>
                    <span id="search-remove"><i class="ti-close" style="color: #fff;"></i></span>
                </div>
                <div class="menu-links navbar-collapse collapse justify-content-start" id="navbarNav">
                    <div class="menu-logo">
                        <a href="index.html"><img src="${pageContext.request.contextPath}/assets/images/logo.png" alt="Logo" style="max-height: 40px;"></a>
                    </div>
                    <ul class="nav navbar-nav" style="margin: 0; padding: 0;">
                        <li><a href="homepage" style="color: #fff; text-decoration: none;">Home</a></li>
                        <li><a href="classListUser" style="color: #fff; text-decoration: none;">Class List</a></li>
                        <li><a href="notification" style="color: #fff; text-decoration: none;">notification</a></li>
                    </ul>
                </div>
            </div>
        </div>
    </div>
</header>
<style>
    body {
        padding-top: 100px; /* Adjusted based on header height */
        margin: 0; /* Prevent default body margin */
    }
    .header {
        box-shadow: 0 2px 5px rgba(0, 0, 0, 0.3);
        margin: 0;
    }
    .sticky-header {
        background-color: #000; /* Solid black by default */
    }
    .sub-menu, .sub-menu li, .sub-menu a {
        margin: 0;
        padding: 0;
    }
    .sub-menu li:hover, .sub-menu li a:hover {
        background-color: #444 !important;
        color: #fff !important;
    }
    .navbar-nav li a {
        padding: 10px 15px;
        text-decoration: none;
    }
</style>