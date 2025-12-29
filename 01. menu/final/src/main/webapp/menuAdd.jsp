<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>메뉴 등록</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .add-card {
            max-width: 480px;
            margin: 60px auto;
            padding: 32px 28px 24px 28px;
            border-radius: 18px;
            box-shadow: 0 2px 16px rgba(0,0,0,0.08);
            background: #fff;
        }
    </style>
</head>
<body class="bg-light">
<div class="container">
    <div class="add-card">
        <h2 class="mb-4 text-center fw-bold">메뉴 등록</h2>
        <form method="post" action="menu.ice" enctype="multipart/form-data">
            <input type="hidden" name="action" value="addMenu" />
            <div class="mb-3">
                <label class="form-label">날짜</label>
                <input type="date" name="menuDate" class="form-control" required />
            </div>
            <div class="mb-3">
                <label class="form-label">식사구분</label>
                <select name="mealType" class="form-select" required>
                    <option value="조식">조식</option>
                    <option value="중식">중식</option>
                    <option value="석식">석식</option>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">메뉴 설명</label>
                <textarea name="menuItems" class="form-control" rows="3" required></textarea>
            </div>
            <div class="mb-4">
                <label class="form-label">이미지</label>
                <input type="file" name="file" accept="image/*" class="form-control"/>
            </div>
            <div class="d-grid gap-2">
                <button type="submit" class="btn btn-success">등록</button>
                <a href="menu.ice?action=listMenu" class="btn btn-outline-secondary">목록으로</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
