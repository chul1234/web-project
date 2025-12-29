public class Menu {
    private int menuId;
    private String menuDate;   // yyyy-MM-dd
    private String mealType;   // 조식/중식/석식
    private String menuItems;  // 메뉴 설명
    private String img;
    
    public Menu() {
    }

    public Menu(int menuId, String menuDate, String mealType, String menuItems, String img) {
        this.menuId = menuId;
        this.menuDate = menuDate;
        this.mealType = mealType;
        this.menuItems = menuItems;
        this.img = img;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getMenuDate() {
        return menuDate;
    }

    public void setMenuDate(String menuDate) {
        this.menuDate = menuDate;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getMenuItems() {
        return menuItems;
    }

    public void setMenuItems(String menuItems) {
        this.menuItems = menuItems;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    
}