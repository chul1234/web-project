public class Review {
    private int reviewId;
    private int menuId;
    private String userName;
    private int rating;           // 1~5점
    private String content;
    private String regDate;
    
    public Review() {
    }

    public Review(int reviewId, int menuId, String userName, int rating, String content, String regDate) {
        this.reviewId = reviewId;
        this.menuId = menuId;
        this.userName = userName;
        this.rating = rating;
        this.content = content;
        this.regDate = regDate;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRegDate() {
        return regDate;
    }

    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }

    
}
