<%-- 
    Document   : requirementsTableWithData
    Created on : Jun 25, 2025
    Author     : LAPTOP
--%>

<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="en">
    <head>
        <!-- META ============================================= -->
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="keywords" content="" />
        <meta name="author" content="" />
        <meta name="robots" content="" />

        <!-- DESCRIPTION -->
        <meta name="description" content="EduChamp : Education HTML Template" />

        <!-- OG -->
        <meta property="og:title" content="EduChamp : Education HTML Template" />
        <meta property="og:description" content="EduChamp : Education HTML Template" />
        <meta property="og:image" content="" />
        <meta name="format-detection" content="telephone=no">

        <!-- FAVICONS ICON ============================================= -->
        <link rel="icon" href="assets/images/favicon.ico" type="image/x-icon" />
        <link rel="shortcut icon" type="image/x-icon" href="assets/images/favicon.png" />

        <!-- PAGE TITLE HERE ============================================= -->
        <title>Requirements Management - EduChamp</title>

        <!-- MOBILE SPECIFIC ============================================= -->
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <!-- All PLUGINS CSS ============================================= -->
        <link rel="stylesheet" type="text/css" href="assets/css/assets.css">
        <link rel="stylesheet" type="text/css" href="assets/css/typography.css">
        <link rel="stylesheet" type="text/css" href="assets/css/shortcodes/shortcodes.css">
        <link rel="stylesheet" type="text/css" href="assets/css/style.css">
        <link class="skin" rel="stylesheet" type="text/css" href="assets/css/color/color-1.css">

        <!-- Requirements Table Styles -->
        <style>
            .actions-column {
                width: 140px;
                text-align: center;
                white-space: nowrap;
            }

            .btn-action {
                display: inline-block;
                padding: 5px 12px;
                margin: 0 2px;
                font-size: 12px;
                border-radius: 4px;
                border: none;
                text-decoration: none;
                cursor: pointer;
                transition: background 0.2s;
                font-family: 'Rubik', sans-serif;
            }
            .btn-detail {
                background: #f8f9fa;
                color: #007bff;
                border: 1px solid #007bff;
            }
            .btn-detail:hover {
                background: #007bff;
                color: white;
            }
            .btn-delete {
                background: #fff5f5;
                color: #dc3545;
                border: 1px solid #dc3545;
            }
            .btn-delete:hover {
                background: #dc3545;
                color: white;
            }

            /* Main Container */
            .requirements-container {
                background: #fff;
                border-radius: 6px;
                box-shadow: 0 2px 10px rgba(0,0,0,0.08);
                overflow: hidden;
                margin-bottom: 30px;
            }

            /* Search and Filter Section */
            .search-filter-section {
                background: #f8f9fa;
                padding: 20px 30px;
                border-bottom: 1px solid #e9ecef;
            }

            .search-container {
                display: grid;
                grid-template-columns: 2fr 1fr 1fr 1fr auto;
                gap: 15px;
                align-items: end;
            }

            .search-group {
                min-width: 220px;
            }

            .filter-group {
                min-width: 120px;
            }

            .search-label {
                display: block;
                font-size: 13px;
                font-weight: 500;
                color: #495057;
                margin-bottom: 5px;
                font-family: 'Rubik', sans-serif;
                text-transform: uppercase;
                letter-spacing: 0.3px;
            }

            /* Form Controls with Fixed Height */
            .search-input,
            .filter-select,
            .btn-add {
                height: 42px !important;
                padding: 8px 12px;
                border: 1px solid #ddd;
                border-radius: 4px;
                font-size: 13px;
                font-family: 'Rubik', sans-serif;
                transition: all 0.3s ease;
                box-sizing: border-box;
                line-height: 1.5;
            }

            .search-input {
                width: 100%;
                background: white;
            }

            .search-input:focus {
                border-color: #EFBB20;
                box-shadow: 0 0 0 2px rgba(239, 187, 32, 0.2);
                outline: none;
            }

            .filter-select {
                width: 100%;
                background: white;
                appearance: none;
                -webkit-appearance: none;
                -moz-appearance: none;
                background-image: url("data:image/svg+xml;charset=US-ASCII,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 4 5'><path fill='%23666' d='M2 0L0 2h4zm0 5L0 3h4z'/></svg>");
                background-repeat: no-repeat;
                background-position: right 8px center;
                background-size: 12px;
                padding-right: 30px;
            }

            .filter-select:focus {
                border-color: #EFBB20;
                box-shadow: 0 0 0 2px rgba(239, 187, 32, 0.2);
                outline: none;
            }

            .btn-add {
                background: #28a745;
                color: white;
                border: 1px solid #28a745;
                cursor: pointer;
                font-weight: 500;
                display: flex;
                align-items: center;
                justify-content: center;
                gap: 5px;
                text-transform: uppercase;
                letter-spacing: 0.3px;
                text-decoration: none;
                min-width: 80px;
            }

            .btn-add:hover {
                background: #218838;
                border-color: #218838;
                transform: translateY(-1px);
                color: white;
                text-decoration: none;
            }

            /* Table Styles */
            .requirements-table {
                width: 100%;
                border-collapse: collapse;
                margin: 0;
                font-family: 'Rubik', sans-serif;
                font-size: 13px;
            }

            .requirements-table thead th {
                background: #f8f9fa;
                color: #495057;
                font-weight: 600;
                font-size: 12px;
                padding: 12px 10px;
                border-bottom: 2px solid #e9ecef;
                text-align: left;
                position: sticky;
                top: 0;
                z-index: 10;
                text-transform: uppercase;
                letter-spacing: 0.5px;
            }

            .requirements-table tbody tr {
                border-bottom: 1px solid #e9ecef;
                transition: all 0.3s ease;
            }

            .requirements-table tbody tr:hover {
                background-color: #f8f9fa;
                transform: translateY(-1px);
                box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            }

            .requirements-table td {
                padding: 10px;
                vertical-align: middle;
                font-size: 13px;
                line-height: 1.4;
            }

            /* Column Specific Styles */
            .id-column {
                width: 5%;
                text-align: center;
                font-weight: 600;
                color: #495057;
            }

            .name-column {
                width: 25%;
                font-weight: 500;
                color: #212529;
            }

            .name-link {
                color: #495057;
                text-decoration: none;
                font-weight: 500;
            }

            .name-link:hover {
                color: #EFBB20;
                text-decoration: underline;
            }

            .description-column {
                width: 30%;
                color: #6c757d;
                font-size: 12px;
                line-height: 1.4;
            }

            .description-text {
                max-width: 300px;
                overflow: hidden;
                text-overflow: ellipsis;
                white-space: nowrap;
            }

            .owner-column {
                width: 12%;
                font-weight: 500;
                color: #495057;
            }

            .date-column {
                width: 10%;
                font-size: 12px;
                color: #6c757d;
            }

            .subject-column {
                width: 10%;
                font-size: 12px;
            }

            .subject-badge {
                background: #e9ecef;
                color: #495057;
                padding: 2px 8px;
                border-radius: 10px;
                font-size: 11px;
                font-weight: 500;
            }

            .status-column {
                width: 8%;
                text-align: center;
            }

            /* Status Badges */
            .status-badge {
                padding: 4px 8px;
                border-radius: 12px;
                font-size: 11px;
                font-weight: 600;
                text-transform: uppercase;
                display: inline-block;
                min-width: 50px;
                text-align: center;
                letter-spacing: 0.3px;
            }

            .status-doing {
                background: #fff3cd;
                color: #856404;
                border: 1px solid #ffeaa7;
            }

            .status-done {
                background: #d4edda;
                color: #155724;
                border: 1px solid #c3e6cb;
            }

            /* Stats Section */
            .stats-section {
                padding: 15px 30px;
                background: #f8f9fa;
                border-bottom: 1px solid #e9ecef;
                display: flex;
                justify-content: space-between;
                align-items: center;
            }

            .stats-left {
                display: flex;
                gap: 20px;
            }

            .stat-item {
                display: flex;
                align-items: center;
                gap: 8px;
                font-size: 14px;
                color: #6c757d;
                font-weight: 500;
            }

            .stat-number {
                font-weight: 600;
                color: #495057;
                font-size: 16px;
            }

            .stat-icon {
                font-size: 16px;
            }

            /* Responsive Design */
            @media (max-width: 1200px) {
                .search-container {
                    grid-template-columns: 1fr;
                    gap: 10px;
                }

                .search-group,
                .filter-group {
                    min-width: auto;
                }

                .btn-add {
                    width: 100%;
                    justify-content: center;
                }
            }

            @media (max-width: 768px) {
                .search-filter-section {
                    padding: 15px 20px;
                }

                .requirements-table {
                    font-size: 11px;
                }

                .requirements-table td {
                    padding: 8px 6px;
                }

                .stats-section {
                    flex-direction: column;
                    gap: 10px;
                    padding: 15px 20px;
                }

                .stats-left {
                    flex-direction: column;
                    gap: 10px;
                    width: 100%;
                    text-align: center;
                }
            }

            @media (max-width: 576px) {
                .requirements-table thead {
                    display: none;
                }

                .requirements-table tbody tr {
                    display: block;
                    border: 1px solid #e9ecef;
                    border-radius: 6px;
                    margin-bottom: 15px;
                    padding: 15px;
                    background: white;
                }

                .requirements-table td {
                    display: block;
                    padding: 5px 0;
                    border: none;
                    text-align: left !important;
                }

                .requirements-table td:before {
                    content: attr(data-label) ": ";
                    font-weight: 600;
                    color: #495057;
                    display: inline-block;
                    min-width: 100px;
                    text-transform: uppercase;
                    font-size: 11px;
                }
            }
            .filter-row {
                display: flex;
                gap: 16px;   /* Khoảng cách giữa các filter, bạn muốn rộng hẹp thì chỉnh số */
                align-items: flex-end; /* Để các select và label căn đều */
            }
            .filter-group {
                display: flex;
                flex-direction: column;
            }
        </style>
    </head>

    <body id="bg">
        <div class="page-wraper">
            <div id="loading-icon-bx"></div>

            <!-- Header Top ==== -->
            <header class="header rs-nav">
                <div class="top-bar">
                    <div class="container">
                        <div class="row d-flex justify-content-between">
                            <div class="topbar-left">
                                <ul>
                                    <li><a href="faq-1.html"><i class="fa fa-question-circle"></i>Ask a Question</a></li>
                                    <li><a href="javascript:;"><i class="fa fa-envelope-o"></i>Support@website.com</a></li>
                                </ul>
                            </div>
                            <div class="topbar-right">
                                <ul>
                                    <li>
                                        <select class="header-lang-bx">
                                            <option data-icon="flag flag-uk">English UK</option>
                                            <option data-icon="flag flag-us">English US</option>
                                        </select>
                                    </li>
                                    <li><a href="login.html">Login</a></li>
                                    <li><a href="register.html">Register</a></li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="sticky-header navbar-expand-lg">
                    <div class="menu-bar clearfix">
                        <div class="container clearfix">
                            <!-- Header Logo ==== -->
                            <div class="menu-logo">
                                <a href="index.html"><img src="assets/images/logo.png" alt=""></a>
                            </div>

                            <!-- Mobile Nav Button ==== -->
                            <button class="navbar-toggler collapsed menuicon justify-content-end" type="button" 
                                    data-toggle="collapse" data-target="#menuDropdown" aria-controls="menuDropdown" 
                                    aria-expanded="false" aria-label="Toggle navigation">
                                <span></span>
                                <span></span>
                                <span></span>
                            </button>

                            <!-- Navigation Menu ==== -->
                            <div class="menu-links navbar-collapse collapse justify-content-start" id="menuDropdown">
                                <div class="menu-logo">
                                    <a href="index.html"><img src="assets/images/logo.png" alt=""></a>
                                </div>
                                <ul class="nav navbar-nav">	
                                    <li><a href="index.html">Home</a></li>
                                    <li class="active"><a href="requirementsTable.jsp">Requirements</a></li>
                                    <li><a href="addRequirement.jsp">Add Requirement</a></li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
            </header>
            <!-- header END ==== -->

            <!-- Content -->
            <div class="page-content bg-white">
                <!-- inner page banner -->
                <div class="page-banner ovbl-dark" style="background-image:url(assets/images/banner/banner2.jpg);">
                    <div class="container">
                        <div class="page-banner-entry">
                            <h1 class="text-white">Requirements Management</h1>
                        </div>
                    </div>
                </div>

                <!-- Breadcrumb row -->
                <div class="breadcrumb-row">
                    <div class="container">
                        <ul class="list-inline">
                            <li><a href="index.html">Home</a></li>
                            <li>Requirements</li>
                        </ul>
                    </div>
                </div>

                <div class="content-block">
                    <div class="section-area section-sp1">
                        <div class="container-fluid" style="max-width: 1300px;">
                            <div class="row">
                                <div class="col-lg-12">
                                    <div class="requirements-container">
                                        <!-- Search and Filter Section -->
                                        <div class="search-filter-section">
                                            <div class="search-container">
                                                <!-- Search Input -->
                                                <form role="search" method="post" action="RequirementList" id="mainFilterForm">
                                                    <input type="hidden" name="classid" value="${classid}"/>
                                                    <input type="hidden" name="action" id="actionField" value="search"/>
                                                    <div class="search-group">
                                                        <label class="search-label" for="searchKeyword">Search Requirements</label>
                                                        <div class="input-group">
                                                            <input name="keyword" class="form-control" 
                                                                   placeholder="Enter requirement name or member name..." 
                                                                   type="text" value="${keyword != null ? keyword : ''}">
                                                            <span class="input-group-btn">
                                                                <!--                                                            <button type="submit" class="fa fa-search text-primary"
                                                                                                                                    onclick="document.getElementById('actionField').value = 'search'"></button>-->
                                                            </span>
                                                        </div>
                                                    </div>
                                                </form>
                                                <!-- Filter 1: Status -->
                                                <form method="post" action="RequirementList" id="mainSortForm">
                                                    <input type="hidden" name="classid" value="${classid}"/>
                                                    <input type="hidden" name="action" id="sortActionField" value="sort"/>
                                                    <div class="filter-row">
                                                        <div class="filter-group">
                                                            <label class="search-label" for="statusFilter">Status</label>
                                                            <select class="sort-dropdown" name="sortByStatus"
                                                                    onchange="document.getElementById('sortActionField').value = 'sortbystatus'; this.form.submit();">
                                                                <option value="">All</option>
                                                                <option value="done" <c:if test="${selectedSortByStatus == 'done'}">selected</c:if>>Done</option>
                                                            <option value="doing" <c:if test="${selectedSortByStatus == 'doing'}">selected</c:if>>Doing</option>
                                                            </select>
                                                        </div>
                                                        <div class="filter-group">
                                                            <label class="search-label" for="subjectFilter">Deadline</label>
                                                            <select class="sort-dropdown" name="sortByDeadline"
                                                                    onchange="document.getElementById('sortActionField').value = 'sortbytime'; this.form.submit();">
                                                                <option value="">None</option>
                                                                <option value="newest" <c:if test="${selectedSortByDeadline == 'newest'}">selected</c:if>>Mới nhất</option>
                                                                <option value="oldest" <c:if test="${selectedSortByDeadline == 'oldest'}">selected</c:if>>Cũ nhất</option>
                                                                </select>
                                                            </div>
<!--                                                            <div class="filter-group">
                                                                <label class="search-label" for="ownerFilter">Owner</label>
                                                                <select class="sort-dropdown" name="memberId"
                                                                        onchange="document.getElementById('sortActionField').value = 'filter'; this.form.submit();">
                                                                    <option value="">-- All Member --</option>
                                                                <c:forEach var="m" items="${listT}">
                                                                    <option value="${m.studentId}" <c:if test="${selectedMemberId == m.studentId}">selected</c:if>>
                                                                        ${m.fullName}
                                                                    </option>
                                                                </c:forEach>
                                                            </select>
                                                        </div>-->
                                                    </div>
                                                </form>

                                                <!-- Add Button -->
                                                <div>
                                                    <label class="search-label">&nbsp;</label>
                                                    <a class="btn-add" id="addNewRequirement"
                                                       onclick="location.href = 'AddRequirement?classid=${classid}'">
                                                        <i class="fa fa-plus"></i> ADD
                                                    </a>
                                                </div>
                                            </div>
                                        </div>

                                        <!-- Table Content với dữ liệu cứng -->
                                        <div class="table-responsive">
                                            <table class="requirements-table">
                                                <thead>
                                                    <tr>
                                                        <th class="name-column">Requirement Name</th>
                                                        <th class="description-column">Description</th>
                                                        <th class="owner-column">Owner</th>
                                                        <th class="date-column">Start Date</th>
                                                        <th class="date-column">Deadline</th>
                                                        <th class="subject-column">Subject</th>
                                                        <th class="status-column">Team</th>
                                                        <th class="status-column">Status</th>
                                                        <th class="status-column"></th>
                                                        <th class="status-column"></th>
                                                    </tr>
                                                </thead>
                                                <tbody>
                                                    <!-- DÒNG DỮ LIỆU CỨNG -->
                                                    <c:forEach var="x" items="${listR}">
                                                        <tr>
                                                            <td class="name-column" data-label="Name">
                                                                ${x.requirementName}
                                                            </td>
                                                            <td class="description-column" data-label="Description">
                                                                <div class="description-text" title="${x.requirementDescription}">
                                                                    ${x.requirementDescription}
                                                                </div>
                                                            </td>
                                                            <td class="owner-column" data-label="Owner">${x.fullName}</td>
                                                            <td class="date-column" data-label="Start Date"><fmt:formatDate value="${x.startIn}" pattern="dd/MM/yyyy" /></td>
                                                            <td class="date-column" data-label="Deadline"><fmt:formatDate value="${x.deadline}" pattern="dd/MM/yyyy" /></td>
                                                            <td class="subject-column" data-label="Subject">
                                                                <span class="subject-badge">${x.subjectSettingName}</span>
                                                            </td>
                                                            <td class="owner-column" data-label="Owner">${x.teamName}</td>
                                                            <td class="status-column" data-label="Status">
                                                                <span class="status-badge status-done">${x.status == 0 ? 'doing' : 'done'}</span>
                                                            </td>
                                                            <td class="actions-column" data-label="Actions">
                                                                <a href="RequirementDetail?requirementId=${x.requirementId}" class="btn-action btn-detail" title="View Requirement Detail">
                                                                    <i class="fa fa-info-circle"></i> Detail
                                                                </a>
                                                                <form action="RequirementList" method="post" style="display:inline;">
                                                                    <input type="hidden" name="requirementId" value="${x.requirementId}" />
                                                                    <input type="hidden" name="action" value="delete" />
                                                                    <button type="submit" class="btn-action btn-delete"
                                                                            onclick="return confirm('Are you sure you want to delete this requirement?');">
                                                                        <i class="fa fa-trash"></i> Delete
                                                                    </button>
                                                                </form>
                                                            </td>
                                                        </tr>
                                                    </c:forEach>

                                                </tbody>
                                            </table>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <!-- Content END-->

            <!-- Footer ==== -->
            <footer>
                <div class="footer-top">
                    <div class="pt-exebar">
                        <div class="container">
                            <div class="d-flex align-items-stretch">
                                <div class="pt-logo mr-auto">
                                    <a href="index.html"><img src="assets/images/logo-white.png" alt=""/></a>
                                </div>
                                <div class="pt-social-link">
                                    <ul class="list-inline m-a0">
                                        <li><a href="#" class="btn-link"><i class="fa fa-facebook"></i></a></li>
                                        <li><a href="#" class="btn-link"><i class="fa fa-twitter"></i></a></li>
                                        <li><a href="#" class="btn-link"><i class="fa fa-linkedin"></i></a></li>
                                        <li><a href="#" class="btn-link"><i class="fa fa-google-plus"></i></a></li>
                                    </ul>
                                </div>
                                <div class="pt-btn-join">
                                    <a href="#" class="btn">Join Now</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="footer-bottom">
                    <div class="container">
                        <div class="row">
                            <div class="col-lg-12 col-md-12 col-sm-12 text-center">
                                <a target="_blank" href="https://www.templateshub.net">Templates Hub</a>
                            </div>
                        </div>
                    </div>
                </div>
            </footer>
            <!-- Footer END ==== -->

            <!-- scroll top button -->
            <button class="back-to-top fa fa-chevron-up"></button>
        </div>

        <!-- External JavaScripts -->
        <script src="assets/js/jquery.min.js"></script>
        <script src="assets/vendors/bootstrap/js/popper.min.js"></script>
        <script src="assets/vendors/bootstrap/js/bootstrap.min.js"></script>
        <script src="assets/vendors/bootstrap-select/bootstrap-select.min.js"></script>
        <script src="assets/vendors/bootstrap-touchspin/jquery.bootstrap-touchspin.js"></script>
        <script src="assets/vendors/magnific-popup/magnific-popup.js"></script>
        <script src="assets/vendors/counter/waypoints-min.js"></script>
        <script src="assets/vendors/counter/counterup.min.js"></script>
        <script src="assets/vendors/imagesloaded/imagesloaded.js"></script>
        <script src="assets/vendors/masonry/masonry.js"></script>
        <script src="assets/vendors/masonry/filter.js"></script>
        <script src="assets/vendors/owl-carousel/owl.carousel.js"></script>
        <script src="assets/js/functions.js"></script>
        <script src="assets/js/contact.js"></script>
        <script src='assets/vendors/switcher/switcher.js'></script>

        <!-- Custom JavaScript -->
        <script>
                                                                                // Auto-submit form when filter changes or Enter pressed
                                                                                document.addEventListener('DOMContentLoaded', function () {
                                                                                    const searchInput = document.getElementById('searchKeyword');
                                                                                    const searchForm = document.getElementById('requirementsSearchForm');
                                                                                    const filterSelects = document.querySelectorAll('#statusFilter, #subjectFilter, #ownerFilter');

                                                                                    // Enter key search functionality
                                                                                    searchInput.addEventListener('keypress', function (e) {
                                                                                        if (e.key === 'Enter') {
                                                                                            e.preventDefault();
                                                                                            searchForm.submit();
                                                                                        }
                                                                                    });

                                                                                    // Auto-submit when filter changes
                                                                                    filterSelects.forEach(select => {
                                                                                        select.addEventListener('change', function () {
                                                                                            searchForm.submit();
                                                                                        });
                                                                                    });

                                                                                    // Focus on search input for quick access
                                                                                    searchInput.focus();
                                                                                });

                                                                                // Initialize tooltips
                                                                                $(document).ready(function () {
                                                                                    $('[title]').tooltip();
                                                                                });
        </script>
    </body>
</html>
