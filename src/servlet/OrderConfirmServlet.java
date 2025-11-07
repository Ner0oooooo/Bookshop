package servlet;

import model.*;
import org.apache.commons.beanutils.BeanUtils;
import service.OrderService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDateTime;
import java.util.Date;

@WebServlet(name = "order_confirm",urlPatterns = "/order_confirm")
public class OrderConfirmServlet extends HttpServlet {
    private OrderService oService = new OrderService();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Order o = (Order) request.getSession().getAttribute("order");
        
        // 检查购物车是否为空
        if (o == null || o.getItemMap().isEmpty()) {
            request.setAttribute("msg", "购物车为空，无法下单！");
            request.getRequestDispatcher("goods_cart.jsp").forward(request, response);
            return;
        }
        
        try {
            BeanUtils.copyProperties(o, request.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
//        o.setDatetime(new Date());
        o.setDatetime(LocalDateTime.now());
        o.setStatus(2);
        o.setUser((User) request.getSession().getAttribute("user"));
        
        // 尝试添加订单，如果库存不足会抛出异常
        try {
            oService.addOrder(o);
            request.getSession().removeAttribute("order");    //删除属性
            request.setAttribute("msg", "订单支付成功！");
            request.getRequestDispatcher("order_success.jsp").forward(request, response);
        } catch (RuntimeException e) {
            request.setAttribute("msg", e.getMessage());
            request.getRequestDispatcher("goods_cart.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
}
