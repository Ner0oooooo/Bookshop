package servlet;

import model.Goods;
import service.GoodsService;
import service.CommentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "goods_detail",urlPatterns = "/goods_detail")
public class GoodsDetailServlet extends HttpServlet {

    private GoodsService gService = new GoodsService();
    private CommentService cService = new CommentService();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Goods g = gService.getGoodsById(id);
        request.setAttribute("g", g);
        
        // 获取商品评价列表
        request.setAttribute("comments", cService.getCommentsByGoodsId(id));
        request.setAttribute("commentCount", cService.getCommentCountByGoodsId(id));
        
        request.getRequestDispatcher("/goods_detail.jsp").forward(request, response);
    }
}
