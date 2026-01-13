<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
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

    <!-- TinyMCE and SweetAlert2 -->
    <script src="https://cdn.tiny.cloud/1/ovqdx77g2jsj8wnaxev7hhm308n0fix57192g00y6vxmpvhe/tinymce/5/tinymce.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <script>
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
    <style>
        .pagination { margin: 20px 0; }
        .pagination a, .pagination span { margin: 0 5px; text-decoration: none; padding: 5px 10px; border: 1px solid #ddd; border-radius: 3px; }
        .pagination .current { background-color: #007bff; color: white; border-color: #007bff; }
        .search-form { margin-bottom: 20px; }
        .search-form input[type="text"] { padding: 8px; width: 200px; }
        .search-form input[type="submit"] { padding: 8px 15px; background-color: #007bff; color: white; border: none; border-radius: 3px; }
        .widget-inner { padding: 20px; }
        .form-group { margin-bottom: 15px; }
    </style>
</head>
<body class="ttr-opened-sidebar ttr-pinned-sidebar">
    <!-- Header -->
       <header class="ttr-header">
        <!-- Header content remains unchanged -->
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


    <!-- Sidebar -->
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
                    <li><a href="${pageContext.request.contextPath}/admin/subjectsetting" class/="ttr-material-button"><span class="ttr-icon"><i class="ti-settings"></i></span><span class="ttr-label">Subject Settings</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/ClassList" class="ttr-material-button"><span class="ttr-icon"><i class="ti-book"></i></span><span class="ttr-label">Class List</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/notification" class="ttr-material-button"><span class="ttr-icon"><i class="ti-bell"></i></span><span class="ttr-label">Notifications</span></a></li>
                    <li class="ttr-seperate"></li>
                </ul>
            </nav>
        </div>
    </div>

    <!-- Main Content -->
    <main class="ttr-wrapper">
        <div class="container-fluid">
            <div class="db-breadcrumb">
                <h4 class="breadcrumb-title">Notification Management</h4>
                <ul class="db-breadcrumb-list">
                    <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>
                    <li>Notification Management</li>
                    <c:if test="${param.action == 'add' || param.action == 'edit'}">
                        <li>${param.action == 'add' ? 'Add Notification' : 'Edit Notification'}</li>
                    </c:if>
                </ul>
            </div>

            <!-- Search Form -->
            <form action="${pageContext.request.contextPath}/admin/notification" method="get" class="search-form">
                <input type="text" name="search" value="${search}" placeholder="Search by title...">
                <input type="hidden" name="action" value="list">
                <input type="submit" value="Search">
            </form>

            <div class="row">
                <div class="col-lg-12 m-b30">
                    <div class="widget-box">
                        <c:choose>
                            <c:when test="${param.action == 'add' || param.action == 'edit'}">
                                <div class="wc-title">
                                    <h4>${param.action == 'add' ? 'Add Notification' : 'Edit Notification'}</h4>
                                </div>
                                <div class="widget-inner">
                                    <c:if test="${not empty error}">
                                        <div class="alert alert-danger">${error}</div>
                                    </c:if>

                                    <form action="${pageContext.request.contextPath}/admin/notification" method="post">
                                        <input type="hidden" name="action" value="save">
                                        <input type="hidden" name="notificationId" value="${notification.notificationId}">

                                        <div class="form-group">
                                            <label>Title:</label>
                                            <input type="text" name="title" class="form-control" value="<c:out value='${notification.title}'/>" required>
                                        </div>

                                        <div class="form-group">
                                            <label>Message:</label>
                                            <textarea id="messageEditor" name="message" class="form-control"><c:out value="${notification.message}"/></textarea>
                                        </div>

                                        <div class="form-group">
                                            <label>Public:</label>
                                            <input type="checkbox" name="isPublic" ${notification.isPublic ? 'checked' : ''}>
                                        </div>

                                        <button type="submit" class="btn btn-primary" onclick="return showSaveConfirmation()">Save</button>
                                        <a href="${pageContext.request.contextPath}/admin/notification?action=list" class="btn btn-secondary">Cancel</a>
                                    </form>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="wc-title">
                                    <h4>Notification List</h4>
                                    <a href="${pageContext.request.contextPath}/admin/notification?action=add" class="btn btn-primary btn-sm">Add Notification</a>
                                </div>
                                <div class="widget-inner">
                                    <c:if test="${not empty error}">
                                        <div class="alert alert-danger">${error}</div>
                                    </c:if>

                                    <table class="table table-hover table-responsive-md">
                                        <thead>
                                            <tr>
                                              
                                                <th>Title</th>
                                                
                                                
                                                <th>Public</th>
                                                <th>Created At</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${notifications}" var="notification">
                                                <tr>
                                                  
                                                    <td><c:out value="${notification.title}"/></td>
                                                   
                                              
                                                    <td><c:out value="${notification.isPublic}"/></td>
                                                    <td><c:out value="${notification.createdAt}"/></td>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/admin/notification?action=edit&id=${notification.notificationId}" class="btn btn-sm btn-primary" style="padding: 0.25rem 0.4rem; font-size: 0.75rem;">Edit</a>
                                                        <a href="${pageContext.request.contextPath}/admin/notification?action=delete&id=${notification.notificationId}" class="btn btn-sm btn-danger" style="padding: 0.25rem 0.4rem; font-size: 0.75rem;" onclick="return confirm('Are you sure?')">Delete</a>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                            <c:if test="${empty notifications}">
                                                <tr>
                                                    <td colspan="7" class="text-center">No notifications found.</td>
                                                </tr>
                                            </c:if>
                                        </tbody>
                                    </table>

                                    <!-- Pagination -->
                                    <div class="pagination">
                                        <c:if test="${currentPage > 1}">
                                            <a href="${pageContext.request.contextPath}/admin/notification?page=${currentPage - 1}&search=${search}">Previous</a>
                                        </c:if>
                                        
                                        <c:forEach begin="1" end="${totalPages}" var="i">
                                            <c:choose>
                                                <c:when test="${i == currentPage}">
                                                    <span class="current">${i}</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <a href="${pageContext.request.contextPath}/admin/notification?page=${i}&search=${search}">${i}</a>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                        
                                        <c:if test="${currentPage < totalPages}">
                                            <a href="${pageContext.request.contextPath}/admin/notification?page=${currentPage + 1}&search=${search}">Next</a>
                                        </c:if>
                                    </div>
                                </div>
                            </c:otherwise>
                        </c:choose>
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
    <script>
        var tinymceError = '${param.tinymceError}';
    </script>
</body>
</html>