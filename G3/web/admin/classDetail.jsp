<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <title>EduChamp : Class Details</title>

        <!-- CSS files -->
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/assets.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/vendors/calendar/fullcalendar.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/typography.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/shortcodes/shortcodes.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/style.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/dashboard.css">
        <link class="skin" rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/assets/css/color/color-1.css">

        <style>
            .tab-content {
                margin-top: 20px;
            }
            .nav-tabs .nav-link.active {
                background-color: #007bff;
                color: white;
            }
            .table th, .table td {
                vertical-align: middle;
            }
            .modal-body .form-group {
                margin-bottom: 15px;
            }
            .alert {
                margin-bottom: 20px;
            }
        </style>
    </head>
    <body class="ttr-opened-sidebar ttr-pinned-sidebar">
        <!-- Header (unchanged) -->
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
                                            <span class="notification-time"><a href="#" class="fa fa-close"></a><span> 02:16</span></span>
                                        </li>
                                    </ul>
                                </div>
                            </div>
                        </li>
                        <li>
                            <a href="#" class="ttr-material-button ttr-submenu-toggle">
                                <span class="ttr-user-avatar"><img alt="" src="${pageContext.request.contextPath}/admin/assets/images/testimonials/pic3.jpg" width="32" height="32" /></span>
                            </a>
                            <div class="ttr-header-submenu">
                                <ul>
                                    <li><a href="user-profile.html">My profile</a></li>
                                    <li><a href="list-view-calendar.html">Activity</a></li>
                                    <li><a href="mailbox.html">Messages</a></li>
                                    <li><a href="${pageContext.request.contextPath}/login.html">Logout</a></li>
                                </ul>
                            </div>
                        </li>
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

        <!-- Sidebar (unchanged) -->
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
                    <h4 class="breadcrumb-title">Class Details</h4>
                    <ul class="db-breadcrumb-list">
                        <li><a href="${pageContext.request.contextPath}/"><i class="fa fa-home"></i>Home</a></li>
                        <li>Class Details</li>
                    </ul>
                </div>

                <div class="row">
                    <div class="col-lg-12 m-b30">
                        <div class="widget-box">
                            <div class="wc-title">
                                <h4>Class Details</h4>
                            </div>

                            <c:if test="${not empty success}">
                                <div class="alert alert-success" id="success-alert">${success}</div>
                            </c:if>
                                
                            <c:if test="${not empty error}">
                                <div class="alert alert-danger">${error}</div>
                            </c:if>

                            <c:if test="${not empty editClassError}">
                                <div class="alert alert-danger" role="alert">
                                    ${editClassError}
                                </div>
                            </c:if>
                                
                                <c:if test="${not empty editClassErrorName}">
                                <div class="alert alert-danger" role="alert">
                                    ${editClassErrorName}
                                </div>
                            </c:if>

                            <div class="widget-inner">
                                <!-- Tabs -->
                                <ul class="nav nav-tabs" id="classTabs" role="tablist">
                                    <li class="nav-item">
                                        <a class="nav-link active" id="details-tab" data-toggle="tab" href="#details" role="tab" aria-controls="details" aria-selected="true">Details</a>
                                    </li>
                                    <li class="nav-item">
                                        <a class="nav-link" id="milestones-tab" data-toggle="tab" href="#milestones" role="tab" aria-controls="milestones" aria-selected="false">Milestones</a>
                                    </li>
                                    <li class="nav-item">
                                        <a class="nav-link" id="team-tab" data-toggle="tab" href="#team" role="tab" aria-controls="team" aria-selected="false">Team Detail</a>
                                    </li>
                                </ul>

                                <div class="tab-content" id="classTabsContent">
                                    <!-- Details Tab (unchanged) -->
                                    <div class="tab-pane fade show active" id="details" role="tabpanel" aria-labelledby="details-tab">
                                        <form action="${pageContext.request.contextPath}/admin/classDetail?action=update&id=${clazz.classId}" method="post">
                                            <div class="form-group">
                                                <label for="classId">Class ID</label>
                                                <input type="text" id="classId" name="classId" class="form-control" value="${clazz.classId}" disabled />

                                            </div>
                                            <div class="form-group">
                                                <label for="className">Class Name</label>
                                                <input type="text" id="className" name="className" class="form-control" value="${clazz.className}" required />
                                               
                                            </div>
                                            <div class="form-group">
                                                <label for="subjectId">Subject</label>
                                                <select id="subjectId" name="subjectId" class="form-control" required>
                                                    <c:forEach var="subject" items="${subjects}">
                                                        <option value="${subject.settingId}" ${subject.settingId == clazz.subjectId ? 'selected' : ''}>${subject.name}</option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                            <div class="form-group">
                                                <label for="teacherId">Teacher</label>
                                                <select id="teacherId" name="teacherId" class="form-control" required>
                                                    <c:forEach var="teacher" items="${teachers}">
                                                        <option value="${teacher.userId}" ${teacher.userId == clazz.teacherId ? 'selected' : ''}>${teacher.fullName}</option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                            <div class="form-group">
                                                <label for="status">Status</label>
                                                <select id="status" name="status" class="form-control" required>
                                                    <option value="active" ${clazz.status == 'active' ? 'selected' : ''}>Active</option>
                                                    <option value="inactive" ${clazz.status == 'inactive' ? 'selected' : ''}>Inactive</option>
                                                </select>
                                            </div>
                                            <button type="submit" class="btn btn-success btn-sm">Update Class</button>
                                            <a href="${pageContext.request.contextPath}/admin/classDetail" class="btn btn-secondary btn-sm">Back to List</a>
                                        </form>
                                    </div>

                                    <!-- Milestones Tab -->
                                    <div class="tab-pane fade" id="milestones" role="tabpanel" aria-labelledby="milestones-tab">
                                        <h5 class="mt-3">📌 Assigned Milestones</h5>
                                        <button type="button" class="btn btn-primary btn-sm mb-3" data-toggle="modal" data-target="#addMilestoneModal">
                                            ➕ Add Milestone
                                        </button>

                                        <!-- 🔍 Search + Filter -->
                                        <div class="row mb-3">
                                            <div class="col-md-6">
                                                <input type="text" id="milestoneSearchInput" class="form-control" placeholder="🔍 Search milestone by name...">
                                            </div>
                                            <div class="col-md-4">
                                                <select id="statusFilter" class="form-control">
                                                    <option value="">📂 All Status</option>
                                                    <option value="active">⏳ Active</option>
                                                    <option value="inactive">⏳ Inactive</option>
                                                    <option value="pending">🚧 Pending</option>
                                                    <option value="completed">✅ Completed</option>
                                                </select>
                                            </div>
                                        </div>

                                        <!-- 📋 Milestone Table -->
                                        <table class="table table-bordered table-hover" id="milestoneTable">
                                            <thead class="thead-light">
                                                <tr>
                                                    <th>ID</th>
                                                    <th>Name</th>
                                                    <th>Description</th>
                                                    <th>Status</th>
                                                    <th>Start Date</th>
                                                    <th>Deadline</th>
                                                    <th>Action</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:forEach var="milestone" items="${assignedMilestones}">
                                                    <tr>
                                                        <td>${milestone.milestoneId}</td>
                                                        <td>${milestone.name}</td>
                                                        <td>${milestone.description}</td>
                                                        <td>${milestone.status}</td>
                                                        <td><fmt:formatDate value="${milestone.startIn}" pattern="yyyy-MM-dd HH:mm" /></td>
                                                        <td><fmt:formatDate value="${milestone.deadline}" pattern="yyyy-MM-dd HH:mm" /></td>
                                                        <td>
                                                            <button type="button" class="btn btn-warning btn-sm edit-milestone-btn" 
                                                                    data-toggle="modal" data-target="#editMilestoneModal"
                                                                    data-milestone-id="${milestone.milestoneId}"
                                                                    data-description="${milestone.description}"
                                                                    data-status="${milestone.status}"
                                                                    data-start-in="${milestone.startIn}"
                                                                    data-deadline="${milestone.deadline}"
                                                                    data-assignment-id="${milestone.assignmentId}">
                                                                ✏️ Edit
                                                            </button>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                                <c:if test="${empty assignedMilestones}">
                                                    <tr>
                                                        <td colspan="7" class="text-center text-muted">🚫 No milestones assigned to this class.</td>
                                                    </tr>
                                                </c:if>
                                            </tbody>
                                        </table>
                                    </div>

                                    <!-- 🔧 JavaScript: Search + Filter -->
                                    <script>
                                        document.addEventListener("DOMContentLoaded", function () {
                                            const searchInput = document.getElementById("milestoneSearchInput");
                                            const statusFilter = document.getElementById("statusFilter");
                                            const table = document.getElementById("milestoneTable").getElementsByTagName("tbody")[0];

                                            function filterTable() {
                                                const searchValue = searchInput.value.toLowerCase();
                                                const selectedStatus = statusFilter.value;

                                                Array.from(table.rows).forEach(row => {
                                                    const name = row.cells[1].textContent.toLowerCase();
                                                    const status = row.cells[3].textContent;

                                                    const matchName = name.includes(searchValue);
                                                    const matchStatus = selectedStatus === "" || status === selectedStatus;

                                                    row.style.display = (matchName && matchStatus) ? "" : "none";
                                                });
                                            }

                                            searchInput.addEventListener("input", filterTable);
                                            statusFilter.addEventListener("change", filterTable);
                                        });
                                    </script>
                                    
                                    
                                    <!-- Team Detail Tab -->
                                    <div class="tab-pane fade" id="team" role="tabpanel" aria-labelledby="team-tab">
                                        <div id="team-detail-content">Click để xem danh sách team...</div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
        </main>

        <!-- Add Milestone Modal -->
        <div class="modal fade" id="addMilestoneModal" tabindex="-1" role="dialog" aria-labelledby="addMilestoneModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="addMilestoneModalLabel">Add Milestone</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">×</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="addMilestoneForm" action="${pageContext.request.contextPath}/admin/classDetail?action=addMilestone&id=${clazz.classId}" method="post">
                            <div class="form-group">
                                <label for="assignmentId">Select Milestone<span style="color: red">*</span></label>
                                <select id="assignmentId" name="assignmentId" class="form-control" required>
                                    <option value="">-- Select Milestone --</option>
                                    <c:forEach var="milestone" items="${allMilestonesForSubject}">
                                        <option value="${milestone.settingId}" data-description="${milestone.description}">${milestone.name}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="description">Description</label>
                                <textarea id="description" name="description" class="form-control" required></textarea>
                            </div>
                            <div class="form-group">
                                <label for="startIn">Start Date<span style="color: red">*</span></label>
                                <input type="datetime-local" id="startIn" name="startIn" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="deadline">Deadline<span style="color: red">*</span></label>
                                <input type="datetime-local" id="deadline" name="deadline" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="status">Status<span style="color: red">*</span></label>
                                <select id="status" name="status" class="form-control" required>
                                    <option value="active">Active</option>
                                    <option value="pending">Pending</option>
                                    <option value="completed">Completed</option>
                                    <option value="inactive">Inactive</option>
                                </select>
                            </div>
                            <input type="hidden" name="classId" value="${clazz.classId}" />
                            <div id="addMilestoneMessage" style="display:none;"></div>
                            <c:if test="${not empty addMilestoneSuccess}">
                                <div class="alert alert-success">${addMilestoneSuccess}</div>
                            </c:if>
                            <c:if test="${not empty addMilestoneError}">
                                <div class="alert alert-danger">${addMilestoneError}</div>
                            </c:if>
                            <button type="submit" class="btn btn-primary">Add Milestone</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!-- Edit Milestone Modal -->
        <div class="modal fade" id="editMilestoneModal" tabindex="-1" role="dialog" aria-labelledby="editMilestoneModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="editMilestoneModalLabel">Edit Milestone</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">×</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="editMilestoneForm" action="${pageContext.request.contextPath}/admin/classDetail?action=editMilestone&id=${clazz.classId}" method="post">
                            <!-- milestoneId hidden -->
                            <input type="hidden" id="editMilestoneId" name="milestoneId" required>
                            <!-- Milestone name and assignmentId selection (combo box) -->
                            <div class="form-group">
                                <label for="editMilestoneName">Milestone</label>
                                <div class="input-group">
                                    <input type="text" id="editMilestoneName" class="form-control" readonly required>
                                    <input type="hidden" id="editAssignmentId" name="assignmentId" required>
                                    <div class="input-group-append">
                                        <button class="btn btn-outline-secondary dropdown-toggle" type="button" data-toggle="dropdown"></button>
                                        <div class="dropdown-menu">
                                            <c:forEach var="milestone" items="${allMilestonesForSubject}">
                                                <a class="dropdown-item" href="#" data-id="${milestone.settingId}" data-name="${milestone.name}">${milestone.name}</a>
                                            </c:forEach>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group">
                                <label for="editDescription">Description</label>
                                <textarea id="editDescription" name="description" class="form-control" required></textarea>
                            </div>
                            <div class="form-group">
                                <label for="editStartIn">Start Date</label>
                                <input type="datetime-local" id="editStartIn" name="startIn" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="editDeadline">Deadline</label>
                                <input type="datetime-local" id="editDeadline" name="deadline" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="editStatus">Status</label>
                                <select id="editStatus" name="status" class="form-control" required>
                                    <option value="active">Active</option>
                                    <option value="pending">Pending</option>
                                    <option value="completed">Completed</option>
                                    <option value="inactive">Inactive</option>
                                </select>
                            </div>
                            <input type="hidden" name="classId" value="${clazz.classId}" />
                            <div id="editMilestoneMessage" style="display:none;"></div>
                            <c:if test="${not empty sessionScope.editMilestoneSuccess}">
                                <div class="alert alert-success">${sessionScope.editMilestoneSuccess}</div>
                                <c:remove var="editMilestoneSuccess" scope="session"/>
                            </c:if>
                            <c:if test="${not empty sessionScope.editMilestoneError}">
                                <div class="alert alert-danger">${sessionScope.editMilestoneError}</div>
                                <c:remove var="editMilestoneError" scope="session"/>
                            </c:if>
                            <button type="submit" class="btn btn-primary">Save Changes</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <div class="ttr-overlay"></div>

        <!-- JS files -->
        <script src="${pageContext.request.contextPath}/admin/assets/js/jquery.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap/js/popper.min.js"></script>
        <script src="${pageContext.request.contextPath}/admin/assets/vendors/bootstrap/js/bootstrap.min.js"></script>
        <script>
            // Populate Add Milestone Modal
            $('#assignmentId').on('change', function () {
                var selectedOption = $(this).find('option:selected');
               
                $('#description').val(description || ''); // Prefill description from selected option
            });

            // Function to edit milestone
            function editMilestone(milestoneId, description, status, startIn, deadline, assignmentId, assignmentName) {
                try {
                    // Populate the form fields
                    $('#editMilestoneId').val(milestoneId || '');
                    $('#editAssignmentId').val(String(assignmentId)); // Set assignmentId
                    $('#editMilestoneName').val(assignmentName); // Set milestone name vào ô text
                    $('#editDescription').val(description || '');
                    $('#editStatus').val(status || 'active');

                    // Convert timestamps to datetime-local format (YYYY-MM-DDTHH:MM)
                    var formatDateTime = function (date) {
                        if (!date)
                            return '';
                        var d = new Date(date);
                        return d.toISOString().slice(0, 16);
                    };
                    $('#editStartIn').val(formatDateTime(startIn));
                    $('#editDeadline').val(formatDateTime(deadline));

                    // Show the modal
                    var editModal = new bootstrap.Modal(document.getElementById('editMilestoneModal'));
                    editModal.show();
                } catch (error) {
                    console.error('Error in editMilestone:', error);
                    alert('An error occurred while opening the edit modal.');
                }
            }

            // Bind click event to edit buttons
            $('.edit-milestone-btn').on('click', function () {
                var milestoneId = $(this).data('milestone-id');
                var assignmentId = $(this).data('assignment-id');
                var assignmentName = $(this).closest('tr').find('td:nth-child(2)').text(); // Lấy tên milestone từ cột Name
                var description = $(this).data('description');
                var status = $(this).data('status');
                var startIn = $(this).data('start-in');
                var deadline = $(this).data('deadline');
                editMilestone(milestoneId, description, status, startIn, deadline, assignmentId, assignmentName);
            });

            // Populate description when changing milestone in edit modal
            $('#editAssignmentId').on('change', function () {
                var selectedOption = $(this).find('option:selected');
                // Không tự động cập nhật description nữa
                var start = selectedOption.data('start');
                var deadline = selectedOption.data('deadline');
                var status = selectedOption.data('status');
                var settingId = selectedOption.val();
                // $('#editDescription').val(description || ''); // Bỏ dòng này
                if (start) {
                    var d = new Date(start);
                    $('#editStartIn').val(d.toISOString().slice(0, 16));
                }
                if (deadline) {
                    var d2 = new Date(deadline);
                    $('#editDeadline').val(d2.toISOString().slice(0, 16));
                }
                if (status) {
                    $('#editStatus').val(status);
                }
                $('#editAssignmentIdDisplay').val(settingId || '');
            });

            // Validate and format date inputs before submission
            $('#addMilestoneForm, #editMilestoneForm').on('submit', function (e) {
                var startInInput = $(this).find('input[name="startIn"]');
                var deadlineInput = $(this).find('input[name="deadline"]');
                var startIn = startInInput.val();
                var deadline = deadlineInput.val();
                var msgDiv = $(this).attr('id') === 'addMilestoneForm' ? $('#addMilestoneMessage') : $('#editMilestoneMessage');
                msgDiv.hide();

                // Validate deadline phải lớn hơn hôm nay (so sánh chỉ ngày)
                if (deadline) {
                    var deadlineDate = new Date(deadline);
                    var now = new Date();
                    // So sánh chỉ ngày, bỏ qua giờ phút giây
                    deadlineDate.setHours(0,0,0,0);
                    now.setHours(0,0,0,0);
                    if (deadlineDate <= now) {
                        e.preventDefault();
                        msgDiv.removeClass('alert-success').addClass('alert-danger').text('Deadline must be after today.').show();
                        return false;
                    }
                }
                // Validate start < deadline
                if (startIn && deadline && new Date(startIn) >= new Date(deadline)) {
                    e.preventDefault();
                    msgDiv.removeClass('alert-success').addClass('alert-danger').text('Start Date must be before Deadline.').show();
                    return false;
                }
                // Convert datetime-local format to yyyy-MM-dd HH:mm:ss
                if (startIn) {
                    startInInput.val(startIn.replace('T', ' ') + ':00');
                }
                if (deadline) {
                    deadlineInput.val(deadline.replace('T', ' ') + ':00');
                }
            });

            $('#addMilestoneForm').on('submit', function(e) {
                e.preventDefault();
                var $form = $(this);
                var formData = $form.serialize();
                $.ajax({
                    url: $form.attr('action'),
                    type: $form.attr('method'),
                    data: formData,
                    success: function(data) {
                        // Tìm message thành công hoặc lỗi trong response
                        var $response = $(data);
                        var successMsg = $response.find('.alert-success').text().trim();
                        var errorMsg = $response.find('.alert-danger').text().trim();
                        if (successMsg) {
                            $('#addMilestoneMessage').removeClass('alert-danger').addClass('alert-success').text(successMsg).show();
                            setTimeout(function() {
                                $('#addMilestoneModal').modal('hide');
                                location.reload();
                            }, 3000);
                        } else if (errorMsg) {
                            $('#addMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text(errorMsg).show();
                        } else {
                            $('#addMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text('Unknown error!').show();
                        }
                    },
                    error: function() {
                        $('#addMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text('Error adding milestone!').show();
                    }
                });
            });

            $('#editMilestoneForm').on('submit', function(e) {
                e.preventDefault();
                var $form = $(this);
                var formData = $form.serialize();
                $.ajax({
                    url: $form.attr('action'),
                    type: $form.attr('method'),
                    data: formData,
                    success: function(data) {
                        var $response = $(data);
                        var successMsg = $response.find('.alert-success').text().trim();
                        var errorMsg = $response.find('.alert-danger').text().trim();
                        if (successMsg) {
                            $('#editMilestoneMessage').removeClass('alert-danger').addClass('alert-success').text(successMsg).show();
                            setTimeout(function() {
                                $('#editMilestoneModal').modal('hide');
                                location.reload();
                            }, 3000);
                        } else if (errorMsg) {
                            $('#editMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text(errorMsg).show();
                        } else {
                            $('#editMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text('Unknown error!').show();
                        }
                    },
                    error: function() {
                        $('#editMilestoneMessage').removeClass('alert-success').addClass('alert-danger').text('Error updating milestone!').show();
                    }
                });
            });
        </script>
        <script>
            $(document).ready(function() {
                $('#team-tab').on('shown.bs.tab', function (e) {
                    var classId = '${clazz["classId"]}';
                    $('#team-detail-content').html('Đang tải...');
                    $.get('${pageContext.request.contextPath}/admin/team', { class_id: classId }, function(data) {
                        $('#team-detail-content').html(data);
                    }).fail(function(xhr) {
                        $('#team-detail-content').html('<div class="alert alert-danger">Không thể tải dữ liệu team. Vui lòng thử lại!</div>');
                    });
                });
            });
        </script>
        <script>
            // Nếu có thông báo thành công, chuyển sang tab Milestones
            $(document).ready(function() {
                if ($("#success-alert").length) {
                    $('#milestones-tab').tab('show');
                }
            });
        </script>
        <script>
            $('.dropdown-menu .dropdown-item').on('click', function(e) {
                e.preventDefault();
                var id = $(this).data('id');
                var name = $(this).data('name');
                $('#editAssignmentId').val(id);
                $('#editMilestoneName').val(name);
            });
        </script>
    </body>
</html>