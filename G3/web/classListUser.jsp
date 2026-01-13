<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Class List</title>
        <link rel="icon" href="${pageContext.request.contextPath}/assets/images/favicon.ico" type="image/x-icon" />
        <link rel="shortcut icon" type="image/x-icon" href="${pageContext.request.contextPath}/assets/images/favicon.png" />
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/assets.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/typography.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/shortcodes/shortcodes.css">
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/style.css">
        <link class="skin" rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/color/color-1.css">
        <style>
            .requirements-container {
                background: #fff;
                border-radius: 6px;
                box-shadow: 0 2px 10px rgba(0,0,0,0.08);
                overflow: hidden;
                margin: 40px auto 30px auto;
                max-width: 1100px;
                padding: 32px 32px 24px 32px;
            }
            .requirements-table {
                width: 100%;
                border-collapse: collapse;
                background: #fff;
            }
            .requirements-table th, .requirements-table td {
                padding: 12px 10px;
                border: 1px solid #e9ecef;
                text-align: left;
            }
            .requirements-table thead th {
                background: #f8f9fa;
                font-weight: 600;
                color: #333;
                text-transform: uppercase;
                font-size: 14px;
            }
            .requirements-table tbody tr:hover {
                background: #f6f8fa;
            }
            .btn-detail {
                background: #f8f9fa;
                color: #007bff;
                border: 1px solid #007bff;
                padding: 5px 14px;
                border-radius: 4px;
                font-size: 13px;
                text-decoration: none;
                transition: background 0.2s, color 0.2s;
                display: inline-block;
            }
            .btn-detail:hover {
                background: #007bff;
                color: #fff;
                text-decoration: none;
            }
            .no-class-message {
                background: #f8f9fa;
                border: 1px solid #e9ecef;
                border-radius: 6px;
                padding: 32px 0;
                text-align: center;
                color: #888;
                font-size: 18px;
                margin: 0px 0 0 0;
            }
            /* Fix header nền đen và chữ trắng */
            .header.rs-nav {
                background: #222 !important;
                color: #fff !important;
            }
            .header.rs-nav * {
                color: #fff !important;
            }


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
            <jsp:include page="header1.jsp" />
            <div class="requirements-container">
                <h2 style="margin-bottom: 24px;">Class List</h2>
                <c:if test="${empty classList}">
                    <div class="no-class-message">Bạn không có lớp nào.</div>
                </c:if>
                <c:if test="${not empty classList}">
                    <div class="search-box">
                        <input type="text" id="searchInput" placeholder="🔍 Search class..." class="search-input">
                    </div>
                    <div class="table-responsive">
                        <table class="requirements-table">
                            <thead>
                                <tr>
                                    <th>Class ID</th>
                                    <th>Class Name</th>
                                    <th>Subject Name</th>
                                        <c:if test="${sessionScope.user.roleId == 3}">
                                        <th>Teacher Name</th>
                                        </c:if>
                                    <th>Student Quantity</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                    <th></th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="clazz" items="${classList}">
                                    <tr>
                                        <td>${clazz.classId}</td>
                                        <td>${clazz.className}</td>
                                        <td>${clazz.subjectName}</td>
                                        <c:if test="${sessionScope.user.roleId == 3}">
                                            <td>${clazz.teacherName}</td>
                                        </c:if>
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
                                            <a href="${pageContext.request.contextPath}/classTabPage?class_id=${clazz.classId}" class="btn-detail">Xem chi tiết</a>
                                        </td>
                                        <td class="actions-column" data-label="Actions">
                                            <a href="RequirementList" class="btn-action btn-detail" >
                                                <i class="fa fa-paper-plane"></i> Requirement
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>
            </div>
            <jsp:include page="footer.jsp" />
        </div>
        <script src="${pageContext.request.contextPath}/assets/js/jquery.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap/js/popper.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap/js/bootstrap.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap-select/bootstrap-select.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/bootstrap-touchspin/jquery.bootstrap-touchspin.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/magnific-popup/magnific-popup.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/counter/waypoints-min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/counter/counterup.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/imagesloaded/imagesloaded.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/masonry/masonry.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/masonry/filter.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/owl-carousel/owl.carousel.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/functions.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/contact.js"></script>
        <script src="${pageContext.request.contextPath}/assets/vendors/switcher/switcher.js"></script>


        <script>
            document.getElementById('searchInput').addEventListener('keyup', function () {
                let filter = this.value.toUpperCase();
                let table = document.querySelector('.requirements-table tbody');
                let rows = table.getElementsByTagName('tr');

                for (let i = 0; i < rows.length; i++) {
                    let columns = rows[i].getElementsByTagName('td');
                    let matched = false;

                    for (let j = 0; j < columns.length - 2; j++) { // Trừ 2 cột cuối là action
                        let cell = columns[j];
                        if (cell && cell.textContent.toUpperCase().indexOf(filter) > -1) {
                            matched = true;
                            break;
                        }
                    }

                    rows[i].style.display = matched ? '' : 'none';
                }
            });
        </script>

    </body>
</html> 