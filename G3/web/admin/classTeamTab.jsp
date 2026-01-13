<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>

<input type="hidden" id="contextPathHolder" value="${pageContext.request.contextPath}"/>
<div class="container mt-3" id="team-detail-content" data-class-id="${classObj.classId}">
    <h5>Team Detail</h5>
    <div class="col-lg-12 m-b30">
        <div class="accordion" id="teamAccordion">
            <c:forEach var="team" items="${teams}" varStatus="loop">
                <div class="card">
                    <div class="card-header" id="heading${loop.index}">
                        <h2 class="m-b0 d-flex align-items-center">
                            <button class="btn btn-link" type="button" data-toggle="collapse"
                                    data-target="#collapse${loop.index}" aria-expanded="false"
                                    aria-controls="collapse${loop.index}">
                                Team: <span id="teamNameDisplay${team.teamId}">${team.teamName}</span>
                            </button>
                            <button class="btn btn-sm btn-warning ml-2" data-toggle="modal" data-target="#editTeamModal"
                                    data-team-id="${team.teamId}" data-team-name="${team.teamName}">Edit Name</button>
                        </h2>
                    </div>
                    <div id="collapse${loop.index}" class="collapse"
                         aria-labelledby="heading${loop.index}" data-parent="#teamAccordion">
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered table-hover">
                                    <thead>
                                        <tr>
                                            <th>Student ID</th>
                                            <th>Full Name</th>
                                            <th>Email</th>
                                            <th>Is Leader</th>
                                            <th>Actions</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="member" items="${team.classStudents}">
                                            <tr>
                                                <td>${member.studentId}</td>
                                                <td>${member.fullName}</td>
                                                <td>${member.email}</td>
                                                <td class="leader-star">${member.isLeader == 'yes' ? '★' : ''}</td>
                                                <td>
                                                    <c:if test="${sessionScope.user.roleId == 1 || sessionScope.user.roleId == 2}">
                                                        <button class="btn btn-primary action-btn" data-toggle="modal" data-target="#transferModal"
                                                                data-student-id="${member.studentId}" 
                                                                data-student-name="${member.fullName}"
                                                                data-current-team-id="${team.teamId}"
                                                                data-is-leader="${member.isLeader}">
                                                            Transfer
                                                        </button>
                                                        <button class="btn btn-danger action-btn remove-btn"
                                                                onclick="removeStudent(${member.studentId}, '${member.fullName}', ${classObj.classId})"
                                                                aria-label="Remove ${member.fullName} from team">Remove</button>
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    <c:if test="${sessionScope.user.roleId == 1 || sessionScope.user.roleId == 2}">
        <div class="col-lg-12 m-b30">
            <h2 class="m-b20">Waiting List</h2>
            <div class="table-responsive">
                <table class="table table-bordered table-hover">
                    <thead>
                        <tr>
                            <th>Student ID</th>
                            <th>Full Name</th>
                            <th>Email</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="student" items="${waitingList}">
                            <tr>
                                <td>${student.studentId}</td>
                                <td>${student.fullName}</td>
                                <td>${student.email}</td>
                                <td>
                                    <c:if test="${sessionScope.user.roleId == 1 || sessionScope.user.roleId == 2}">
                                        <button class="btn btn-primary action-btn" data-toggle="modal" data-target="#transferModal"
                                                data-student-id="${student.studentId}" 
                                                data-student-name="${student.fullName}"
                                                data-current-team-id="0"
                                                data-is-leader="${student.isLeader}">
                                            Assign
                                        </button>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
        <!-- Nút mở modal Import/Export -->
        <div class="col-lg-12 m-b20">
            <button class="btn btn-primary" data-toggle="modal" data-target="#importExportModal">Import/Export Excel</button>
        </div>
        <!-- Modal Import/Export -->
        <div class="modal fade" id="importExportModal" tabindex="-1" role="dialog" aria-labelledby="importExportModalLabel" aria-hidden="true">
          <div class="modal-dialog" role="document">
            <div class="modal-content">
              <div class="modal-header">
                <h5 class="modal-title" id="importExportModalLabel">Import/Export Class Roster</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                  <span aria-hidden="true">×</span>
                </button>
              </div>
              <div class="modal-body">
                <!-- Export Form -->
                <form id="exportExcelForm" method="get" action="${pageContext.request.contextPath}/admin/team">
                  <input type="hidden" name="action" value="export" />
                  <input type="hidden" name="class_id" value="${classObj.classId}" />
                  <button type="submit" class="btn btn-success btn-block">Export Class Roster to Excel</button>
                </form>
                <hr/>
                <!-- Import Form -->
                <form id="importExcelForm" class="ajax-team-form" method="post" action="${pageContext.request.contextPath}/admin/team" enctype="multipart/form-data" onsubmit="return confirm('Are you sure you want to import this file?');">
                  <input type="hidden" name="action" value="import" />
                  <input type="hidden" name="class_id" value="${classObj.classId}" />
                  <div class="form-group">
                    <label for="importExcelFile">Import Excel (.xlsx):</label>
                    <input type="file" name="file" id="importExcelFile" required class="form-control-file" accept=".xlsx" />
                  </div>
                  <div id="importExportMessage" style="display:none;"></div>
                  <c:if test="${not empty teamImportErrors}">
                      <div class="alert alert-danger">
                          <p><b>Import Errors:</b></p>
                          <ul>
                              <c:forEach var="err" items="${teamImportErrors}">
                                  <li>${err}</li>
                              </c:forEach>
                          </ul>
                      </div>
                      <c:remove var="teamImportErrors" scope="request"/>
                  </c:if>
                  <button type="submit" class="btn btn-primary btn-block">Upload and Import</button>
                </form>
              </div>
            </div>
          </div>
        </div>
    </c:if>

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
                <div class="modal-body">
                    <p>Student: <span id="modalStudentName"></span></p>
                    <form id="transferForm" class="ajax-team-form" method="post" action="${pageContext.request.contextPath}/admin/team">
                        <input type="hidden" name="action" value="transfer" />
                        <input type="hidden" name="class_id" value="${classObj.classId}" />
                        <input type="hidden" name="student_id" id="modalStudentId" />
                        <div class="form-group">
                            <label for="new_team_id">Select Team:</label>
                            <select name="new_team_id" id="new_team_id" class="form-control">
                                <option value="0">Move to Waiting List</option>
                                <c:forEach var="t" items="${teams}">
                                    <option value="${t.teamId}">${t.teamName}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label for="isLeader">Leader Status:</label>
                            <select name="isLeader" id="isLeader" class="form-control">
                                <option value="no">No</option>
                                <option value="yes">Yes</option>
                            </select>
                        </div>
                        <div id="transferMessage" style="display:none;"></div>
                        <c:if test="${not empty teamMessage}">
                            <div class="alert alert-success">${teamMessage}</div>
                            <c:remove var="teamMessage" scope="request"/>
                        </c:if>
                        <c:if test="${not empty teamError}">
                            <div class="alert alert-danger">${teamError}</div>
                            <c:remove var="teamError" scope="request"/>
                        </c:if>
                        <button type="submit" class="btn btn-primary">Submit</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- Edit Team Name Modal -->
    <div class="modal fade" id="editTeamModal" tabindex="-1" role="dialog" aria-labelledby="editTeamModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="editTeamModalLabel">Edit Team Name</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">×</span>
                    </button>
                </div>
                <div class="modal-body">
                    <form id="editTeamForm" class="ajax-team-form" method="post" action="${pageContext.request.contextPath}/admin/team">
                        <input type="hidden" name="action" value="editName" />
                        <input type="hidden" name="class_id" value="${classObj.classId}" />
                        <input type="hidden" name="team_id" id="edit_team_id" />
                        <div class="form-group">
                            <label for="team_name">Team Name:</label>
                            <input type="text" name="team_name" id="edit_team_name" class="form-control" required maxlength="100" />
                        </div>
                        <div id="editTeamNameMessage" style="display:none;"></div>
                        <c:if test="${not empty teamMessage}">
                            <div class="alert alert-success">${teamMessage}</div>
                            <c:remove var="teamMessage" scope="request"/>
                        </c:if>
                        <c:if test="${not empty teamError}">
                            <div class="alert alert-danger">${teamError}</div>
                            <c:remove var="teamError" scope="request"/>
                        </c:if>
                        <button type="submit" class="btn btn-primary btn-block">Update Team Name</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    // Handle Transfer/Assign Modal
    $(document).on('click', '[data-target="#transferModal"]', function() {
        var studentId = $(this).data('student-id');
        var studentName = $(this).data('student-name');
        var currentTeamId = $(this).data('current-team-id');
        var isLeader = $(this).data('is-leader');

        $('#modalStudentId').val(studentId);
        $('#modalStudentName').text(studentName);
        $('#new_team_id').val('0'); // Default to waiting list
        $('#isLeader').val(isLeader || 'no');
        $('#transferMessage').hide(); // Clear previous messages

        // Remove current team from options temporarily
        $('#new_team_id option').show();
        if (currentTeamId != 0) {
            $('#new_team_id option[value="' + currentTeamId + '"]').hide();
        }
    });

    // Handle Edit Team Name Modal
    $(document).on('click', '[data-target="#editTeamModal"]', function() {
        var teamId = $(this).data('team-id');
        var teamName = $(this).data('team-name');
        $('#edit_team_id').val(teamId);
        $('#edit_team_name').val(teamName);
        $('#editTeamNameMessage').hide(); // Clear previous messages
    });

    // Handle Remove Student
    function removeStudent(studentId, studentName, classId) {
        if (confirm('Are you sure you want to remove ' + studentName + ' from the team?')) {
            $.ajax({
                url: '${pageContext.request.contextPath}/admin/team?_=' + new Date().getTime(), // Cache-busting
                type: 'GET',
                data: {
                    action: 'remove',
                    student_id: studentId,
                    class_id: classId
                },
                success: function(data) {
                    console.log('Remove success, updating content...');
                    location.reload();
                },
                error: function(xhr) {
                    console.error('Remove error:', xhr.status, xhr.statusText);
                    var errorMessage = xhr.responseJSON ? xhr.responseJSON.message : xhr.statusText;
                    $('#team-detail-content .alert-danger').text('Error removing student: ' + errorMessage).show();
                    $('html, body').animate({ scrollTop: $('#team-detail-content .alert-danger').offset().top - 100 }, 500);
                }
            });
        }
    }

    // Handle AJAX form submissions
    $(document).on('submit', '.ajax-team-form', function(e) {
        e.preventDefault();
        var $form = $(this);
        var formData = new FormData(this);

        $.ajax({
            url: $form.attr('action') + '?_=' + new Date().getTime(), // Cache-busting
            type: $form.attr('method'),
            data: formData,
            processData: false,
            contentType: false,
            success: function(data) {
                console.log('Form submission success, updating content...');
                var $response = $(data);
                var $newContent = $response.find('#team-detail-content');
                var errorText = $response.find('.alert-danger').text().trim();
                var successText = $response.find('.alert-success').text().trim();

                if ($form.attr('id') === 'editTeamForm') {
                    $('#editTeamNameMessage').removeClass('alert-success alert-danger').text('').hide();
                    if (errorText) {
                        $('#editTeamNameMessage').removeClass('alert-success').addClass('alert-danger').text(errorText).show();
                    } else if (successText) {
                        $('#editTeamNameMessage').removeClass('alert-danger').addClass('alert-success').text(successText).show();
                        setTimeout(function() {
                            $('#editTeamModal').modal('hide');
                            location.reload();
                        }, 1000);
                    }
                } else if ($form.attr('id') === 'transferForm') {
                    $('#transferMessage').removeClass('alert-success alert-danger').text('').hide();
                    if (errorText) {
                        $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text(errorText).show();
                    } else if (successText) {
                        $('#transferMessage').removeClass('alert-danger').addClass('alert-success').text(successText).show();
                        setTimeout(function() {
                            $('#transferModal').modal('hide');
                            location.reload();
                        }, 1000);
                    }
                } else if ($form.attr('id') === 'importExcelForm') {
                    $('#importExportMessage').removeClass('alert-success alert-danger').text('').hide();
                    if (errorText) {
                        $('#importExportMessage').removeClass('alert-success').addClass('alert-danger').text(errorText).show();
                    } else {
                        $('#importExportMessage').removeClass('alert-danger').addClass('alert-success').text(successText || 'Import successful!').show();
                        setTimeout(function() {
                            $('#importExportModal').modal('hide');
                            location.reload();
                        }, 1000);
                    }
                }
            },
            error: function(xhr) {
                console.error('Form submission error:', xhr.status, xhr.statusText);
                var errorMessage = xhr.responseJSON ? xhr.responseJSON.message : xhr.statusText;
                if ($form.attr('id') === 'editTeamForm') {
                    $('#editTeamNameMessage').removeClass('alert-success').addClass('alert-danger').text('Error: ' + errorMessage).show();
                } else if ($form.attr('id') === 'transferForm') {
                    $('#transferMessage').removeClass('alert-success').addClass('alert-danger').text('Error: ' + errorMessage).show();
                } else if ($form.attr('id') === 'importExcelForm') {
                    $('#importExportMessage').removeClass('alert-success').addClass('alert-danger').text('Error: ' + errorMessage).show();
                } else {
                    $('#team-detail-content .alert-danger').text('Error submitting form: ' + errorMessage).show();
                    $('html, body').animate({ scrollTop: $('#team-detail-content .alert-danger').offset().top - 100 }, 500);
                }
            }
        });
    });
</script>