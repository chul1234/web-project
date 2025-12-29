import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.commons.beanutils.BeanUtils;

@WebServlet(name = "Menu Controller", urlPatterns = {"/menu.ice"})
@MultipartConfig(maxFileSize = 1024 * 1024 * 10, location="D:/xampp/tomcat/webapps/")
public class MenuController extends HttpServlet {

    private MenuDAO menuDao;
    private ReviewDAO reviewDao;
    private ServletContext context;
    private final String START_PAGE = "menuList.jsp";

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        menuDao = new MenuDAO();
        reviewDao = new ReviewDAO();
        context = getServletContext();
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        Method m;
        String view = "";
        if (action == null) {
            action = "listMenu";
        }
        try {
            m = this.getClass().getMethod(action, HttpServletRequest.class);
            view = (String) m.invoke(this, req);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            context.log("요청 action이 없음!");
            req.setAttribute("error", "action 명령이 잘못 전달되었습니다.");
            view = START_PAGE;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (view.startsWith("redirect:/")) {
            view = view.substring("redirect:/".length());
            resp.sendRedirect(view);
        } else {
            req.getRequestDispatcher(view).forward(req, resp);
        }
    }

    // 메뉴 등록
    public String addMenu(HttpServletRequest req) {
        Menu menu = new Menu();
        try {
            Part part = req.getPart("file");
            String fileName = getFilename(part);
            if (fileName != null && !fileName.isEmpty()) {
                File dir = new File("D:/xampp/tomcat/webapps/img");
                if (!dir.exists()) dir.mkdirs();
                fileName = "/img/" + fileName;
                part.write(fileName);
            }
            BeanUtils.populate(menu, req.getParameterMap());
            menu.setImg(fileName);
            menuDao.addMenu(menu);
        } catch (Exception e) {
            e.printStackTrace();
            context.log("메뉴 추가 과정에서 문제가 발생했습니다");
            req.setAttribute("error", "메뉴가 정상적으로 등록되지 않았습니다.");
            return listMenu(req);
        }
        return "redirect:/menu.ice?action=listMenu";
    }

    private String getFilename(Part part) {
        String fileName = null;
        String header = part.getHeader("content-disposition");
        int start = header.indexOf("filename=");
        if (start >= 0) {
            fileName = header.substring(start);
            fileName = fileName.substring(fileName.indexOf("\"") + 1, fileName.lastIndexOf("\""));
        }
        return fileName;
    }

    // 메뉴 목록
    public String listMenu(HttpServletRequest req) {
        try {
            List<Menu> list = menuDao.getAll();
            req.setAttribute("menuList", list);
        } catch (Exception e) {
            e.printStackTrace();
            context.log("메뉴 리스트 과정에서 문제가 발생했습니다");
            req.setAttribute("error", "메뉴 리스트를 가져오는 과정에서 문제가 발생했습니다.");
        }
        return START_PAGE;
    }

    // 메뉴 상세 + 리뷰
    public String viewMenu(HttpServletRequest req) {
        String menuIdParam = req.getParameter("menuId");
        if (menuIdParam == null || menuIdParam.trim().isEmpty()) {
            req.setAttribute("error", "메뉴 ID가 없습니다.");
            return listMenu(req);
        }
        int menuId;
        try {
            menuId = Integer.parseInt(menuIdParam);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "잘못된 메뉴 ID입니다: " + menuIdParam);
            return listMenu(req);
        }
        try {
            Menu menu = menuDao.getMenu(menuId);
            if (menu == null || menu.getMenuId() == 0) {
                req.setAttribute("error", "해당 메뉴가 존재하지 않습니다. ID: " + menuId);
                return listMenu(req);
            }
            List<Review> reviews = reviewDao.getReviewsByMenu(menuId);
            double avgRating = reviewDao.getAverageRating(menuId);
            req.setAttribute("menu", menu);
            req.setAttribute("reviews", reviews != null ? reviews : new ArrayList<>());
            req.setAttribute("avgRating", avgRating);
        } catch (Exception e) {
            e.printStackTrace();
            context.log("메뉴 상세보기 과정에서 문제가 발생했습니다: " + e.getMessage());
            req.setAttribute("error", "메뉴를 정상적으로 가져오지 못했습니다: " + e.getMessage());
            return listMenu(req);
        }
        return "menuView.jsp";
    }

    // 리뷰 등록
    public String addReview(HttpServletRequest req) {
        try {
            Review review = new Review();
            review.setMenuId(Integer.parseInt(req.getParameter("menuId")));
            review.setUserName(req.getParameter("userName"));
            review.setRating(Integer.parseInt(req.getParameter("rating")));
            review.setContent(req.getParameter("content"));

            reviewDao.addReview(review);

            // 등록 후 해당 메뉴 상세로 리다이렉트 (action명을 viewMenu로 맞춤)
            return "redirect:/menu.ice?action=viewMenu&menuId=" + review.getMenuId();
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "리뷰 등록 중 오류 발생: " + e.getMessage());
            return viewMenu(req); // 오류 시 상세 페이지로
        }
    }

    // 메뉴 삭제
    public String delMenu(HttpServletRequest req) {
        int menuId = Integer.parseInt(req.getParameter("menuId"));
        try {
            menuDao.delMenu(menuId);
        } catch (Exception e) {
            e.printStackTrace();
            context.log("메뉴 삭제 과정에서 문제가 발생했습니다");
            req.setAttribute("error", "메뉴를 정상적으로 삭제하지 못했습니다.");
            return listMenu(req);
        }
        return "redirect:/menu.ice?action=listMenu";
    }

    public String delReview(HttpServletRequest req) {
    try {
        int reviewId = Integer.parseInt(req.getParameter("reviewId"));
        int menuId = Integer.parseInt(req.getParameter("menuId"));
        reviewDao.delReview(reviewId);
        return "redirect:/menu.ice?action=viewMenu&menuId=" + menuId;
    } catch (Exception e) {
        e.printStackTrace();
        req.setAttribute("error", "리뷰 삭제 중 오류 발생: " + e.getMessage());
        return viewMenu(req);
        }
    }
     // 메뉴 수정 폼
    public String editMenu(HttpServletRequest req) {
        try {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            Menu menu = menuDao.getMenu(menuId);
            req.setAttribute("menu", menu);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "메뉴 조회 중 오류가 발생했습니다.");
        }
        return "menuEdit.jsp";
    }

    // 메뉴 업데이트
    public String updateMenu(HttpServletRequest req) {
        try {
            req.setCharacterEncoding("UTF-8");
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            Menu menu = new Menu();
            menu.setMenuId(menuId);
            menu.setMenuDate(req.getParameter("menuDate"));
            menu.setMealType(req.getParameter("mealType"));
            menu.setMenuItems(req.getParameter("menuItems"));

            String oldImg = req.getParameter("oldImg");
            Part part = req.getPart("file");
            String fileName = getFilename(part);

            if (fileName != null && !fileName.isEmpty()) {
                File dir = new File("D:/xampp/tomcat/webapps/img");
                if (!dir.exists()) dir.mkdirs();
                fileName = "/img/" + fileName;
                part.write(fileName);
                menu.setImg(fileName);
            } else {
                menu.setImg(oldImg); // 이미지 변경 없으면 기존 이미지 유지
            }

            menuDao.updateMenu(menu);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "메뉴 수정 중 오류가 발생했습니다.");
            return listMenu(req);
        }
        return "redirect:/menu.ice?action=listMenu";
    }

    // 리뷰 수정 폼 보여주기
public String editReview(HttpServletRequest req) {
    try {
        int reviewId = Integer.parseInt(req.getParameter("reviewId"));
        Review review = reviewDao.getReview(reviewId); // getReview 메서드 필요
        req.setAttribute("review", review);
        return "reviewEdit.jsp";
    } catch (Exception e) {
        e.printStackTrace();
        req.setAttribute("error", "리뷰 조회 중 오류가 발생했습니다.");
        return listMenu(req);
    }
}

// 리뷰 업데이트 처리
public String updateReview(HttpServletRequest req) {
    try {
        int reviewId = Integer.parseInt(req.getParameter("reviewId"));
        int menuId = Integer.parseInt(req.getParameter("menuId"));
        String userName = req.getParameter("userName");
        int rating = Integer.parseInt(req.getParameter("rating"));
        String content = req.getParameter("content");
        Review review = new Review();
        review.setReviewId(reviewId);
        review.setMenuId(menuId);
        review.setUserName(userName);
        review.setRating(rating);
        review.setContent(content);
        reviewDao.updateReview(review);
    } catch (Exception e) {
        e.printStackTrace();
        req.setAttribute("error", "리뷰 수정 중 오류가 발생했습니다.");
    }
    // 수정 후 해당 메뉴 상세보기로 리다이렉트
    return "redirect:/menu.ice?action=viewMenu&menuId=" + req.getParameter("menuId");
}

}
