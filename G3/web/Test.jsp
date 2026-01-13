<%-- 
    Document   : Test
    Created on : May 28, 2025, 10:23:53 AM
    Author     : LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Info</title>
</head>
<body>
<div class="col-md-6 col-lg-6">
<ul class="course-features">
<li><i class="ti-book"></i> <span class="label">Name</span> <span class="value">${u.fullName}</span></li>														
<li><i class="ti-help-alt"></i> <span class="label">Email</span> <span class="value">${u.email}</span></li>
<li><i class="ti-time"></i> <span class="label">Mobile</span> <span class="value">${u.mobie}</span></li>
<li><i class="ti-stats-up"></i> <span class="label">Role</span> <span class="value">
<c:if test="${u.roleId==1}">Teacher</c:if>
<c:if test="${u.roleId==2}">Student</c:if>
</span>
 </li>                         
<!--														<li><i class="ti-smallcap"></i> <span class="label">Team</span> <span class="value">English</span></li>-->	
</ul>
</div>
</body>
</html>
