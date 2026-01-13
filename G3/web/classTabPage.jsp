<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% 
    model.User user = (model.User) session.getAttribute("user");
    int roleId = (user != null) ? user.getRoleId() : -1;
    request.setAttribute("roleId", roleId);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="keywords" content="" />
    <meta name="author" content="" />
    <meta name="robots" content="" />
    <meta name="description" content="EduChamp : Education HTML Template" />
    <meta property="og:title" content="EduChamp : Education HTML Template" />
    <meta property="og:description" content="EduChamp : Education HTML Template" />
    <meta property="og:image" content="" />
    <meta name="format-detection" content="telephone=no">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link rel="icon" href="${pageContext.request.contextPath}/assets/images/favicon.ico" type="image/x-icon" />
    <link rel="shortcut icon" type="image/x-icon" href="${pageContext.request.contextPath}/assets/images/favicon.png" />
    <title>Class Details - EduChamp</title>

    <!-- Core Styles -->
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/assets.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/typography.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/shortcodes/shortcodes.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link class="skin" rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/color/color-1.css">
    <!-- Custom Styles -->
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/custom.css">
    
    <style>
        .search-box {
    display: flex;
    justify-content: flex-end;
    margin-bottom: 20px;
}

.search-input {
    width: 280px;
    padding: 10px 14px;
    border: 1px solid #ccc;
    border-radius: 25px;
    font-size: 14px;
    transition: all 0.3s ease;
    outline: none;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.search-input:focus {
    border-color: #007bff;
    box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.1);
}

    </style>
    
</head>
<body id="bg">
    <div class="page-wraper">
        <!-- Header -->
        <jsp:include page="header1.jsp" />

        <div class="breadcrumb-row">
            <div class="container">
                <ul class="list-inline">
                    <li><a href="${pageContext.request.contextPath}/index.html">Home</a></li>
                    <li>Class Details</li>
                </ul>
            </div>
        </div>

        <div class="content-block">
            <div class="section-area section-sp1">
                <div class="container" style="max-width: 1100px;">
                    <ul class="nav nav-tabs" id="classTab" role="tablist">
                        <li class="nav-item">
                            <a class="nav-link active" id="classdetail-tab" data-toggle="tab" href="#classdetail" role="tab" aria-controls="classdetail" aria-selected="true">Class Detail</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" id="milestone-tab" data-toggle="tab" href="#milestone" role="tab" aria-controls="milestone" aria-selected="false">Milestone</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" id="team-tab" data-toggle="tab" href="#team" role="tab" aria-controls="team" aria-selected="false">Team Detail</a>
                        </li>
                    </ul>
                    <div class="tab-content" id="classTabContent">
                        <!-- Messages and Errors -->
                        <c:if test="${not empty teamMessage}">
                            <div class="col-lg-12 m-b20">
                                <p class="alert alert-success">${teamMessage}</p>
                            </div>
                        </c:if>
                        <c:if test="${not empty teamError}">
                            <div class="col-lg-12 m-b20">
                                <div class="alert alert-danger">
                                    <p><b>Error:</b> ${teamError}</p>
                                </div>
                            </div>
                        </c:if>
                        <c:if test="${not empty teamImportErrors}">
                            <div class="col-lg-12 m-b20">
                                <div class="alert alert-danger">
                                    <p><b>Import Errors:</b></p>
                                    <ul>
                                        <c:forEach var="err" items="${teamImportErrors}">
                                            <li>${err}</li>
                                        </c:forEach>
                                    </ul>
                                </div>
                            </div>
                        </c:if>
                        
                        <div class="tab-pane fade show active" id="classdetail" role="tabpanel" aria-labelledby="classdetail-tab">
                            <h4>Class Information</h4>
                            <table class="table table-bordered mt-3" style="max-width: 600px;">
                                <tr><th scope="row">Class Name</th><td>${classObj.className}</td></tr>
                                <tr><th scope="row">Subject</th><td>${classObj.subjectName}</td></tr>
                                <tr><th scope="row">Teacher</th><td>${classObj.teacherName}</td></tr>
                                <tr><th scope="row">Status</th><td>${classObj.status}</td></tr>
                                <tr><th scope="row">Student Quantity</th><td>${classObj.studentCount}</td></tr>
                            </table>
                        </div>
                        <div class="tab-pane fade" id="milestone" role="tabpanel" aria-labelledby="milestone-tab">
                            <h5 class="mt-3">📌 Assigned Milestones</h5>
                            <c:if test="${roleId == 2}">
                                <button type="button" class="btn btn-primary btn-sm mb-3" data-toggle="modal" data-target="#addMilestoneModal">
                                    ➕ Add Milestone
                                </button>
                            </c:if>
                            <div class="search-box">
    <input type="text" id="milestoneSearchInput" placeholder="🔍 Search milestone..." class="search-input">
</div>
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
                                    <c:forEach var="milestone" items="${milestones}">
                                        <tr>
                                            <td>${milestone.milestoneId}</td>
                                            <td>${milestone.name}</td>
                                            <td>${milestone.description}</td>
                                            <td>${milestone.status}</td>
                                            <td>${milestone.startIn}</td>
                                            <td>${milestone.deadline}</td>
                                            <td>
                                                <c:if test="${roleId == 2}">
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
                                                </c:if>
                                            </td>
                                            <td class="actions-column" data-label="Actions">
                                                <a href="ReleaseListController?milestoneId=${milestone.milestoneId}" class="btn-action btn-detail" title="View Requirement Detail">
                                                    <i class="fa fa-paper-plane"></i> Submit
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty milestones}">
                                        <tr>
                                            <td colspan="7" class="text-center text-muted">🚫 No milestones assigned to this class.</td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                        <div class="tab-pane fade" id="team" role="tabpanel" aria-labelledby="team-tab">
                            <!-- Placeholder cho nội dung team -->
                            <div id="team-detail-content">Đang tải danh sách team...</div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Transfer/Assign Modal -->
       <div class="modal fade" id="transferModal" tabindex="-1" role="dialog" aria-labelledby="transferModalLabel" aria-hidden="true">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="transferModalLabel">Transfer/Assign Student</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">×</span>
                </button>
            </div>
            <form id="transferForm" action="${pageContext.request.contextPath}/team" method="post">
                <div class="modal-body">
                    <input type="hidden" name="action" id="modalAction" value="transfer">
                    <input type="hidden" name="class_id" value="${classObj.classId}">
                    <input type="hidden" name="student_id" id="modalStudentId">
                    <input type="hidden" name="current_team_id" id="modalCurrentTeamId">
                    <div class="form-group">
                        <label for="targetTeam">Select Target Team:</label>
                        <select class="form-control" id="targetTeam" name="new_team_id" required>
                            <option value="">-- Select Team --</option>
                            <!-- Danh sách team sẽ được cập nhật động qua JavaScript -->
                        </select>
                    </div>
                    <div class="form-group" id="isLeaderDiv">
                        <label for="isLeader">Set as Leader:</label>
                        <select class="form-control" id="isLeader" name="isLeader">
                            <option value="no">No</option>
                            <option value="yes">Yes</option>
                        </select>
                    </div>
                    <div id="transferMessage" style="display:none;"></div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal" aria-label="Close">Close</button>
                    <button type="submit" class="btn btn-primary" aria-label="Save changes">Save Changes</button>
                </div>
            </form>
        </div>
    </div>
</div>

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
                        <form id="addMilestoneForm" action="${pageContext.request.contextPath}/classTabPage?action=addMilestone&class_id=${classObj.classId}" method="post">
                            <div class="form-group">
                                <label for="assignmentId">Select Milestone</label>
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
                                <label for="startIn">Start Date</label>
                                <input type="datetime-local" id="startIn" name="startIn" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="deadline">Deadline</label>
                                <input type="datetime-local" id="deadline" name="deadline" class="form-control" required />
                            </div>
                            <div class="form-group">
                                <label for="status">Status</label>
                                <select id="status" name="status" class="form-control" required>
                                    <option value="active">Active</option>
                                    <option value="pending">Pending</option>
                                    <option value="completed">Completed</option>
                                    <option value="inactive">Inactive</option>
                                </select>
                            </div>
                            <input type="hidden" name="classId" value="${classObj.classId}" />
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
                        <form id="editMilestoneForm" action="${pageContext.request.contextPath}/classTabPage?action=editMilestone&class_id=${classObj.classId}" method="post">
                            <input type="hidden" id="editMilestoneId" name="milestoneId" required>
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
                            <input type="hidden" name="classId" value="${classObj.classId}" />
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

        <!-- Footer -->
        <footer class="footer-widgets">
            <div class="footer-top">
                <div class="container">
                    <div class="row">
                        <div class="col-lg-4 col-md-6 col-sm-6 footer-col-4">
                            <div class="widget widgets_link_info">
                                <div class="footer-logo">
                                    <img src="${pageContext.request.contextPath}/assets/images/logo.png" alt=""/>
                                </div>
                                <ul>
                                    <li><i class="fa fa-map-marker"></i><address>75k, South City, GPR Road, NY</address></li>
                                    <li><i class="fa fa-phone"></i><a href="tel:+91987-654-3210">+91 987-654-3210</a></li>
                                    <li><i class="fa fa-envelope-o"></i><a href="mailto:info@example.com">info@example.com</a></li>
                                </ul>
                            </div>
                        </div>
                        <div class="col-lg-8 col-md-6 col-sm-6 footer-col-4">
                            <div class="widget widget_gallery">
                                <h4 class="widget-title">Gallery</h4>
                                <ul>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic1.jpg" alt=""></a></li>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic2.jpg" alt=""></a></li>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic3.jpg" alt=""></a></li>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic4.jpg" alt=""></a></li>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic5.jpg" alt=""></a></li>
                                    <li><a href="javascript:;"><img src="${pageContext.request.contextPath}/assets/images/gallery/pic6.jpg" alt=""></a></li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="footer-bottom">
                <div class="container">
                    <div class="row">
                        <div class="col-lg-12 col-md-12 col-sm-12 text-center">
                            Copyright © 2023 <a href="javascript:;" class="text-primary">EduChamp</a>. All Rights Reserved.
                        </div>
                    </div>
                </div>
            </div>
        </footer>
    </div>

    <!-- JS files -->
    <script src="${pageContext.request.contextPath}/assets/js/jquery.min.js"></script>
    <script>
        window.jQuery || document.write('<script src="https://code.jquery.com/jquery-3.6.0.min.js"><\\/script>');
    </script>
    <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap/js/popper.min.js"></script>
    <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap/js/bootstrap.min.js"></script>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/vendors/bootstrap-select/bootstrap-select.min.css">
    <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap-select/bootstrap-select.min.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/functions.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/custom.js"></script>
    
    <!-- JavaScript for Team Detail AJAX Loading -->
<script>
    $(document).ready(function() {
        // Tải nội dung team detail khi kích hoạt tab
        $('#team-tab').on('shown.bs.tab', function (e) {
            var classId = '${classObj.classId}';
            if ($('#team-detail-content').data('loaded') !== classId) {
                $('#team-detail-content').html('<div class="spinner-border" role="status"><span class="sr-only">Loading...</span></div>').data('loaded', classId);
                $.ajax({
                    url: '${pageContext.request.contextPath}/team',
                    type: 'GET',
                    data: { class_id: classId },
                    headers: { 'X-Requested-With': 'XMLHttpRequest' },
                    success: function(data) {
                        $('#team-detail-content').html(data);
                    },
                    error: function(xhr) {
                        $('#team-detail-content').html('<div class="alert alert-danger">Không thể tải dữ liệu team. Vui lòng thử lại!</div>');
                    }
                });
            }
        });

        // Kích hoạt tab Team Detail nếu có query string tab=team hoặc hash #team
        var urlParams = new URLSearchParams(window.location.search);
        if (urlParams.get('tab') === 'team' || window.location.hash === '#team') {
            $('#classTab a[href="#team"]').tab('show');
        }

        // Xử lý mở modal Transfer/Assign
        $('#transferModal').on('show.bs.modal', function (event) {
            var button = $(event.relatedTarget);
            var studentId = button.data('student-id');
            var studentName = button.data('student-name');
            var currentTeamId = button.data('current-team-id');
            var isLeader = button.data('is-leader');
            var modal = $(this);
            
            modal.find('#modalStudentId').val(studentId);
            modal.find('#modalCurrentTeamId').val(currentTeamId);
            modal.find('#isLeader').val(isLeader === 'yes' ? 'yes' : 'no');
            modal.find('#transferMessage').hide();
            modal.find('#transferModalLabel').text(currentTeamId == 0 ? 'Assign Student: ' + studentName : 'Transfer Student: ' + studentName);

            // Tải danh sách team động
            $.ajax({
                url: '${pageContext.request.contextPath}/team',
                type: 'GET',
                data: { class_id: '${classObj.classId}', action: 'list' },
                headers: { 'X-Requested-With': 'XMLHttpRequest' },
                success: function(data) {
                    var $response = $(data);
                    var teams = [];
                    $response.find('#teamAccordion .card').each(function() {
                        var teamId = $(this).find('[data-team-id]').data('team-id');
                        var teamName = $(this).find('[data-team-name]').data('team-name');
                        if (teamId != currentTeamId) {
                            teams.push({ id: teamId, name: teamName });
                        }
                    });
                    var $targetTeam = modal.find('#targetTeam');
                    $targetTeam.empty().append('<option value="">-- Select Team --</option>');
                    teams.forEach(function(team) {
                        $targetTeam.append('<option value="' + team.id + '">' + team.name + '</option>');
                    });
                    $targetTeam.append('<option value="0">Waiting List</option>');
                    if (currentTeamId == 0) {
                        $targetTeam.find('option[value="0"]').prop('disabled', true);
                    }
                },
                error: function(xhr) {
                    modal.find('#transferMessage').removeClass('alert-success').addClass('alert-danger').text('Error loading teams').show();
                }
            });
        });

        // Xử lý submit form Transfer/Assign
        $('#transferForm').on('submit', function(e) {
            e.preventDefault();
            var $form = $(this);
            var formData = $form.serialize();
            var classId = $('#modalStudentId').val();
            
            if (!classId || classId.trim() === '') {
                $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text('Student ID is missing. Please try again.').show();
                return false;
            }
            
            if (!$('#targetTeam').val() || $('#targetTeam').val().trim() === '') {
                $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text('Please select a target team.').show();
                return false;
            }
            
            $.ajax({
                url: $form.attr('action'),
                type: $form.attr('method'),
                data: formData,
                headers: { 'X-Requested-With': 'XMLHttpRequest' },
                success: function(data) {
                    var $response = $(data);
                    var errorText = $response.find('.alert-danger').text().trim();
                    var successText = $response.find('.alert-success').text().trim();
                    if (errorText) {
                        $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text(errorText).show();
                    } else {
                        $('#transferMessage').removeClass('alert-danger').addClass('alert-success').text(successText || 'Student transferred successfully!').show();
                        setTimeout(function() {
                            $('#transferModal').modal('hide');
                            $('.modal-backdrop').remove();
                            location.reload();
                        }, 1000);
                    }
                },
                error: function(xhr) {
                    var errorMessage = xhr.responseJSON ? xhr.responseJSON.message : xhr.statusText;
                    if (xhr.status === 403) {
                        errorMessage = 'Bạn không có quyền thực hiện hành động này.';
                    } else if (xhr.status === 404) {
                        errorMessage = 'Không tìm thấy tài nguyên.';
                    }
                    $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text('Error: ' + errorMessage).show();
                }
            });
        });
    });
</script>

    <!-- Milestone JavaScript -->
    <script>
        $('#addMilestoneForm').on('submit', function(e) {
            e.preventDefault();
            var $form = $(this);
            var formData = $form.serialize();
            $('#addMilestoneMessage').hide().removeClass('alert-success alert-danger').text('');
            $.ajax({
                url: $form.attr('action'),
                type: $form.attr('method'),
                data: formData,
                success: function(data) {
                    var $response = $(data);
                    var errorMsg = $response.find('.alert-danger').first().text().trim();
                    var successMsg = $response.find('.alert-success').first().text().trim();
                    if (successMsg) {
                        $('#addMilestoneMessage').removeClass('alert-danger').addClass('alert-success').text(successMsg).show();
                        setTimeout(function() {
                            $('#addMilestoneModal').modal('hide');
                            location.reload();
                        }, 1500);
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

        function editMilestone(milestoneId, description, status, startIn, deadline, assignmentId, assignmentName) {
            try {
                $('#editMilestoneId').val(milestoneId);
                $('#editAssignmentId').val(String(assignmentId));
                $('#editMilestoneName').val(assignmentName);
                $('#editDescription').val(description || '');
                $('#editStatus').val(status || 'active');
                var formatDateTime = function (date) {
                    if (!date) return '';
                    var d = new Date(date);
                    return d.toISOString().slice(0, 16);
                };
                $('#editStartIn').val(formatDateTime(startIn));
                $('#editDeadline').val(formatDateTime(deadline));
                $('#editMilestoneMessage').hide().removeClass('alert-success alert-danger').text('');
            } catch (error) {
                console.error('Error in editMilestone:', error);
                alert('An error occurred while opening the edit modal.');
            }
        }

        $('.edit-milestone-btn').on('click', function () {
            var milestoneId = $(this).data('milestone-id');
            var assignmentId = $(this).data('assignment-id');
            var assignmentName = $(this).closest('tr').find('td:nth-child(2)').text();
            var description = $(this).data('description');
            var status = $(this).data('status');
            var startIn = $(this).data('start-in');
            var deadline = $(this).data('deadline');
            editMilestone(milestoneId, description, status, startIn, deadline, assignmentId, assignmentName);
        });

        $('.dropdown-menu .dropdown-item').on('click', function(e) {
            e.preventDefault();
            var id = $(this).data('id');
            var name = $(this).data('name');
            $('#editAssignmentId').val(id);
            $('#editMilestoneName').val(name);
        });

        $('#editMilestoneForm').on('submit', function(e) {
            e.preventDefault();
            var $form = $(this);
            var formData = $form.serialize();
            $('#editMilestoneMessage').hide().removeClass('alert-success alert-danger').text('');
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
                        }, 1500);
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
    document.getElementById('milestoneSearchInput').addEventListener('keyup', function () {
        let filter = this.value.toUpperCase();
        let table = document.getElementById('milestoneTable');
        let rows = table.getElementsByTagName('tbody')[0].getElementsByTagName('tr');

        for (let i = 0; i < rows.length; i++) {
            let cells = rows[i].getElementsByTagName('td');
            let match = false;

            for (let j = 0; j < cells.length - 2; j++) { // Trừ 2 cột cuối là hành động
                let cell = cells[j];
                if (cell && cell.textContent.toUpperCase().indexOf(filter) > -1) {
                    match = true;
                    break;
                }
            }

            rows[i].style.display = match ? '' : 'none';
        }
    });
</script>

</body>
</html>