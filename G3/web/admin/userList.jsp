<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <title>EduChamp : User List</title>

        <!-- CSS files với đường dẫn sửa theo cấu trúc admin/assets -->
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/assets.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/typography.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/shortcodes/shortcodes.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/style.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/dashboard.css" />
        <link class="skin" rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/color/color-1.css" />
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
                    <h4 class="breadcrumb-title">User List</h4>
                    <ul class="db-breadcrumb-list">
                        <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>
                        <li>User List</li>
                    </ul>
                </div>

                <div class="row">
                    <div class="col-lg-12 m-b30">
                        <div class="widget-box">
                            <div class="wc-title">
                                <h4>User List</h4>
                            </div>

                            <c:if test="${not empty sessionScope.success}">
                                <div class="alert alert-success">${sessionScope.success}</div>
                                <c:remove var="success" scope="session" />
                            </c:if>

                            <div class="widget-inner">
                                <form method="get" action="${pageContext.request.contextPath}/admin" class="mb-3 d-flex justify-content-end align-items-center" style="gap: 10px;">

                                    <input type="hidden" name="action" value="list" />

                                    <input type="text" name="keyword" value="${keyword}" class="form-control" style="width: 9000px;" placeholder="Search by name or email..." />

                                    <select name="status" class="form-control" style="width: 100px;">
                                        <option value="" ${empty status ? "selected" : ""}>All Status</option>
                                        <option value="active" ${status == 'active' ? "selected" : ""}>Active</option>
                                        <option value="inactive" ${status == 'inactive' ? "selected" : ""}>Inactive</option>
                                    </select>

                                    <button type="submit" class="btn btn-primary btn-sm">Search</button>
                                </form>


                                <table class="table table-hover table-responsive-md">
                                    <thead>
                                        <tr>
                                            <th>User ID</th>
                                            <th>Full Name</th>
                                            <th>Email</th>
                                            <th>Mobile</th>
                                            <th>Role</th>
                                            <th>Status</th>
                                            <th>Actions</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:choose>
                                            <c:when test="${not empty userList}">
                                                <c:forEach var="user" items="${userList}">
                                                    <tr>
                                                        <td>${user.userId}</td>
                                                        <td>${user.fullName}</td>
                                                        <td>${user.email}</td>
                                                        <td><c:out value="${user.mobile}" default=""/></td>
                                                        <td>
                                                            <c:choose>
                                                                <c:when test="${user.roleId == 1}">Admin</c:when>
                                                                <c:when test="${user.roleId == 2}">Teacher</c:when>
                                                                <c:when test="${user.roleId == 3}">Student</c:when>
                                                                <c:otherwise>Guest</c:otherwise>
                                                            </c:choose>
                                                        </td>
                                                        <td>
                                                            <c:choose>
                                                                <c:when test="${user.status eq 'active'}">
                                                                    <span class="badge badge-success">Active</span>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <span class="badge badge-danger">Inactive</span>
                                                                </c:otherwise>
                                                            </c:choose>
                                                        </td>
                                                        <td>
                                                            <a href="${pageContext.request.contextPath}/admin?action=view&id=${user.userId}" class="btn btn-sm btn-primary" style="padding: 0.25rem 0.4rem; font-size: 0.75rem;">View</a>

                                                            <a href="${pageContext.request.contextPath}/admin?action=edit&id=${user.userId}" class="btn btn-sm btn-primary" style="padding: 0.25rem 0.4rem; font-size: 0.75rem;">Update</a>


                                                        </td>

                                                    </tr>
                                                </c:forEach>
                                            </c:when>
                                            <c:otherwise>
                                                <tr>
                                                    <td colspan="7" class="text-center">No users found.</td>
                                                </tr>
                                            </c:otherwise>
                                        </c:choose>
                                    </tbody>
                                </table>

                                <nav aria-label="Page navigation example" class="mt-3">
                                    <ul class="pagination justify-content-center">

                                        <!-- Nút Trang trước -->
                                        <c:if test="${currentPage > 1}">
                                            <li class="page-item">
                                                <a class="page-link" href="?action=list&page=${currentPage - 1}&keyword=${keyword}&status=${status}">Previous</a>
                                            </li>
                                        </c:if>

                                        <!-- Hiển thị số trang -->
                                        <c:forEach var="i" begin="1" end="${totalPages}">
                                            <li class="page-item ${i == currentPage ? 'active' : ''}">
                                                <a class="page-link" href="?action=list&page=${i}&keyword=${keyword}&status=${status}">${i}</a>
                                            </li>
                                        </c:forEach>

                                        <!-- Nút Trang sau -->
                                        <c:if test="${currentPage < totalPages}">
                                            <li class="page-item">
                                                <a class="page-link" href="?action=list&page=${currentPage + 1}&keyword=${keyword}&status=${status}">Next</a>
                                            </li>
                                        </c:if>

                                    </ul>
                                </nav>

                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </main>

        <div class="ttr-overlay"></div>

        <!-- JS files -->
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

    </body>

</html>
