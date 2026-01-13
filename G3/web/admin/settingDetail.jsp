<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Setting Detail - ${setting.name}</title>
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
        .info-row:last-child {
            border-bottom: none;
        }
        .info-label {
            font-weight: 600;
            color: #495057;
        }
        .info-value {
            color: #212529;
        }
        .badge-role { background-color: #6f42c1; }
        .badge-subject { background-color: #20c997; }
        .badge-level { background-color: #fd7e14; }
        .badge-status { background-color: #0d6efd; }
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
                    <a href="setting" class="btn btn-outline-secondary back-button">
                        <i class="fas fa-arrow-left me-2"></i>Back to Settings
                    </a>
                </div>
                
                <c:choose>
                    <c:when test="${not empty setting}">
                        <!-- Setting Detail Card -->
                        <div class="card detail-card">
                            <div class="card-header bg-white border-0 pb-0">
                                <div class="d-flex justify-content-between align-items-start">
                                    <div>
                                        <h2 class="h3 mb-2">${setting.name}</h2>
                                        <span class="badge badge-${setting.type.toLowerCase()} fs-6">${setting.type}</span>
                                    </div>
                                    <div class="dropdown">
                                        <button class="btn btn-outline-secondary dropdown-toggle" type="button" data-bs-toggle="dropdown">
                                            <i class="fas fa-ellipsis-v"></i>
                                        </button>
                                        <ul class="dropdown-menu">
                                            <li>
                                                <button class="dropdown-item" onclick="editSetting(${setting.settingId}, '${setting.name}', '${setting.type}', '${setting.description}', '${setting.status}')">
                                                    <i class="fas fa-edit me-2"></i>Edit Setting
                                                </button>
                                            </li>
                                            <li>
                                                <button class="dropdown-item text-danger" onclick="deleteSetting(${setting.settingId})">
                                                    <i class="fas fa-trash me-2"></i>Delete Setting
                                                </button>
                                            </li>
                                        </ul>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="card-body">
                                <!-- Setting Information -->
                                <div class="info-row">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <span class="info-label">
                                                <i class="fas fa-hashtag me-2 text-muted"></i>Setting ID
                                            </span>
                                        </div>
                                        <div class="col-sm-8">
                                            <span class="info-value">${setting.settingId}</span>
                                        </div>
                                    </div>
                                </div>
                                
                                <div class="info-row">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <span class="info-label">
                                                <i class="fas fa-tag me-2 text-muted"></i>Name
                                            </span>
                                        </div>
                                        <div class="col-sm-8">
                                            <span class="info-value">${setting.name}</span>
                                        </div>
                                    </div>
                                </div>
                                
                                <div class="info-row">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <span class="info-label">
                                                <i class="fas fa-layer-group me-2 text-muted"></i>Type
                                            </span>
                                        </div>
                                        <div class="col-sm-8">
                                            <span class="info-value">${setting.type}</span>
                                        </div>
                                    </div>
                                </div>

                                <div class="info-row">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <span class="info-label">
                                                <i class="fas fa-info-circle me-2 text-muted"></i>Description
                                            </span>
                                        </div>
                                        <div class="col-sm-8">
                                            <span class="info-value">${setting.description}</span>
                                        </div>
                                    </div>
                                </div>

                                <div class="info-row">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <span class="info-label">
                                                <i class="fas fa-toggle-on me-2 text-muted"></i>Status
                                            </span>
                                        </div>
                                        <div class="col-sm-8">
                                            <span class="info-value">
                                                <c:choose>
                                                    <c:when test="${setting.status == 'active'}">
                                                        <span class="badge bg-success">Active</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">Inactive</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </span>
                                        </div>
                                    </div>
                                </div>

                            </div> <!-- card-body -->
                        </div> <!-- card -->
                    </c:when>

                    <c:otherwise>
                        <div class="alert alert-warning text-center">
                            <i class="fas fa-exclamation-triangle me-2"></i>Setting not found!
                        </div>
                    </c:otherwise>
                </c:choose>

            </div> <!-- col -->
        </div> <!-- row -->
    </div> <!-- container -->

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
