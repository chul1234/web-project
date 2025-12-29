<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>리뷰 수정</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .review-edit-card {
            max-width: 420px;
            margin: 60px auto;
            padding: 32px 28px 24px 28px;
            border-radius: 16px;
            box-shadow: 0 2px 16px rgba(0,0,0,0.08);
            background: #fff;
        }
    </style>
</head>
<body class="bg-light">
<div class="container">
    <div class="review-edit-card">
        <h2 class="mb-4 text-center fw-bold">리뷰 수정</h2>
        <form method="post" action="menu.ice">
            <input type="hidden" name="action" value="updateReview"/>
            <input type="hidden" name="reviewId" value="${review.reviewId}"/>
            <input type="hidden" name="menuId" value="${review.menuId}"/>
            <div class="mb-3">
                <label class="form-label">작성자</label>
                <input type="text" name="userName" class="form-control" value="${review.userName}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">별점</label>
                <select name="rating" class="form-select w-auto d-inline-block" required>
                    <option value="5" ${review.rating==5?'selected':''}>★★★★★</option>
                    <option value="4" ${review.rating==4?'selected':''}>★★★★☆</option>
                    <option value="3" ${review.rating==3?'selected':''}>★★★☆☆</option>
                    <option value="2" ${review.rating==2?'selected':''}>★★☆☆☆</option>
                    <option value="1" ${review.rating==1?'selected':''}>★☆☆☆☆</option>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">리뷰</label>
                <textarea name="content" class="form-control" rows="3" required>${review.content}</textarea>
            </div>
            <div class="d-grid gap-2">
                <button type="submit" class="btn btn-primary">리뷰 수정</button>
                <a href="menu.ice?action=viewMenu&menuId=${review.menuId}" class="btn btn-outline-secondary">돌아가기</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
