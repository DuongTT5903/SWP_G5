<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Subject Setting Detail - ${subjectSetting.name}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .detail-card {
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            border: none;
        }
        .info-row {
            border-bottom: 1px solid #f8f9fa;
            padding: 15px 0;
        }
        .info-label {
            font-weight: 600;
            color: #495057;
        }
        .info-value {
            color: #212529;
        }
        .back-button {
            border-radius: 50px;
            padding: 8px 20px;
        }
    </style>
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="row justify-content-center">
        <div class="col-lg-8">

            <!-- Back Button -->
            <div class="mb-3">
                <a href="subjectsetting" class="btn btn-outline-secondary back-button">
                    <i class="fas fa-arrow-left me-2"></i>Quay lại danh sách
                </a>
            </div>

            <c:if test="${not empty error}">
                <div class="alert alert-danger text-center">
                    <i class="fas fa-exclamation-circle me-2"></i>${error}
                </div>
            </c:if>

            <c:if test="${not empty subjectSetting}">
                <!-- Subject Setting Detail Card -->
                <div class="card detail-card">
                    <div class="card-header bg-white border-0 pb-0">
                        <h2 class="h4">${subjectSetting.name}</h2>
                        <span class="badge bg-info">${subjectSetting.type}</span>
                    </div>

                    <div class="card-body">
                        <!-- Info Rows -->
                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-hashtag me-2 text-muted"></i>Setting ID
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.settingId}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-book me-2 text-muted"></i>Subject ID
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.subjectId}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-book-open me-2 text-muted"></i>Subject Name
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.setting.name}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-tag me-2 text-muted"></i>Name
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.name}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-layer-group me-2 text-muted"></i>Type
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.type}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-sliders-h me-2 text-muted"></i>Value
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.value}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-info-circle me-2 text-muted"></i>Description
                            </div>
                            <div class="col-sm-8 info-value">${subjectSetting.description}</div>
                        </div>

                        <div class="info-row row">
                            <div class="col-sm-4 info-label">
                                <i class="fas fa-toggle-on me-2 text-muted"></i>Status
                            </div>
                            <div class="col-sm-8 info-value">
                                <c:choose>
                                    <c:when test="${subjectSetting.status == 'active'}">
                                        <span class="badge bg-success">Active</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Inactive</span>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>

                    </div> <!-- card-body -->
                </div> <!-- card -->
            </c:if>

        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
