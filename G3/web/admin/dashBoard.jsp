<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <title>Notification Management</title>

    <!-- CSS files -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/assets.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/typography.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/shortcodes/shortcodes.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/style.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/dashboard.css" />
    <link class="skin" rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/color/color-1.css" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css" />

    <!-- Custom Styles -->
    <style>
        body {
            background-color: #f4f7fa;
            font-family: 'Roboto', sans-serif;
        }
        .ttr-wrapper {
            padding: 20px;
        }
        .widget-box {
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            background: #fff;
            margin-bottom: 30px;
            transition: transform 0.2s;
        }
        .widget-box:hover {
            transform: translateY(-5px);
        }
        .wc-title {
            padding: 15px 20px;
            background-color: #007bff;
            color: #fff;
            border-radius: 8px 8px 0 0;
            font-size: 1.25rem;
            font-weight: 600;
        }
        .widget-inner {
            padding: 20px;
        }
        .widget-card {
            border-radius: 8px;
            overflow: hidden;
            transition: transform 0.2s;
        }
        .widget-card:hover {
            transform: scale(1.02);
        }
        .wc-item {
            padding: 20px;
            text-align: center;
        }
        .wc-title, .wc-des, .wc-stats {
            color: #fff;
        }
        .wc-stats {
            font-size: 1.5rem;
            font-weight: bold;
        }
        .progress.wc-progress {
            height: 8px;
            background-color: rgba(255, 255, 255, 0.2);
            border-radius: 4px;
        }
        .progress-bar {
            background-color: #fff;
            border-radius: 4px;
        }
        .wc-progress-bx {
            display: flex;
            justify-content: space-between;
            color: #fff;
            font-size: 0.9rem;
        }
        .noti-box-list ul li {
            display: flex;
            align-items: center;
            padding: 10px;
            border-bottom: 1px solid #eee;
            transition: background-color 0.2s;
        }
        .noti-box-list ul li:hover {
            background-color: #f8f9fa;
        }
        .notification-icon {
            width: 40px;
            height: 40px;
            line-height: 40px;
            text-align: center;
            border-radius: 50%;
            margin-right: 10px;
        }
        .notification-text {
            flex-grow: 1;
            font-size: 0.95rem;
        }
        .notification-time {
            font-size: 0.85rem;
            color: #6c757d;
        }
        .new-user-list ul li {
            display: flex;
            align-items: center;
            padding: 10px;
            border-bottom: 1px solid #eee;
        }
        .new-users-pic img {
            width: 50px;
            height: 50px;
            border-radius: 50%;
            margin-right: 10px;
        }
        .new-users-text {
            flex-grow: 1;
        }
        .new-users-btn .btn {
            padding: 5px 10px;
            font-size: 0.85rem;
        }
        .orders-list ul li {
            display: flex;
            align-items: center;
            padding: 10px;
            border-bottom: 1px solid #eee;
        }
        .orders-btn .btn {
            padding: 5px 10px;
            font-size: 0.85rem;
        }
        #calendar {
            background: #fff;
            border-radius: 8px;
            padding: 15px;
        }
        .pagination {
            justify-content: center;
            margin-top: 20px;
        }
        .pagination a, .pagination span {
            margin: 0 5px;
            padding: 8px 12px;
            border-radius: 5px;
            border: 1px solid #ddd;
            color: #007bff;
            text-decoration: none;
            transition: background-color 0.2s;
        }
        .pagination a:hover {
            background-color: #007bff;
            color: #fff;
            border-color: #007bff;
        }
        .pagination .current {
            background-color: #007bff;
            color: #fff;
            border-color: #007bff;
        }
        @media (max-width: 768px) {
            .widget-card {
                margin-bottom: 20px;
            }
            .wc-title {
                font-size: 1.1rem;
            }
        }
    </style>
</head>
<body class="ttr-opened-sidebar ttr-pinned-sidebar">
    <!-- Header -->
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
                        <input type="text" name="qq" placeholder="Search..." class="ttr-search-input" />
                        <button type="submit" name="search" class="ttr-search-submit"><i class="ti-arrow-right"></i></button>
                    </div>
                    <span class="ttr-search-close ttr-search-toggle"><i class="ti-close"></i></span>
                </form>
            </div>
        </div>
    </header>

    <!-- Sidebar -->
    <div class="ttr-sidebar">
        <div class="ttr-sidebar-wrapper content-scroll">
            <div class="ttr-sidebar-logo">
                <a href="#"><img alt="" src="${pageContext.request.contextPath}/admin/assets/images/logo.png" width="122" height="27" /></a>
            </div>
            <nav class="ttr-sidebar-navi">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/admin/dashboard" class="ttr-material-button"><span class="ttr-icon"><i class="ti-home"></i></span><span class="ttr-label">Dashboard</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/UserList" class="ttr-material-button"><span class="ttr-icon"><i class="ti-book"></i></span><span class="ttr-label">User List</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/AddUser" class="ttr-material-button"><span class="ttr-icon"><i class="ti-user"></i></span><span class="ttr-label">Add User</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/setting" class="ttr-material-button"><span class="ttr-icon"><i class="ti-settings"></i></span><span class="ttr-label">Settings</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/subjectsetting" class="ttr-material-button"><span class="ttr-icon"><i class="ti-settings"></i></span><span class="ttr-label">Subject Settings</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/ClassList" class="ttr-material-button"><span class="ttr-icon"><i class="ti-book"></i></span><span class="ttr-label">Class List</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/notification" class="ttr-material-button active"><span class="ttr-icon"><i class="ti-bell"></i></span><span class="ttr-label">Notifications</span></a></li>
                    <li class="ttr-seperate"></li>
                </ul>
            </nav>
        </div>
    </div>

    <!-- Main content -->
    <main class="ttr-wrapper">
        <div class="container-fluid">
            <div class="db-breadcrumb">
                <h4 class="breadcrumb-title">Notification Management</h4>
                <ul class="db-breadcrumb-list">
                    <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>
                    <li>Notifications</li>
                </ul>
            </div>

            <!-- Dashboard Cards -->
            <div class="row">
                <div class="col-md-6 col-lg-3 col-xl-3 col-sm-6 col-12">
                    <div class="widget-card widget-bg1">
                        <div class="wc-item">
                            <h4 class="wc-title">Total Profit</h4>
                            <span class="wc-des">All Customs Value</span>
                            <span class="wc-stats">$<span class="counter">18</span>M</span>
                            <div class="progress wc-progress">
                                <div class="progress-bar" role="progressbar" style="width: 78%;" aria-valuenow="78" aria-valuemin="0" aria-valuemax="100"></div>
                            </div>
                            <span class="wc-progress-bx">
                                <span class="wc-change">Change</span>
                                <span class="wc-number ml-auto">78%</span>
                            </span>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 col-lg-3 col-xl-3 col-sm-6 col-12">
                    <div class="widget-card widget-bg2">
                        <div class="wc-item">
                            <h4 class="wc-title">New Feedbacks</h4>
                            <span class="wc-des">Customer Review</span>
                            <span class="wc-stats counter">120</span>
                            <div class="progress wc-progress">
                                <div class="progress-bar" role="progressbar" style="width: 88%;" aria-valuenow="88" aria-valuemin="0" aria-valuemax="100"></div>
                            </div>
                            <span class="wc-progress-bx">
                                <span class="wc-change">Change</span>
                                <span class="wc-number ml-auto">88%</span>
                            </span>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 col-lg-3 col-xl-3 col-sm-6 col-12">
                    <div class="widget-card widget-bg3">
                        <div class="wc-item">
                            <h4 class="wc-title">New Orders</h4>
                            <span class="wc-des">Fresh Order Amount</span>
                            <span class="wc-stats counter">772</span>
                            <div class="progress wc-progress">
                                <div class="progress-bar" role="progressbar" style="width: 65%;" aria-valuenow="65" aria-valuemin="0" aria-valuemax="100"></div>
                            </div>
                            <span class="wc-progress-bx">
                                <span class="wc-change">Change</span>
                                <span class="wc-number ml-auto">65%</span>
                            </span>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 col-lg-3 col-xl-3 col-sm-6 col-12">
                    <div class="widget-card widget-bg4">
                        <div class="wc-item">
                            <h4 class="wc-title">New Users</h4>
                            <span class="wc-des">Joined New User</span>
                            <span class="wc-stats counter">350</span>
                            <div class="progress wc-progress">
                                <div class="progress-bar" role="progressbar" style="width: 90%;" aria-valuenow="90" aria-valuemin="0" aria-valuemax="100"></div>
                            </div>
                            <span class="wc-progress-bx">
                                <span class="wc-change">Change</span>
                                <span class="wc-number ml-auto">90%</span>
                            </span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Main Content -->
            <div class="row">
                <!-- Profile Views Chart -->
                <div class="col-lg-8 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>Your Profile Views</h4>
                        </div>
                        <div class="widget-inner">
                            <canvas id="chart" width="100" height="45"></canvas>
                        </div>
                    </div>
                </div>

                <!-- Notifications -->
                <div class="col-lg-4 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>Notifications</h4>
                        </div>
                        <div class="widget-inner">
                            <div class="noti-box-list">
                                <ul>
                                    <li>
                                        <span class="notification-icon dashbg-gray"><i class="fa fa-check"></i></span>
                                        <span class="notification-text"><span>Sneha Jogi</span> sent you a message.</span>
                                        <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 02:14</span></span>
                                    </li>
                                    <li>
                                        <span class="notification-icon dashbg-yellow"><i class="fa fa-shopping-cart"></i></span>
                                        <span class="notification-text"><a href="#">Your order is placed</a> sent you a message.</span>
                                        <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 7 Min</span></span>
                                    </li>
                                    <li>
                                        <span class="notification-icon dashbg-red"><i class="fa fa-bullhorn"></i></span>
                                        <span class="notification-text"><span>Your item is shipped</span> sent you a message.</span>
                                        <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 2 May</span></span>
                                    </li>
                                    <li>
                                        <span class="notification-icon dashbg-green"><i class="fa fa-comments-o"></i></span>
                                        <span class="notification-text"><a href="#">Sneha Jogi</a> sent you a message.</span>
                                        <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 14 July</span></span>
                                    </li>
                                    <li>
                                        <span class="notification-icon dashbg-primary"><i class="fa fa-file-word-o"></i></span>
                                        <span class="notification-text"><span>Sneha Jogi</span> sent you a message.</span>
                                        <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 15 Min</span></span>
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- New Users -->
                <div class="col-lg-6 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>New Users</h4>
                        </div>
                        <div class="widget-inner">
                            <div class="new-user-list">
                                <ul>
                                    <li>
                                        <span class="new-users-pic">
                                            <img src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic1.jpg" alt=""/>
                                        </span>
                                        <span class="new-users-text">
                                            <a href="#" class="new-users-name">Anna Strong</a>
                                            <span class="new-users-info">Visual Designer, Google Inc</span>
                                        </span>
                                        <span class="new-users-btn">
                                            <a href="#" class="btn button-sm outline">Follow</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="new-users-pic">
                                            <img src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic2.jpg" alt=""/>
                                        </span>
                                        <span class="new-users-text">
                                            <a href="#" class="new-users-name">Milano Esco</a>
                                            <span class="new-users-info">Product Designer, Apple Inc</span>
                                        </span>
                                        <span class="new-users-btn">
                                            <a href="#" class="btn button-sm outline">Follow</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="new-users-pic">
                                            <img src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic1.jpg" alt=""/>
                                        </span>
                                        <span class="new-users-text">
                                            <a href="#" class="new-users-name">Nick Bold</a>
                                            <span class="new-users-info">Web Developer, Facebook Inc</span>
                                        </span>
                                        <span class="new-users-btn">
                                            <a href="#" class="btn button-sm outline">Follow</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="new-users-pic">
                                            <img src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic2.jpg" alt=""/>
                                        </span>
                                        <span class="new-users-text">
                                            <a href="#" class="new-users-name">Wiltor Delton</a>
                                            <span class="new-users-info">Project Manager, Amazon Inc</span>
                                        </span>
                                        <span class="new-users-btn">
                                            <a href="#" class="btn button-sm outline">Follow</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="new-users-pic">
                                            <img src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic3.jpg" alt=""/>
                                        </span>
                                        <span class="new-users-text">
                                            <a href="#" class="new-users-name">Nick Stone</a>
                                            <span class="new-users-info">Project Manager, Amazon Inc</span>
                                        </span>
                                        <span class="new-users-btn">
                                            <a href="#" class="btn button-sm outline">Follow</a>
                                        </span>
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Orders -->
                <div class="col-lg-6 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>Orders</h4>
                        </div>
                        <div class="widget-inner">
                            <div class="orders-list">
                                <ul>
                                    <li>
                                        <span class="orders-title">
                                            <a href="#" class="orders-title-name">Anna Strong</a>
                                            <span class="orders-info">Order #02357 | Date 12/08/2019</span>
                                        </span>
                                        <span class="orders-btn">
                                            <a href="#" class="btn button-sm red">Unpaid</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="orders-title">
                                            <a href="#" class="orders-title-name">Revenue</a>
                                            <span class="orders-info">Order #02357 | Date 12/08/2019</span>
                                        </span>
                                        <span class="orders-btn">
                                            <a href="#" class="btn button-sm red">Unpaid</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="orders-title">
                                            <a href="#" class="orders-title-name">Anna Strong</a>
                                            <span class="orders-info">Order #02357 | Date 12/08/2019</span>
                                        </span>
                                        <span class="orders-btn">
                                            <a href="#" class="btn button-sm green">Paid</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="orders-title">
                                            <a href="#" class="orders-title-name">Revenue</a>
                                            <span class="orders-info">Order #02357 | Date 12/08/2019</span>
                                        </span>
                                        <span class="orders-btn">
                                            <a href="#" class="btn button-sm green">Paid</a>
                                        </span>
                                    </li>
                                    <li>
                                        <span class="orders-title">
                                            <a href="#" class="orders-title-name">Anna Strong</a>
                                            <span class="orders-info">Order #02357 | Date 12/08/2019</span>
                                        </span>
                                        <span class="orders-btn">
                                            <a href="#" class="btn button-sm green">Paid</a>
                                        </span>
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Calendar -->
                <div class="col-lg-12 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>Basic Calendar</h4>
                        </div>
                        <div class="widget-inner">
                            <div id="calendar"></div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>
    <div class="ttr-overlay"></div>

    <!-- External JavaScripts -->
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
    <script src="${pageContext.request.contextPath}/admin/assets/vendors/calendar/moment.min.js"></script>
    <script src="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.js"></script>
    <script src="${pageContext.request.contextPath}/admin/assets/vendors/switcher/switcher.js"></script>
    <script src="https://cdn.tiny.cloud/1/ovqdx77g2jsj8wnaxev7hhm308n0fix57192g00y6vxmpvhe/tinymce/5/tinymce.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

    <script>
        $(document).ready(function () {
            // Sidebar toggle
            $('.ttr-toggle-sidebar').on('click', function () {
                $('.ttr-sidebar').toggleClass('ttr-closed-sidebar');
                $('body').toggleClass('ttr-opened-sidebar');
                const openIcon = $('.ttr-open-icon');
                const closeIcon = $('.ttr-close-icon');
                if ($('.ttr-sidebar').hasClass('ttr-closed-sidebar')) {
                    openIcon.show();
                    closeIcon.hide();
                } else {
                    openIcon.hide();
                    closeIcon.show();
                }
            });

            // Initialize FullCalendar
            $('#calendar').fullCalendar({
                header: {
                    left: 'prev,next today',
                    center: 'title',
                    right: 'month,agendaWeek,agendaDay,listWeek'
                },
                defaultDate: '2019-03-12',
                navLinks: true,
                weekNumbers: true,
                weekNumbersWithinDays: true,
                weekNumberCalculation: 'ISO',
                editable: true,
                eventLimit: true,
                events: [
                    { title: 'All Day Event', start: '2019-03-01' },
                    { title: 'Long Event', start: '2019-03-07', end: '2019-03-10' },
                    { id: 999, title: 'Repeating Event', start: '2019-03-09T16:00:00' },
                    { id: 999, title: 'Repeating Event', start: '2019-03-16T16:00:00' },
                    { title: 'Conference', start: '2019-03-11', end: '2019-03-13' },
                    { title: 'Meeting', start: '2019-03-12T10:30:00', end: '2019-03-12T12:30:00' },
                    { title: 'Lunch', start: '2019-03-12T12:00:00' },
                    { title: 'Meeting', start: '2019-03-12T14:30:00' },
                    { title: 'Happy Hour', start: '2019-03-12T17:30:00' },
                    { title: 'Dinner', start: '2019-03-12T20:00:00' },
                    { title: 'Birthday Party', start: '2019-03-13T07:00:00' },
                    { title: 'Click for Google', url: 'http://google.com/', start: '2019-03-28' }
                ]
            });

            // Initialize TinyMCE
            tinymce.init({
                selector: '#messageEditor',
                plugins: 'advlist autolink lists link image charmap print preview anchor paste',
                toolbar_mode: 'floating',
                paste_as_text: false,
                paste_data_images: true,
                valid_elements: '*[*]',
                valid_styles: '*',
                extended_valid_elements: 'img[src|alt|title|width|height|style]',
                setup: function (editor) {
                    editor.on('init', function () {
                        if (typeof tinymceError !== 'undefined' && tinymceError === 'true') {
                            Swal.fire({
                                title: 'TinyMCE Error',
                                text: 'A valid API key is required to continue using TinyMCE. Please alert the admin.',
                                icon: 'error'
                            });
                        }
                    });
                }
            });
        });

        function showSaveConfirmation() {
            return Swal.fire({
                title: 'Are you sure?',
                text: 'Do you want to save this notification?',
                icon: 'question',
                showCancelButton: true,
                confirmButtonText: 'Yes',
                cancelButtonText: 'No'
            }).then((result) => result.isConfirmed);
        }
    </script>
</body>
</html>