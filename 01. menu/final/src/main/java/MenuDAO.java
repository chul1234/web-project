import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MenuDAO {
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

    public void addMenu(Menu menu) throws Exception {
        Connection conn = connect();
        String sql = "INSERT INTO menu (menuDate, mealType, menuItems, img) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        try (conn; pstmt) {
            pstmt.setString(1, menu.getMenuDate());
            pstmt.setString(2, menu.getMealType());
            pstmt.setString(3, menu.getMenuItems());
            pstmt.setString(4, menu.getImg());
            pstmt.executeUpdate();
        }
    }

    public List<Menu> getAll() throws Exception {
        Connection conn = connect();
        String sql = "SELECT menuId, menuDate, mealType, menuItems, img FROM menu ORDER BY menuDate DESC, mealType";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Menu> menuList = new ArrayList<>();
        try (conn; pstmt; rs) {
            while (rs.next()) {
                Menu menu = new Menu();
                menu.setMenuId(rs.getInt("menuId"));
                menu.setMenuDate(rs.getString("menuDate"));
                menu.setMealType(rs.getString("mealType"));
                menu.setMenuItems(rs.getString("menuItems"));
                menu.setImg(rs.getString("img"));
                menuList.add(menu);
            }
        }
        return menuList;
    }

    public Menu getMenu(int menuId) throws Exception {
        Connection conn = connect();
        String sql = "SELECT menuId, menuDate, mealType, menuItems, img FROM menu WHERE menuId=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, menuId);
        ResultSet rs = pstmt.executeQuery();
        Menu menu = new Menu();
        if (rs.next()) {
            menu.setMenuId(rs.getInt("menuId"));
            menu.setMenuDate(rs.getString("menuDate"));
            menu.setMealType(rs.getString("mealType"));
            menu.setMenuItems(rs.getString("menuItems"));
            menu.setImg(rs.getString("img"));
        }
        rs.close();
        pstmt.close();
        conn.close();
        return menu;
    }

    public void delMenu(int menuId) throws Exception {
        String sql = "DELETE FROM menu WHERE menuId=?";
        try (Connection conn = connect();          
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, menuId);
        if (pstmt.executeUpdate() == 0) {
            throw new Exception("delMenu(DB)error");
            }
        } 
    }
    public void updateMenu(Menu menu) throws Exception {
    Connection conn = connect();
    String sql = "UPDATE menu SET menuDate=?, mealType=?, menuItems=?, img=? WHERE menuId=?";
    PreparedStatement pstmt = conn.prepareStatement(sql);
    try (conn; pstmt) {
        pstmt.setString(1, menu.getMenuDate());
        pstmt.setString(2, menu.getMealType());
        pstmt.setString(3, menu.getMenuItems());
        pstmt.setString(4, menu.getImg());
        pstmt.setInt(5, menu.getMenuId());
        pstmt.executeUpdate();
    }
}

}
