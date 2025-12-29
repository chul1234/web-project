import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReviewDAO {
    final String driver = "org.mariadb.jdbc.Driver";
    final String dbname = "mywebdb";
    final String url = "jdbc:mariadb://localhost:3306/" + dbname;
    final String user = "root";
    final String password = "";

    public Connection connect() {
        Connection conn = null;
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) { e.printStackTrace(); }
        return conn;
    }

    public void addReview(Review review) throws Exception {
        Connection conn = connect();
        String sql = "INSERT INTO review (menuId, userName, rating, content) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        try (conn; pstmt) {
            pstmt.setInt(1, review.getMenuId());
            pstmt.setString(2, review.getUserName());
            pstmt.setInt(3, review.getRating());
            pstmt.setString(4, review.getContent());
            pstmt.executeUpdate();
        } catch(Exception e) {
            e.printStackTrace();
            throw new Exception("리뷰 등록 중 오류 발생: " + e.getMessage());
        }
    }

    public List<Review> getReviewsByMenu(int menuId) throws Exception {
        Connection conn = connect();
        String sql = "SELECT * FROM review WHERE menuId=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, menuId);
        ResultSet rs = pstmt.executeQuery();
        List<Review> list = new ArrayList<>();
        try (conn; pstmt; rs) {
            while (rs.next()) {
                Review review = new Review();
                review.setReviewId(rs.getInt("reviewId"));
                review.setMenuId(rs.getInt("menuId"));
                review.setUserName(rs.getString("userName"));
                review.setRating(rs.getInt("rating"));
                review.setContent(rs.getString("content"));
                review.setRegDate(rs.getString("regDate"));
                list.add(review);
            }
        }
        return list;
    }

    public double getAverageRating(int reviewId) throws Exception {
        Connection conn = connect();
        String sql = "SELECT AVG(rating) FROM review WHERE menuId=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, reviewId);
        ResultSet rs = pstmt.executeQuery();
        double avg = 0;
        if (rs.next()) avg = rs.getDouble(1);
        return avg;
    }
    public void delReview(int reviewId) throws Exception {
    String sql = "DELETE FROM review WHERE reviewId=?";
    try (Connection conn = connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, reviewId);
        pstmt.executeUpdate();
    }
}
    public void updateReview(Review review) throws Exception {
    String sql = "UPDATE review SET userName=?, rating=?, content=? WHERE reviewId=?";
    try (Connection conn = connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, review.getUserName());
        pstmt.setInt(2, review.getRating());
        pstmt.setString(3, review.getContent());
        pstmt.setInt(4, review.getReviewId());
        pstmt.executeUpdate();
    }
}
    public Review getReview(int reviewId) throws Exception {
    Connection conn = connect();
    String sql = "SELECT * FROM review WHERE reviewId=?";
    PreparedStatement pstmt = conn.prepareStatement(sql);
    pstmt.setInt(1, reviewId);
    ResultSet rs = pstmt.executeQuery();
    Review review = null;
    try (conn; pstmt; rs) {
        if (rs.next()) {
            review = new Review();
            review.setReviewId(rs.getInt("reviewId"));
            review.setMenuId(rs.getInt("menuId"));
            review.setUserName(rs.getString("userName"));
            review.setRating(rs.getInt("rating"));
            review.setContent(rs.getString("content"));
            review.setRegDate(rs.getString("regDate"));
        }
    }
    return review;
}


}
