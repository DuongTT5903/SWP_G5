<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <title>EduChamp : Settings Management</title>

        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/assets.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/typography.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/shortcodes/shortcodes.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/style.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/dashboard.css" />
        <link class="skin" rel="stylesheet" href="${pageContext.request.contextPath}/admin/assets/css/color/color-1.css" />
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">

        <style>
            .setting-card {
                transition: transform 0.2s;
            }
            .setting-card:hover {
                transform: translateY(-2px);
                box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            }
            .badge-role {
                background-color: #6f42c1;
            }
            .badge-subject {
                background-color: #20c997;
            }
            .badge-level {
                background-color: #fd7e14;
            }
            .badge-status {
                background-color: #0d6efd;
            }
            .ttr-sidebar {
                transition: all 0.3s ease;
            }
            .ttr-sidebar.ttr-closed-sidebar {
                width: 0;
                overflow: hidden;
            }
            .pagination {
                justify-content: center;
                margin-top: 20px;
            }
            .pagination .page-link {
                margin: 0 5px;
            }
        </style>
    </head>

    <body class="ttr-opened-sidebar ttr-pinned-sidebar">

        <!-- Header (abridged for brevity) -->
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

        <!-- Sidebar (abridged) -->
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
                    <li><a href="${pageContext.request.contextPath}/admin/notification" class="ttr-material-button"><span class="ttr-icon"><i class="ti-bell"></i></span><span class="ttr-label">Notifications</span></a></li>
                    <li class="ttr-seperate"></li>
                </ul>
                </nav>
            </div>
        </div>

        <!-- Main content -->
        <main class="ttr-wrapper">
            <div class="container-fluid">
                <div class="db-breadcrumb">
                    <h4 class="breadcrumb-title">Settings Management</h4>
                    <ul class="db-breadcrumb-list">
                        <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>

                    </ul>
                </div>

                <!-- Debug Info -->

                <div class="row">
                    <div class="col-lg-12 m-b30">
                        <div class="widget-box">
                            <div class="wc-title">

                            </div>

                            <c:if test="${not empty sessionScope.success}">
                                <div class="alert alert-success">${sessionScope.success}</div>
                                <c:remove var="success" scope="session" />
                            </c:if>
                            <c:if test="${not empty message}">
                                <div class="alert alert-success alert-dismissible fade show" role="alert">
                                    <c:out value="${message}" />
                                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                                </div>
                            </c:if>
                          

                            <div class="widget-inner">
                                <div class="d-flex justify-content-between align-items-center mb-4">

                                    <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addSettingModal">
                                        <i class="fas fa-plus"></i> Add New Setting
                                    </button>
                                </div>

                                <!-- Filter and Search Form -->
                                <div class="card mb-4">
                                    <div class="card-body">
                                        <h5 class="card-title">Filter & Search Settings</h5>
                                        <form action="${pageContext.request.contextPath}/admin/setting" method="get" class="row g-3">
                                            <input type="hidden" name="action" value="search">
                                            <div class="col-md-3">
                                                <input type="text" name="name" class="form-control" placeholder="Search by name" value="${param.name}">
                                            </div>

                                            <div class="col-md-3">
                                                <select name="type" class="form-select">
                                                    <option value="all">All Types</option>
                                                    <c:forEach var="type" items="${types}">
                                                        <option value="${type}" ${selectedType eq type ? 'selected' : ''}><c:out value="${type}" /></option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                            <div class="col-md-3">
                                                <button type="submit" class="btn btn-outline-primary">Search & Filter</button>
                                            </div>
                                        </form>
                                    </div>
                                </div>

                                <!-- Settings Table -->
                                <c:choose>
                                    <c:when test="${not empty settings}">
                                        <div class="table-responsive">
                                            <table class="table table-bordered align-middle">
                                                <thead class="table-light">
                                                    <tr>
                                                        <th>ID</th>
                                                        <th>Name</th>
                                                        <th>Type</th>
                                                        <th>Description</th>
                                                        <th>Status</th>
                                                        <th>Actions</th>
                                                    </tr>
                                                </thead>
                                                <tbody>
                                                    <c:forEach var="setting" items="${settings}">
                                                        <tr>
                                                            <td><c:out value="${setting.settingId}" /></td>
                                                            <td><c:out value="${setting.name}" /></td>
                                                            <td><span class="badge badge-${fn:toLowerCase(setting.type)}"><c:out value="${setting.type}" /></span></td>
                                                            <td><c:out value="${setting.description != null ? setting.description : 'No description available'}" /></td>
                                                            <td>
                                                                <span class="badge ${setting.status eq 'active' ? 'bg-success' : 'bg-secondary'}"><c:out value="${setting.status}" /></span>
                                                            </td>
                                                            <td>
                                                                <div class="btn-group" role="group">
                                                                    <a href="${pageContext.request.contextPath}/admin/setting?action=detail&id=${setting.settingId}" 
                                                                       class="btn btn-outline-primary btn-sm">View</a>
                                                                    <button type="button" class="btn btn-outline-warning btn-sm"
                                                                            onclick="editSetting('${setting.settingId}', '${setting.name}', '${setting.type}', '${setting.description}', '${setting.status}')">
                                                                        Edit
                                                                    </button>
                                                                    <button type="button" class="btn btn-outline-info btn-sm"
                                                                            onclick="changeStatus('${setting.settingId}', '${setting.status}')">
                                                                        <c:choose>
                                                                            <c:when test="${setting.status eq 'active'}">
                                                                                <i class="fas fa-toggle-on"></i> Deactivate
                                                                            </c:when>
                                                                            <c:otherwise>
                                                                                <i class="fas fa-toggle-off"></i> Activate
                                                                            </c:otherwise>
                                                                        </c:choose>
                                                                    </button>

                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </c:forEach>
                                                </tbody>
                                            </table>
                                        </div>

                                        <!-- Pagination Controls -->
                                        <nav aria-label="Page navigation">
                                            <ul class="pagination">
                                                <li class="page-item ${pageIndex <= 1 ? 'disabled' : ''}">
                                                    <a class="page-link" href="${pageContext.request.contextPath}/admin/setting?action=${empty param.action || param.action == 'list' ? 'list' : param.action == 'filter' ? 'filter' : 'search'}&pageIndex=${pageIndex - 1}&pageSize=${pageSize}${param.action == 'filter' ? '&type=' += selectedType : ''}${param.action == 'search' ? '&name=' += param.name += '&description=' += param.description += '&type=' += selectedType : ''}" aria-disabled="${pageIndex <= 1}">Previous</a>
                                                </li>
                                                <c:forEach begin="1" end="${totalPages}" var="i">
                                                    <li class="page-item ${i == pageIndex ? 'active' : ''}">
                                                        <a class="page-link" href="${pageContext.request.contextPath}/admin/setting?action=${empty param.action || param.action == 'list' ? 'list' : param.action == 'filter' ? 'filter' : 'search'}&pageIndex=${i}&pageSize=${pageSize}${param.action == 'filter' ? '&type=' += selectedType : ''}${param.action == 'search' ? '&name=' += param.name += '&description=' += param.description += '&type=' += selectedType : ''}">${i}</a>
                                                    </li>
                                                </c:forEach>
                                                <li class="page-item ${pageIndex >= totalPages ? 'disabled' : ''}">
                                                    <a class="page-link" href="${pageContext.request.contextPath}/admin/setting?action=${empty param.action || param.action == 'list' ? 'list' : param.action == 'filter' ? 'filter' : 'search'}&pageIndex=${pageIndex + 1}&pageSize=${pageSize}${param.action == 'filter' ? '&type=' += selectedType : ''}${param.action == 'search' ? '&name=' += param.name += '&description=' += param.description += '&type=' += selectedType : ''}" aria-disabled="${pageIndex >= totalPages}">Next</a>
                                                </li>
                                            </ul>
                                        </nav>
                                        <div class="text-center">
                                            <p>Showing ${settings.size()} of ${totalSettings} settings (Page ${pageIndex} of ${totalPages})</p>
                                        </div>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="alert alert-info text-center">
                                            <h4>No Settings Found</h4>
                                            <p>No settings match your current filter or search criteria.</p>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </main>

        <!-- Modals -->
<!-- Add Modal -->
<div class="modal fade" id="addSettingModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}/admin/setting" method="post" id="settingForm">
                <input type="hidden" name="action" value="add">
                <div class="modal-header">
                    <h5 class="modal-title">Add New Setting</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <!-- Debug Error -->
                  
                    <!-- Error Message -->
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <c:out value="${error}" />
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    <div class="mb-3">
                        <label for="name" class="form-label">Name</label>
                        <input type="text" class="form-control" id="name" name="name" value="${param.name}" required>
                    </div>
                    <div class="mb-3">
                        <label for="type" class="form-label">Type</label>
                        <select name="type" id="type" class="form-select" required>
                            <option value="a">-- Select Type --</option>
                            <option value="NULL" ${param.type == 'NULL' ? 'selected' : ''}>Add Type</option>
                            <c:forEach var="type" items="${types}">
                                <option value="${type}" ${param.type == type ? 'selected' : ''}><c:out value="${type}" /></option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="3">${param.description}</textarea>
                    </div>
                    <div class="mb-3">
                        <label for="status" class="form-label">Status</label>
                        <select class="form-select" id="status" name="status" required>
                            <option value="active" ${param.status == 'active' ? 'selected' : ''}>Active</option>
                            <option value="inactive" ${param.status == 'inactive' ? 'selected' : ''}>Inactive</option>
                        </select>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary">Add Setting</button>
                </div>
            </form>
        </div>
    </div>
</div>
</div>

      <!-- Edit Modal -->
<div class="modal fade" id="editSettingModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}/admin/setting" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="settingId" id="editSettingId">
                <div class="modal-header">
                    <h5 class="modal-title">Edit Setting</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <!-- Debug Error -->
                    <c:out value="Debug: Error attribute = ${error}" />
                    <!-- Error Message -->
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <c:out value="${error}" />
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    <div class="mb-3">
                        <label for="editName" class="form-label">Name</label>
                        <input type="text" class="form-control" id="editName" name="name" required>
                    </div>
                    <div class="mb-3 position-relative">
                        <label for="editType" class="form-label">Type</label>
                        <div class="input-group">
                            <input type="text" name="type" class="form-control" id="editType" readonly required>
                            <button class="btn btn-outline-secondary dropdown-toggle" type="button" id="typeDropdownButton" data-bs-toggle="dropdown" aria-expanded="false">
                                <span class="visually-hidden">Toggle Dropdown</span>
                            </button>
                            <ul class="dropdown-menu" aria-labelledby="typeDropdownButton">
                                <c:forEach var="typeItem" items="${types}">
                                    <li><a class="dropdown-item" href="#" data-value="${typeItem}"><c:out value="${typeItem}" /></a></li>
                                </c:forEach>
                            </ul>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label for="editDescription" class="form-label">Description</label>
                        <textarea class="form-control" id="editDescription" name="description" rows="3"></textarea>
                    </div>
                    <div class="mb-3">
                        <label for="editStatus" class="form-label">Status</label>
                        <select class="form-select" id="editStatus" name="status" required>
                            <option value="active">Active</option>
                            <option value="inactive">Inactive</option>
                        </select>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-warning">Update Setting</button>
                </div>
            </form>
        </div>
    </div>
</div>

                            <script>
                                document.addEventListener('DOMContentLoaded', function () {
                                    const input = document.getElementById('editType');
                                    const dropdownItems = document.querySelectorAll('#typeDropdownButton + .dropdown-menu .dropdown-item');

                                    dropdownItems.forEach(item => {
                                        item.addEventListener('click', function (e) {
                                            e.preventDefault();
                                            input.value = this.getAttribute('data-value');
                                        });
                                    });

                                    // Handle arrow key navigation
                                    input.addEventListener('keydown', function (e) {
                                        if (e.key === 'ArrowDown' || e.key === 'ArrowUp') {
                                            e.preventDefault();
                                            const dropdown = document.getElementById('typeDropdownButton');
                                            dropdown.click(); // Simulate click to open dropdown
                                        }
                                    });
                                });
                            </script>
                           
                  
            
         
      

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
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>

        <!-- JavaScript -->
       <script>
document.addEventListener('DOMContentLoaded', function () {
    // Sidebar toggle functionality
    const toggleButton = document.querySelector('.ttr-toggle-sidebar');
    const sidebar = document.querySelector('.ttr-sidebar');
    const body = document.body;

    if (toggleButton && sidebar) {
        toggleButton.addEventListener('click', function () {
            sidebar.classList.toggle('ttr-closed-sidebar');
            body.classList.toggle('ttr-opened-sidebar');
            const openIcon = toggleButton.querySelector('.ttr-open-icon');
            const closeIcon = toggleButton.querySelector('.ttr-close-icon');
            if (sidebar.classList.contains('ttr-closed-sidebar')) {
                openIcon.style.display = 'block';
                closeIcon.style.display = 'none';
            } else {
                openIcon.style.display = 'none';
                closeIcon.style.display = 'block';
            }
        });
    } else {
        console.error('Sidebar or toggle button not found.');
    }

    // Type dropdown for Edit Modal
    const typeDropdownItems = document.querySelectorAll('#typeDropdownButton + .dropdown-menu .dropdown-item');
    const editTypeInput = document.getElementById('editType');

    typeDropdownItems.forEach(item => {
        item.addEventListener('click', function (e) {
            e.preventDefault();
            editTypeInput.value = this.getAttribute('data-value');
        });
    });

    // Handle arrow key navigation for Type dropdown
    editTypeInput.addEventListener('keydown', function (e) {
        if (e.key === 'ArrowDown' || e.key === 'ArrowUp') {
            e.preventDefault();
            const dropdown = document.getElementById('typeDropdownButton');
            dropdown.click(); // Simulate click to open dropdown
        }
    });

    // Auto-open modals if error exists
    const error = "${error}";
    const action = "${param.action}";
    if (error && error.trim() !== "") {
        if (action === "add") {
            try {
                var addModal = new bootstrap.Modal(document.getElementById('addSettingModal'));
                addModal.show();
            } catch (e) {
                console.error("Error opening add modal:", e);
            }
        } else if (action === "update") {
            try {
                var editModal = new bootstrap.Modal(document.getElementById('editSettingModal'));
                editModal.show();
            } catch (e) {
                console.error("Error opening edit modal:", e);
            }
        }
    }
});

function editSetting(id, name, type, description, status) {
    try {
        document.getElementById('editSettingId').value = id || '';
        document.getElementById('editName').value = name || '';
        document.getElementById('editType').value = type || '';
        document.getElementById('editDescription').value = description || '';
        document.getElementById('editStatus').value = status || 'active';

        var editModal = new bootstrap.Modal(document.getElementById('editSettingModal'));
        editModal.show();
    } catch (error) {
        console.error('Error in editSetting:', error);
        alert('An error occurred while opening the edit modal.');
    }
}

function changeStatus(settingId, currentStatus) {
    const action = currentStatus === 'active' ? 'deactivate' : 'activate';
    const message = `Are you sure you want to ${action} this setting?`;

    if (confirm(message)) {
        var form = document.createElement('form');
        form.method = 'POST';
        form.action = '${pageContext.request.contextPath}/admin/setting';

        var actionInput = document.createElement('input');
        actionInput.type = 'hidden';
        actionInput.name = 'action';
        actionInput.value = 'changeStatus';

        var idInput = document.createElement('input');
        idInput.type = 'hidden';
        idInput.name = 'settingId';
        idInput.value = settingId;

        form.appendChild(actionInput);
        form.appendChild(idInput);
        document.body.appendChild(form);
        form.submit();
    }
}

function deleteSetting(id) {
    if (confirm('Are you sure you want to delete this setting?')) {
        var form = document.createElement('form');
        form.method = 'POST';
        form.action = '${pageContext.request.contextPath}/admin/setting';

        var actionInput = document.createElement('input');
        actionInput.type = 'hidden';
        actionInput.name = 'action';
        actionInput.value = 'delete';

        var idInput = document.createElement('input');
        idInput.type = 'hidden';
        idInput.name = 'settingId';
        idInput.value = id;

        form.appendChild(actionInput);
        form.appendChild(idInput);
        document.body.appendChild(form);
        form.submit();
    }
}
</script>
    </body>
</html>