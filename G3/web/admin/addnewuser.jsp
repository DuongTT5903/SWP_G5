<%@ page contentType="text/html; charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="keywords" content="" />
        <meta name="author" content="" />
        <meta name="robots" content="" />
        <meta name="description" content="EduChamp : Education HTML Template" />
        <meta property="og:title" content="EduChamp : Education HTML Template" />
        <meta property="og:description" content="EduChamp : Education HTML Template" />
        <meta property="og:image" content="" />
        <meta name="format-detection" content="telephone=no">
        <link rel="icon" href="../error-404.html" type="image/x-icon" />
        <link rel="shortcut icon" type="image/x-icon" href="assets/images/favicon.png" />
        <title>EduChamp : Add New User</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/assets.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/typography.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/shortcodes/shortcodes.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/style.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/dashboard.css">
        <link class="skin" rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/color/color-1.css">

    </head>

    <body class="ttr-opened-sidebar ttr-pinned-sidebar">

        <header class="ttr-header">
            <div class="ttr-header-wrapper">
                <div class="ttr-toggle-sidebar ttr-material-button">
                    <i class="ti-close ttr-open-icon"></i>
                    <i class="ti-menu ttr-close-icon"></i>
                </div>
                <div class="ttr-logo-box">
                    <a href="index.html" class="ttr-logo">
                        <img alt="" class="ttr-logo-mobile" src="${pageContext.request.contextPath}/admin/assets/images/logo-mobile.png" width="30" height="30" />
                        <img alt="" class="ttr-logo-desktop" src="${pageContext.request.contextPath}/admin/assets/images/logo-white.png" width="160" height="27" />
                    </a>
                </div>
                <div class="ttr-header-menu">
                    <ul class="ttr-header-navigation">
                        <li><a href="${pageContext.request.contextPath}/index.html" class="ttr-material-button ttr-submenu-toggle">HOME</a></li>
                        <li>
                            <a href="#" class="ttr-material-button ttr-submenu-toggle">QUICK MENU <i class="fa fa-angle-down"></i></a>
                            <div class="ttr-header-submenu">
                                <ul>
                                    <li><a href="${pageContext.request.contextPath}/courses.html">Our Courses</a></li>
                                    <li><a href="${pageContext.request.contextPath}/event.html">New Event</a></li>
                                    <li><a href="${pageContext.request.contextPath}/membership.html">Membership</a></li>
                                </ul>
                            </div>
                        </li>
                    </ul>
                </div>
                <div class="ttr-header-right ttr-with-seperator">
                    <ul class="ttr-header-navigation">
                        <li><a href="#" class="ttr-material-button ttr-search-toggle"><i class="fa fa-search"></i></a></li>
                        <li>
                            <a href="#" class="ttr-material-button ttr-submenu-toggle"><i class="fa fa-bell"></i></a>
                            <div class="ttr-header-submenu noti-menu">
                                <div class="ttr-notify-header">
                                    <span class="ttr-notify-text-top">9 New</span>
                                    <span class="ttr-notify-text">User Notifications</span>
                                </div>
                                <div class="noti-box-list">
                                    <ul>
                                        <li>
                                            <span class="notification-icon dashbg-gray"><i class="fa fa-check"></i></span>
                                            <span class="notification-text"><span>Sneha Jogi</span> sent you a message.</span>
                                            <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 02:14</span></span>
                                        </li>
                                    </ul>
                                </div>
                            </div>
                        </li>
                        <c:choose>
                            <c:when test="${not empty sessionScope.user}">
                                <li>
                                    <a href="#" class="ttr-material-button ttr-submenu-toggle">
                                        <span class="ttr-user-avatar">
                                            <img alt="" src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic3.jpg" width="32" height="32" />
                                        </span>
                                        <span>Hi, <c:out value="${sessionScope.user.fullName}" /></span>
                                    </a>
                                    <div class="ttr-header-submenu">
                                        <ul>
                                            <li><a href="${pageContext.request.contextPath}/UserProfileController">My profile</a></li>
                                            <li><a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a></li>
                                        </ul>
                                    </div>
                                </li>
                            </c:when>
                            <c:otherwise>
                                <li><a href="${pageContext.request.contextPath}/login" class="ttr-material-button">Login</a></li>
                                <li><a href="${pageContext.request.contextPath}/register" class="ttr-material-button">Register</a></li>
                                </c:otherwise>
                            </c:choose>
                        <li class="ttr-hide-on-mobile">
                            <a href="#" class="ttr-material-button"><i class="ti-layout-grid3-alt"></i></a>
                            <div class="ttr-header-submenu ttr-extra-menu">
                                <a href="#"><i class="fa fa-music"></i><span>Musics</span></a>
                                <a href="#"><i class="fa fa-youtube-play"></i><span>Videos</span></a>
                                <a href="#"><i class="fa fa-envelope"></i><span>Emails</span></a>
                                <a href="#"><i class="fa fa-book"></i><span>Reports</span></a>
                                <a href="#"><i class="fa fa-smile-o"></i><span>Persons</span></a>
                                <a href="#"><i class="fa fa-picture-o"></i><span>Pictures</span></a>
                            </div>
                        </li>
                    </ul>
                </div>
                <div class="ttr-search-bar">
                    <form class="ttr-search-form">
                        <div class="ttr-search-input-wrapper">
                            <input type="text" name="qq" placeholder="search something..." class="ttr-search-input" />
                            <button type="submit" name="search" class="ttr-search-submit"><i class="ti-arrow-right"></i></button>
                        </div>
                        <span class="ttr-search-close ttr-search-toggle"><i class="ti-close"></i></span>
                    </form>
                </div>
            </div>
        </header>

        <div class="ttr-sidebar">
            <div class="ttr-sidebar-wrapper content-scroll">
                <div class="ttr-sidebar-logo">
                    <a href="#"><img alt="" src="${pageContext.request.contextPath}/admin/assets/images/logo.png" width="122" height="27" /></a>
                    <div class="ttr-sidebar-toggle-button">
                        <i class="ti-arrow-left"></i>
                    </div>
                </div>
                <nav class="ttr-sidebar-navi">
                    <ul>
                        <li><a href="${pageContext.request.contextPath}/admin/dashboard" class="ttr-material-button"><span class="ttr-icon"><i class="ti-home"></i></span><span class="ttr-label">Dashboard</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/UserList" class="ttr-material-button"><span class="ttr-icon"><i class="ti-book"></i></span><span class="ttr-label">User List</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/AddUser" class="ttr-material-button"><span class="ttr-icon"><i class="ti-user"></i></span><span class="ttr-label">Add User</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/setting" class="ttr-material-button"><span class="ttr-icon"><i class="ti-settings"></i></span><span class="ttr-label">Settings</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/subjectsetting" class="ttr-material-button"><span class="ttr-icon"><i class="ti-settings"></i></span><span class="ttr-label">Subject Settings</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/ClassList" class="ttr-material-button"><span class="ttr-icon"><i class="ti-book"></i></span><span class="ttr-label">Class List</span></a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/notification" class="ttr-material-button"><span class="ttr-icon"><i class="ti-bell"></i></span><span class="ttr-label">Notifications</span></a></li>
                        <li class="ttr-seperate"></li>
                    </ul>
                </nav>
            </div>
        </div>

        <main class="ttr-wrapper">
            <div class="container-fluid">
                <div class="db-breadcrumb">
                    <h4 class="breadcrumb-title">Add New User</h4>
                    <ul class="db-breadcrumb-list">
                        <li><a href="#"><i class="fa fa-home"></i>Home</a></li>
                        <li>Add New User</li>
                    </ul>
                </div>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger" role="alert">
                        ${error}
                    </div>
                </c:if>

                <c:if test="${not empty error1}">
                    <div class="alert alert-danger" role="alert">
                        ${error1}
                    </div>
                </c:if>

                <div class="row">
    <div class="col-lg-12 m-b30">
        <div class="widget-box">
            <div class="wc-title">
                <h4>Add New User</h4>
            </div>
            <div class="widget-inner">
                <form class="edit-profile m-b30 needs-validation" action="AddUser" method="post" id="addUserForm" novalidate>
                    <div class="row">

                        <!-- Full Name -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="full_name">Full Name <span style="color: red">*</span></label>
                            <input class="form-control" id="full_name" name="full_name" type="text" required />
                            <div class="invalid-feedback">Please enter full name.</div>
                        </div>

                        <!-- Email -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="email">Email <span style="color: red">*</span></label>
                            <input class="form-control" id="email" name="email" type="email" required />
                            <div class="invalid-feedback">Please enter a valid email.</div>
                        </div>

                        <!-- Password -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="password">Password <span style="color: red">*</span></label>
                            <input class="form-control" id="password" name="password" type="password" required />
                            <div class="invalid-feedback">Please enter a password.</div>
                        </div>

                        <!-- Mobile -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="mobile">Mobile <span style="color: red">*</span></label>
                            <input class="form-control" id="mobile" name="mobile" type="text" required />
                            <div class="invalid-feedback">Please enter a mobile number.</div>
                        </div>

                        <!-- Role -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="role_id">Role <span style="color: red">*</span></label>
                            <select class="form-control" id="role_id" name="role_id" required>
                                <option value="">Select Role</option>
                                <c:forEach var="role" items="${roles}">
                                    <option value="${role.roleId}">${role.roleName}</option>
                                </c:forEach>
                            </select>
                            <div class="invalid-feedback">Please select a role.</div>
                        </div>

                        <!-- Status -->
                        <div class="form-group col-6">
                            <label class="col-form-label" for="status">Status <span style="color: red">*</span></label>
                            <select class="form-control" id="status" name="status" required>
                                <option value="">Select Status</option>
                                <option value="active">Active</option>
                                <option value="inactive">Inactive</option>
                            </select>
                            <div class="invalid-feedback">Please select a status.</div>
                        </div>

                        <!-- Buttons -->
                        <div class="col-12 mt-3">
                            <button type="submit" class="btn btn-primary">Save User</button>
                            <button type="reset" class="btn btn-secondary">Reset</button>
                        </div>

                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
            </div>
        </main>

                    
        <div class="ttr-overlay"></div>

        <script src="${pageContext.request.contextPath}/admin/assets/js/jquery.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap/js/popper.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap/js/bootstrap.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap-select/bootstrap-select.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap-touchspin/jquery.bootstrap-touchspin.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/magnific-popup/magnific-popup.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/counter/waypoints-min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/counter/counterup.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/imagesloaded/imagesloaded.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/masonry/masonry.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/masonry/filter.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/owl-carousel/owl.carousel.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/scroll/scrollbar.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/js/functions.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/chart/chart.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/js/admin.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/switcher/switcher.js"></script>

        
        
        
        <!-- Validation script -->
<script>
    document.addEventListener("DOMContentLoaded", function () {
        const form = document.getElementById("addUserForm");

        form.addEventListener("submit", function (event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add("was-validated");
        });
    });
</script>
    </body>
</html>
