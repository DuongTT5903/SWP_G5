<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <title>EduChamp : Class List</title>

    <!-- CSS files -->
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
                <h4 class="breadcrumb-title">Class List</h4>
                <ul class="db-breadcrumb-list">
                    <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>
                    <li>Class List</li>
                </ul>
            </div>

            <div class="row">
                <div class="col-lg-12 m-b30">
                    <div class="widget-box">
                        <div class="wc-title">
                            <h4>Class List</h4>
                        </div>

                        <!-- Debug: Check subjects list -->
                        <c:if test="${empty subjects}">
                            <div class="alert alert-warning">No subjects loaded!</div>
                        </c:if>
                        

                         <c:if test="${not empty sessionScope.success}">
                            <div class="alert alert-success">${sessionScope.success}</div>
                            <c:remove var="success" scope="session" />
                        </c:if>
                            
                        <c:if test="${not empty sessionScope.error}">
                            <div class="alert alert-danger">${sessionScope.error}</div>
                            <c:remove var="error" scope="session" />
                        </c:if>

                        <div class="widget-inner">
                            <!-- Add Class Button -->
                            <div class="mb-3">
                                <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#addClassModal">Add Class</button>
                            </div>

                            <!-- Search Form -->
                            <form method="get" action="${pageContext.request.contextPath}/admin/ClassList" class="mb-3 d-flex justify-content-end align-items-center" style="gap: 10px;">
                                <input type="hidden" name="action" value="list" />
                                <input type="text" name="keyword" value="${keyword}" class="form-control" style="width: 300px;" placeholder="Search by class name" />
                                <select name="order" class="form-control" style="width: 150px;">
                                    <option value="asc" ${order == 'asc' ? 'selected' : ''}>Ascending quantity</option>
                                    <option value="desc" ${order == 'desc' ? 'selected' : ''}>Descending quantity</option>
                                </select>
                                <button type="submit" class="btn btn-primary btn-sm">Search</button>
                            </form>

                            <!-- Class List Table -->
                            <table class="table table-hover table-responsive-md">
                                <thead>
                                    <tr>
                                        <th>Class ID</th>
                                        <th>Class Name</th>
                                        <th>Subject Name</th>
                                        <th>Teacher Name</th>
                                        <th>Student Quantity</th>
                                        <th>Status</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:choose>
                                        <c:when test="${not empty classList}">
                                            <c:forEach var="clazz" items="${classList}">
                                                <tr>
                                                    <td>${clazz.classId}</td>
                                                    <td>${clazz.className}</td>
                                                    <td>${clazz.subjectName}</td>
                                                    <td>${clazz.teacherName}</td>
                                                    <td>${clazz.studentCount}</td>
                                                    <td>
                                                        <c:choose>
                                                            <c:when test="${clazz.status == 'active'}">
                                                                <span class="badge badge-success">Active</span>
                                                            </c:when>
                                                            <c:otherwise>
                                                                <span class="badge badge-danger">Inactive</span>
                                                            </c:otherwise>
                                                        </c:choose>
                                                    </td>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/admin/classDetail?action=edit&id=${clazz.classId}" class="btn btn-sm btn-primary" style="padding: 0.25rem 0.4rem; font-size: 0.75rem;">View</a>
                                                        
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </c:when>
                                        <c:otherwise>
                                            <tr>
                                                <td colspan="7" class="text-center">No classes found.</td>
                                            </tr>
                                        </c:otherwise>
                                    </c:choose>
                                </tbody>
                            </table>

                            <!-- Pagination -->
                            <nav aria-label="Page navigation example" class="mt-3">
                                <ul class="pagination justify-content-center">
                                    <c:if test="${currentPage > 1}">
                                        <li class="page-item">
                                            <a class="page-link" href="?action=list&page=${currentPage - 1}&keyword=${keyword}&order=${order}">Previous</a>
                                        </li>
                                    </c:if>
                                    <c:forEach var="i" begin="1" end="${totalPages}">
                                        <li class="page-item ${i == currentPage ? 'active' : ''}">
                                            <a class="page-link" href="?action=list&page=${i}&keyword=${keyword}&order=${order}">${i}</a>
                                        </li>
                                    </c:forEach>
                                    <c:if test="${currentPage < totalPages}">
                                        <li class="page-item">
                                            <a class="page-link" href="?action=list&page=${currentPage + 1}&keyword=${keyword}&order=${order}">Next</a>
                                        </li>
                                    </c:if>
                                </ul>
                            </nav>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Add Class Modal -->
<div class="modal fade" id="addClassModal" tabindex="-1" role="dialog" aria-labelledby="addClassModalLabel" aria-hidden="true">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="addClassModalLabel">Add New Class</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <form id="addClassForm" action="${pageContext.request.contextPath}/admin/ClassList" method="post" class="needs-validation" novalidate>
                    <input type="hidden" name="action" value="add" />
                    
                    <!-- Class Name -->
                    <div class="form-group">
                        <label for="className">Class Name<span style="color: red">*</span></label>
                        <input type="text" id="className" name="className" class="form-control" required />
                        <div class="invalid-feedback">Please enter the class name.</div>
                    </div>

                    <!-- Subject Name -->
                    <div class="form-group">
                        <label for="subjectId">Subject<span style="color: red">*</span></label>
                        <select id="subjectId" name="subjectId" class="form-control" required>
                            <option value="" disabled selected>Select Subject</option>
                            <c:forEach var="subject" items="${subjects}">
                                <option value="${subject.settingId}">${subject.name}</option>
                            </c:forEach>
                        </select>
                        <div class="invalid-feedback">Please select a subject.</div>
                    </div>

                    <!-- Teacher Name -->
                    <div class="form-group">
                        <label for="teacherId">Teacher<span style="color: red">*</span></label>
                        <select id="teacherId" name="teacherId" class="form-control" required>
                            <option value="" disabled selected>Select Teacher</option>
                            <c:forEach var="teacher" items="${teachers}">
                                <option value="${teacher.userId}">${teacher.fullName}</option>
                            </c:forEach>
                        </select>
                        <div class="invalid-feedback">Please select a teacher.</div>
                    </div>

                    <!-- Status -->
                    <div class="form-group">
                        <label for="status">Status<span style="color: red">*</span></label>
                        <select id="status" name="status" class="form-control" required>
                            <option value="" disabled selected>Select Status</option>
                            <option value="active">Active</option>
                            <option value="inactive">Inactive</option>
                        </select>
                        <div class="invalid-feedback">Please select a status.</div>
                    </div>

                    <!-- Submit -->
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">Add Class</button>
                    </div>
                </form>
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

    <!-- JavaScript for Modal -->
    <script>
        $(document).ready(function() {
            $('#addClassModal').on('show.bs.modal', function() {
                console.log('Modal is being shown');
            });
        });
    </script>
    
    
    <script>
    document.addEventListener("DOMContentLoaded", function () {
        const form = document.getElementById("addClassForm");

        form.addEventListener("submit", function (event) {
            if (!form.checkValidity()) {
                event.preventDefault(); // Ngăn form gửi đi
                event.stopPropagation();
                form.classList.add('was-validated'); // Thêm class để Bootstrap hiển thị lỗi
            }
        });
    });
</script>
</body>

</html>