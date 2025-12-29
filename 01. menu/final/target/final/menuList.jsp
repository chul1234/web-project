<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>학식 메뉴</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .menu-card {
            border-radius: 16px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            overflow: hidden;
            transition: box-shadow 0.2s;
            margin-bottom: 24px;
            background: #fff;
        }
        .menu-card:hover {
            box-shadow: 0 6px 24px rgba(0,0,0,0.15);
        }
        .menu-img {
            width: 100%;
            height: 180px;
            object-fit: cover;
            background: #eee;
        }
        .menu-card-body {
            padding: 16px 16px 12px 16px;
        }
        .menu-title {
            font-size: 1.1rem;
            font-weight: 600;
            margin-bottom: 4px;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }
        .menu-meta {
            color: #757575;
            font-size: 0.97rem;
        }
        .menu-date {
            font-size: 0.95rem;
            color: #757575;
        }
        .action-btns .btn {
            min-width: 60px;
            margin-right: 4px;
        }
    </style>
</head>
<body class="bg-light">
<div class="container py-5">
    <!-- 상단 메뉴 등록 버튼 -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="mb-0">학식 메뉴</h2>
        <a href="menuAdd.jsp" class="btn btn-success">메뉴 등록</a>
    </div>
    <div class="row g-4">
        <c:forEach var="menu" items="${menuList}">
            <div class="col-12 col-sm-6 col-md-4 col-lg-3">
                <div class="menu-card position-relative">
                    <c:if test="${not empty menu.img}">
                        <img src="${menu.img}" class="menu-img"/>
                    </c:if>
                    <div class="menu-card-body">
                        <div class="d-flex justify-content-between align-items-center mb-1">
                            <div class="menu-title" title="${menu.menuItems}">${menu.menuItems}</div>
                            <span class="menu-meta">${menu.mealType}</span>
                        </div>
                        <div class="menu-date mb-2">
                            <c:if test="${not empty menu.menuDate}">${menu.menuDate}</c:if>
                        </div>
                        <div class="action-btns d-flex justify-content-between">
                            <a href="menu.ice?action=viewMenu&menuId=${menu.menuId}" class="btn btn-outline-primary btn-sm">리뷰</a>
                            <a href="menu.ice?action=editMenu&menuId=${menu.menuId}" class="btn btn-outline-warning btn-sm">수정</a>
                            <form method="post" action="menu.ice" style="display:inline;" onsubmit="return confirm('정말 삭제하시겠습니까?');">
                                <input type="hidden" name="action" value="delMenu"/>
                                <input type="hidden" name="menuId" value="${menu.menuId}"/>
                                <button type="submit" class="btn btn-outline-danger btn-sm">삭제</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>
