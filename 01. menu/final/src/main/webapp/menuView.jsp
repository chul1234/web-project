<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>메뉴 상세 보기</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .menu-detail-card {
            max-width: 600px;
            margin: 40px auto 32px auto;
            border-radius: 16px;
            box-shadow: 0 2px 16px rgba(0,0,0,0.08);
            background: #fff;
        }
        .menu-img-preview {
            width: 100%;
            max-width: 350px;
            height: 180px;
            object-fit: cover;
            border-radius: 8px;
            background: #eee;
            display: block;
            margin: 0 auto 16px auto;
        }
        .review-section {
            max-width: 600px;
            margin: 0 auto 32px auto;
            background: #fff;
            border-radius: 16px;
            box-shadow: 0 2px 16px rgba(0,0,0,0.06);
            padding: 32px 28px 24px 28px;
        }
        .review-list {
            max-width: 600px;
            margin: 0 auto 32px auto;
        }
        .review-item {
            border-bottom: 1px solid #eee;
            padding: 16px 0 10px 0;
        }
        .review-item:last-child {
            border-bottom: none;
        }
        .review-rating {
            color: #fbbf24;
            font-size: 1.1rem;
            font-weight: bold;
        }
    </style>
</head>
<body class="bg-light">

<!-- 메뉴 상세 카드 -->
<div class="menu-detail-card p-4">
    <h2 class="fw-bold mb-3 text-center">메뉴 상세 정보</h2>
    <table class="table table-borderless mb-2">
        <tr>
            <th class="text-end" style="width:120px;">날짜</th>
            <td>${menu.menuDate}</td>
        </tr>
        <tr>
            <th class="text-end">식사 종류</th>
            <td>${menu.mealType}</td>
        </tr>
        <tr>
            <th class="text-end">메뉴</th>
            <td>${menu.menuItems}</td>
        </tr>
        <tr>
            <th class="text-end">이미지</th>
            <td>
                <c:if test="${not empty menu.img}">
                    <img src="${menu.img}" class="menu-img-preview"/>
                </c:if>
            </td>
        </tr>
        <tr>
            <th class="text-end">평균 별점</th>
            <td>
                <c:choose>
                    <c:when test="${not empty avgRating}">
                        <span class="fw-bold">${avgRating}</span>
                    </c:when>
                    <c:otherwise>
                        <span class="text-muted">별점 없음</span>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </table>
    <div class="text-center mt-3">
        <a href="menu.ice?action=listMenu" class="btn btn-outline-secondary">목록으로</a>
    </div>
</div>

<!-- 리뷰 작성 -->
<div class="review-section mb-4">
    <h4 class="fw-bold mb-3">리뷰 작성</h4>
    <form method="post" action="menu.ice">
        <input type="hidden" name="action" value="addReview"/>
        <input type="hidden" name="menuId" value="${menu.menuId}"/>
        <div class="mb-3">
            <label class="form-label">작성자</label>
            <input type="text" name="userName" class="form-control" required>
        </div>
        <div class="mb-3">
            <label class="form-label">별점</label>
            <select name="rating" class="form-select w-auto d-inline-block" required>
                <option value="5">★★★★★</option>
                <option value="4">★★★★☆</option>
                <option value="3">★★★☆☆</option>
                <option value="2">★★☆☆☆</option>
                <option value="1">★☆☆☆☆</option>
            </select>
        </div>
        <div class="mb-3">
            <label class="form-label">리뷰</label>
            <textarea name="content" class="form-control" rows="3" required></textarea>
        </div>
        <button type="submit" class="btn btn-primary">리뷰 등록</button>
    </form>
</div>

<!-- 리뷰 목록 -->
<div class="review-list">
    <h4 class="fw-bold mb-3">리뷰 목록</h4>
    <c:forEach var="review" items="${reviews}">
        <div class="review-item">
            <div>
                <b>${review.userName}</b>
                <span class="review-rating">| 별점: ${review.rating}점</span>
            </div>
            <div class="mb-1">${review.content}</div>
            <div class="text-muted mb-2" style="font-size:0.95rem;">${review.regDate}</div>
            <div>
                <form method="get" action="menu.ice" style="display:inline;">
                    <input type="hidden" name="action" value="editReview"/>
                    <input type="hidden" name="reviewId" value="${review.reviewId}"/>
                    <input type="hidden" name="menuId" value="${menu.menuId}"/>
                    <button type="submit" class="btn btn-outline-warning btn-sm me-1">수정</button>
                </form>
                <form method="post" action="menu.ice" style="display:inline;">
                    <input type="hidden" name="action" value="delReview"/>
                    <input type="hidden" name="reviewId" value="${review.reviewId}"/>
                    <input type="hidden" name="menuId" value="${menu.menuId}"/>
                    <button type="submit" class="btn btn-outline-danger btn-sm" onclick="return confirm('리뷰를 삭제하시겠습니까?')">삭제</button>
                </form>
            </div>
        </div>
    </c:forEach>
</div>

</body>
</html>
