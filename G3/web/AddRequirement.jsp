<%-- 
    Document   : addRequirement
    Created on : Jun 25, 2025
    Author     : LAPTOP
--%>

<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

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
    <title>Add Requirement - EduChamp</title>

    <!-- MOBILE SPECIFIC ============================================= -->
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- All PLUGINS CSS ============================================= -->
    <link rel="stylesheet" type="text/css" href="assets/css/assets.css">
    <link rel="stylesheet" type="text/css" href="assets/css/typography.css">
    <link rel="stylesheet" type="text/css" href="assets/css/shortcodes/shortcodes.css">
    <link rel="stylesheet" type="text/css" href="assets/css/style.css">
    <link class="skin" rel="stylesheet" type="text/css" href="assets/css/color/color-1.css">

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
                                <li><a href="requirements.html">Requirements</a></li>
                                <li class="active"><a href="addRequirement.jsp">Add Requirement</a></li>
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
                        <h1 class="text-white">Add New Requirement</h1>
                    </div>
                </div>
            </div>
            
            <!-- Breadcrumb row -->
            <div class="breadcrumb-row">
                <div class="container">
                    <ul class="list-inline">
                        <li><a href="index.html">Home</a></li>
                        <li><a href="requirements.html">Requirements</a></li>
                        <li>Add Requirement</li>
                    </ul>
                </div>
            </div>

            <div class="content-block">
                <div class="section-area section-sp1">
                    <div class="container">
                        <c:choose>
                            <c:when test="${param.msg == 'success'}">
                                <div class="alert alert-success">Requirement added successfully!</div>
                            </c:when>
                            <c:when test="${param.msg == 'fail'}">
                                <div class="alert alert-danger">Failed to add requirement. Please try again.</div>
                            </c:when>
                            <c:when test="${param.msg == 'empty'}">
                                <div class="alert alert-warning">Please fill in all required fields.</div>
                            </c:when>
                        </c:choose>
                        <div class="row">
                            <!-- Main Content -->
                            <div class="col-lg-8 col-xl-8">
                                
                                <!-- Add Requirement Form -->
                                <div class="profile-content-bx">
                                    <div class="tab-content">
                                        <div class="tab-pane active" id="add-requirement">
                                            <div class="profile-settings">
                                                <h3>Add New Requirement</h3>
                                                <form class="edit-profile" method="post" action="AddRequirement">
                                                    <!-- Hidden fields for user and team data -->
                                                    <input type="hidden" name="ownerId" value="<%= request.getSession().getAttribute("userId") %>">
                                                    <div class="form-group">
                                                        <label>Select Team *</label>
                                                        <select class="form-control" name="teamId" required>
                                                            <option value="">-- Choose Team --</option>
                                                            <c:forEach var="team" items="${teams}">
                                                                <option name="teamId" value="${team.teamId}">${team.teamName}</option>
                                                            </c:forEach>
                                                        </select>
                                                    </div>
                                                    
                                                    <div class="row">
                                                        <div class="col-12">
                                                            <div class="form-group">
                                                                <label>Requirement Name *</label>
                                                                <input class="form-control" 
                                                                       name="requirementName" 
                                                                       type="text" 
                                                                       placeholder="Enter requirement name"
                                                                       required
                                                                       maxlength="255">
                                                            </div>
                                                        </div>
                                                        
                                                        <div class="col-12">
                                                            <div class="form-group">
                                                                <label>Requirement Description *</label>
                                                                <textarea class="form-control" 
                                                                          name="requirementDescription" 
                                                                          rows="6" 
                                                                          placeholder="Enter detailed description of the requirement"
                                                                          required></textarea>
                                                            </div>
                                                        </div>
                                                        
                                                        <div class="col-12">
                                                            <div class="form-group">
                                                                <label>Select Milestone *</label>
                                                                <select class="form-control" name="milestoneId" required>
                                                                    <option value="">-- Choose Milestone --</option>
                                                                    <c:forEach var="milestone" items="${milestones}">
                                                                        <option name="milestoneId" value="${milestone.milestoneId}">
                                                                            ${milestone.milestoneName} 
                                                                        </option>
                                                                    </c:forEach>
                                                                </select>
                                                            </div>
                                                        </div>
<!--                                                        <div class="col-6">
                                                            <div class="form-group">
                                                                <label>Priority</label>
                                                                <select class="form-control" name="priority">
                                                                    <option value="Low">Low</option>
                                                                    <option value="Medium" selected>Medium</option>
                                                                    <option value="High">High</option>
                                                                    <option value="Critical">Critical</option>
                                                                </select>
                                                            </div>
                                                        </div>-->
                                                    </div>
                                                    <!-- Form Actions -->
                                                    <div class="row">
                                                        <div class="col-12">
                                                            <button type="submit" class="btn">
                                                                <i class="fa fa-plus"></i> Create Requirement
                                                            </button>
                                                            <button type="reset" class="btn btn-outline-secondary ml-2">
                                                                <i class="fa fa-refresh"></i> Reset Form
                                                            </button>
                                                        </div>
                                                    </div>
                                                </form>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <!-- Side bar -->
                           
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

    <!-- Custom JavaScript for form validation -->
    <script>
        $(document).ready(function() {
            // Form validation
            $('.edit-profile').submit(function(e) {
                var requirementName = $('input[name="requirementName"]').val().trim();
                var requirementDescription = $('textarea[name="requirementDescription"]').val().trim();
                var milestoneId = $('select[name="milestoneId"]').val();
                var teamId = $('select[name="teamId"]').val();

                if (requirementName === '') {
                    alert('Please enter requirement name');
                    e.preventDefault();
                    return false;
                }

                if (requirementDescription === '') {
                    alert('Please enter requirement description');
                    e.preventDefault();
                    return false;
                }

                if (milestoneId === '') {
                    alert('Please select a milestone');
                    e.preventDefault();
                    return false;
                }

                if (teamId === '') {
                    alert('Please select a team');
                    e.preventDefault();
                    return false;
                }

                return true;
            });

            // Auto-resize textarea
            $('textarea[name="requirementDescription"]').on('input', function() {
                this.style.height = 'auto';
                this.style.height = (this.scrollHeight) + 'px';
            });
        });
    </script>
</body>
</html>
