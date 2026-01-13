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
        <div class="col-lg-12 m-b20">
            <button class="btn btn-primary" data-toggle="modal" data-target="#importExportModal">Import/Export Excel</button>
        </div>
        <div class="modal fade" id="importExportModal" tabindex="-1" role="dialog" aria-labelledby="importExportModalLabel" aria-hidden="true">
            <!-- ... (giữ nguyên nội dung importExportModal) ... -->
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
                    <form id="transferForm" class="ajax-team-form" method="post" action="${pageContext.request.contextPath}/team">
                        <input type="hidden" name="action" value="transfer" />
                        <input type="hidden" name="class_id" value="${classObj.classId}" />
                        <input type="hidden" name="student_id" id="modalStudentId" />
                        <div class="form-group">
                            <label for="new_team_id">Select Team:</label>
                            <select name="new_team_id" id="new_team_id" class="form-control" required>
                                <option value="">Loading teams...</option>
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
        <!-- ... (giữ nguyên nội dung editTeamModal) ... -->
    </div>
</div>

<script>
   // Handle Transfer/Assign Modal
$(document).on('click', '[data-target="#transferModal"]', function() {
    var studentId = $(this).data('student-id');
    var studentName = $(this).data('student-name');
    var currentTeamId = $(this).data('current-team-id');
    var isLeader = $(this).data('is-leader');
    
    // Sửa lỗi: Lấy class_id từ nhiều nguồn khác nhau để đảm bảo có giá trị
    var classId = $('#team-detail-content').data('class-id') || 
                  $('input[name="class_id"]').val() || 
                  new URLSearchParams(window.location.search).get('class_id');
    
    // Kiểm tra xem classId có tồn tại không
    if (!classId) {
        console.error('Class ID not found');
        $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
            .text('Error: Class ID not found. Please refresh the page.').show();
        return;
    }
    
    console.log('Class ID found:', classId); // Debug log
    
    $('#modalStudentId').val(studentId);
    $('#modalStudentName').text(studentName);
    $('#new_team_id').html('<option value="">Loading teams...</option>');
    $('#isLeader').val(isLeader || 'no');
    $('#transferMessage').hide();

    $.ajax({
        url: $('#contextPathHolder').val() + '/team',
        type: 'GET',
        data: { 
            class_id: classId, 
            action: 'getTeams'
        },
        dataType: 'json',
        timeout: 10000, // Thêm timeout
        success: function(teams) {
            console.log('Teams loaded successfully:', teams); // Debug log
            var $select = $('#new_team_id');
            $select.empty().append('<option value="0">Move to Waiting List</option>');
            
            if (Array.isArray(teams)) {
                teams.forEach(function(team) {
                    if (team.teamId && team.teamId != currentTeamId) {
                        $select.append('<option value="' + team.teamId + '">' + 
                            (team.teamName || 'Unnamed Team') + '</option>');
                    }
                });
                
                if (teams.length === 0 && currentTeamId != 0) {
                    $select.append('<option value="">No teams available</option>');
                    $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                        .text('No teams available to transfer/assign.').show();
                } else if (teams.length === 0) {
                    $select.append('<option value="">No teams available</option>');
                }
            } else if (teams && teams.error) {
                $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                    .text(teams.error).show();
                $select.html('<option value="">Failed to load teams</option>');
                console.error('API Error:', teams.error);
            } else {
                $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                    .text('Unexpected response format').show();
                $select.html('<option value="">Failed to load teams</option>');
                console.error('Unexpected response:', teams);
            }
        },
        error: function(xhr, status, error) {
            console.error('AJAX Error Details:', {
                status: xhr.status,
                statusText: xhr.statusText,
                responseText: xhr.responseText,
                error: error
            });
            
            var errorMessage = 'Error loading teams: ';
            if (xhr.status === 400) {
                errorMessage += 'Invalid request parameters';
            } else if (xhr.status === 401) {
                errorMessage += 'Please log in again';
            } else if (xhr.status === 403) {
                errorMessage += 'Access denied';
            } else if (xhr.status === 500) {
                errorMessage += 'Server error';
            } else if (status === 'timeout') {
                errorMessage += 'Request timeout';
            } else {
                try {
                    var errorResponse = JSON.parse(xhr.responseText);
                    errorMessage += errorResponse.error || status || error;
                } catch (e) {
                    errorMessage += status || error || 'Unknown error';
                }
            }
            
            $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                .text(errorMessage).show();
            $('#new_team_id').html('<option value="">Failed to load teams</option>');
        }
    });
});

// Handle Edit Team Name Modal
$(document).on('click', '[data-target="#editTeamModal"]', function() {
    var teamId = $(this).data('team-id');
    var teamName = $(this).data('team-name');
    $('#edit_team_id').val(teamId);
    $('#edit_team_name').val(teamName);
    $('#editTeamNameMessage').hide();
});

// Handle Remove Student
function removeStudent(studentId, studentName, classId) {
    // Sửa lỗi: Đảm bảo classId có giá trị
    if (!classId) {
        classId = $('#team-detail-content').data('class-id') || 
                  $('input[name="class_id"]').val() || 
                  new URLSearchParams(window.location.search).get('class_id');
    }
    
    if (!classId) {
        alert('Error: Class ID not found. Please refresh the page.');
        return;
    }
    
    if (confirm('Are you sure you want to remove ' + studentName + ' from the team?')) {
        $.ajax({
            url: $('#contextPathHolder').val() + '/team',
            type: 'GET',
            data: {
                action: 'remove',
                student_id: studentId,
                class_id: classId
            },
            timeout: 10000,
            success: function(data) {
                console.log('Remove success, updating content...');
                location.reload();
            },
            error: function(xhr) {
                console.error('Remove error:', xhr.status, xhr.statusText);
                var errorMessage = 'Error removing student: ';
                try {
                    var errorResponse = JSON.parse(xhr.responseText);
                    errorMessage += errorResponse.error || xhr.statusText;
                } catch (e) {
                    errorMessage += xhr.statusText || 'Unknown error';
                }
                
                alert(errorMessage);
            }
        });
    }
}

// Handle AJAX form submissions
$(document).on('submit', '.ajax-team-form', function(e) {
    e.preventDefault();
    var $form = $(this);
    var formData = new FormData(this);
    
    // Sửa lỗi: Đảm bảo class_id được thêm vào form data nếu chưa có
    if (!formData.get('class_id')) {
        var classId = $('#team-detail-content').data('class-id') || 
                      $('input[name="class_id"]').val() || 
                      new URLSearchParams(window.location.search).get('class_id');
        if (classId) {
            formData.append('class_id', classId);
        }
    }

    $.ajax({
        url: $form.attr('action'),
        type: $form.attr('method'),
        data: formData,
        processData: false,
        contentType: false,
        timeout: 15000,
        success: function(data) {
            console.log('Form submission success, updating content...');
            var $response = $(data);
            var $newContent = $response.find('#team-detail-content');
            var errorText = $response.find('.alert-danger').text().trim();
            var successText = $response.find('.alert-success').text().trim();

            if ($form.attr('id') === 'editTeamForm') {
                $('#editTeamNameMessage').removeClass('alert-success alert-danger').text('').hide();
                if (errorText) {
                    $('#editTeamNameMessage').removeClass('alert-success').addClass('alert-danger')
                        .text(errorText).show();
                } else if (successText) {
                    $('#editTeamNameMessage').removeClass('alert-danger').addClass('alert-success')
                        .text(successText).show();
                    setTimeout(function() {
                        $('#editTeamModal').modal('hide');
                        location.reload();
                    }, 1000);
                }
            } else if ($form.attr('id') === 'transferForm') {
                $('#transferMessage').removeClass('alert-success alert-danger').text('').hide();
                if (errorText) {
                    $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                        .text(errorText).show();
                } else if (successText) {
                    $('#transferMessage').removeClass('alert-danger').addClass('alert-success')
                        .text(successText).show();
                    setTimeout(function() {
                        $('#transferModal').modal('hide');
                        location.reload();
                    }, 1000);
                }
            } else if ($form.attr('id') === 'importExcelForm') {
                $('#importExportMessage').removeClass('alert-success alert-danger').text('').hide();
                if (errorText) {
                    $('#importExportMessage').removeClass('alert-success').addClass('alert-danger')
                        .text(errorText).show();
                } else {
                    $('#importExportMessage').removeClass('alert-danger').addClass('alert-success')
                        .text(successText || 'Import successful!').show();
                    setTimeout(function() {
                        $('#importExportModal').modal('hide');
                        location.reload();
                    }, 1000);
                }
            }
        },
        error: function(xhr) {
            console.error('Form submission error:', xhr.status, xhr.statusText);
            var errorMessage = 'Error submitting form: ';
            try {
                var errorResponse = JSON.parse(xhr.responseText);
                errorMessage += errorResponse.error || xhr.statusText;
            } catch (e) {
                errorMessage += xhr.statusText || 'Unknown error';
            }
            
            if ($form.attr('id') === 'editTeamForm') {
                $('#editTeamNameMessage').removeClass('alert-success').addClass('alert-danger')
                    .text(errorMessage).show();
            } else if ($form.attr('id') === 'transferForm') {
                $('#transferMessage').removeClass('alert-success').addClass('alert-danger')
                    .text(errorMessage).show();
            } else if ($form.attr('id') === 'importExcelForm') {
                $('#importExportMessage').removeClass('alert-success').addClass('alert-danger')
                    .text(errorMessage).show();
            }
        }
    });
});
</script>