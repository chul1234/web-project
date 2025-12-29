<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>메뉴 수정</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .edit-card {
            max-width: 480px;
            margin: 60px auto;
            padding: 32px 28px 24px 28px;
            border-radius: 18px;
            box-shadow: 0 2px 16px rgba(0,0,0,0.08);
            background: #fff;
        }
        .edit-img-preview {
            width: 140px;
            height: 110px;
            object-fit: cover;
            border-radius: 8px;
            margin-top: 8px;
            margin-bottom: 10px;
            background: #eee;
        }
    </style>
</head>
<body class="bg-light">
<div class="container">
    <div class="edit-card">
        <h2 class="mb-4 text-center fw-bold">메뉴 수정</h2>
        <form action="menu.ice?action=updateMenu" method="post" enctype="multipart/form-data">
            <input type="hidden" name="menuId" value="${menu.menuId}"/>
            <div class="mb-3">
                <label class="form-label">날짜</label>
                <input type="date" name="menuDate" class="form-control" value="${menu.menuDate}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">식사 종류</label>
                <input type="text" name="mealType" class="form-control" value="${menu.mealType}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">메뉴</label>
                <textarea name="menuItems" class="form-control" rows="3" required>${menu.menuItems}</textarea>
            </div>
            <div class="mb-3">
                <label class="form-label">이미지</label>
                <input type="file" name="file" class="form-control">
                <c:if test="${not empty menu.img}">
                    <img src="${menu.img}" class="edit-img-preview"/>
                    <input type="hidden" name="oldImg" value="${menu.img}"/>
                </c:if>
            </div>
            <div class="d-grid gap-2">
                <button type="submit" class="btn btn-primary">수정</button>
                <a href="menu.ice?action=listMenu" class="btn btn-outline-secondary">목록으로</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
