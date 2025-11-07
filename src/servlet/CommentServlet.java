package servlet;

import model.Comment;
import service.CommentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * @className: CommentServlet
 * @author: Lin
 * @描述: 用户评价Servlet
 * @date: 2023/10/05 15:00
 * @version: 1.0
 */
@WebServlet(name = "comment", urlPatterns = {"/comment/submit", "/comment/list"})
public class CommentServlet extends HttpServlet {
    private CommentService cService = new CommentService();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        
        if (uri.endsWith("/comment/submit")) {
            submitComment(request, response);
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        
        if (uri.endsWith("/comment/list")) {
            getCommentList(request, response);
        }
    }
    
    // 提交评价
    private void submitComment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        // 获取当前登录用户
        HttpSession session = request.getSession();
        model.User user = (model.User) session.getAttribute("user");
        
        if (user == null) {
            // 用户未登录，跳转到登录页面
            response.sendRedirect(request.getContextPath() + "/user_login.jsp");
            return;
        }
        
        // 获取评价参数
        int goodsId = Integer.parseInt(request.getParameter("goodsId"));
        String content = request.getParameter("content");
        int rating = Integer.parseInt(request.getParameter("rating"));
        
        // 创建评价对象
        Comment comment = new Comment();
        comment.setGoodsId(goodsId);
        comment.setUserId(user.getId());
        comment.setContent(content);
        comment.setRating(rating);
        
        // 提交评价
        int result = cService.submitComment(comment);
        
        // 跳回商品详情页
        response.sendRedirect(request.getContextPath() + "/goods_detail?id=" + goodsId);
    }
    
    // 获取评价列表
    private void getCommentList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 这个方法可以用于AJAX请求获取评价列表
        // 这里简单实现，实际项目中可以根据需要扩展
        int goodsId = Integer.parseInt(request.getParameter("goodsId"));
        request.setAttribute("comments", cService.getCommentsByGoodsId(goodsId));
        request.getRequestDispatcher("/comment_list.jsp").forward(request, response);
    }
}