package servlet;

import model.Goods;
import model.Page;
import model.Type;
import service.GoodsService;
import service.TypeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "goods_List",urlPatterns = "/goods_list")
public class GoodsListServlet extends HttpServlet {
    private GoodsService gService=new GoodsService();
    private TypeService tService=new TypeService();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id=0;
        if(request.getParameter("typeid")!=null)
        {
            id=Integer.parseInt(request.getParameter("typeid"));
        }
        int pageNumber=1;
        if(request.getParameter("pageNumber")!=null) {
            try {
                pageNumber=Integer.parseInt(request.getParameter("pageNumber"));
            } catch (Exception e) {

            }

        }
        
        // 获取筛选参数
        String minPriceStr = request.getParameter("minPrice");
        String maxPriceStr = request.getParameter("maxPrice");
        String press = request.getParameter("press");
        String sort = request.getParameter("sort");
        
        // 转换价格参数
        double minPrice = 0;
        double maxPrice = Double.MAX_VALUE;
        
        if(minPriceStr != null && !minPriceStr.isEmpty()) {
            try {
                minPrice = Double.parseDouble(minPriceStr);
            } catch (NumberFormatException e) {
                minPrice = 0;
            }
        }
        
        if(maxPriceStr != null && !maxPriceStr.isEmpty()) {
            try {
                maxPrice = Double.parseDouble(maxPriceStr);
            }
            catch (NumberFormatException e) {
                maxPrice = Double.MAX_VALUE;
            }
        }
        
        Type t=null;
        if(id!=0)
        {
            t=tService.selectTypeNameByID(id);
        }
        request.setAttribute("t",t);
        
        if(pageNumber<=0)
            pageNumber=1;
        
        // 使用带筛选和排序的方法获取分页数据
        Page p=gService.selectPageByTypeID(id, pageNumber, minPrice, maxPrice, press, sort);

        if(p.getTotalPage()==0)
        {
            p.setTotalPage(1);
            p.setPageNumber(1);
        } else {
            if(pageNumber>=p.getTotalPage()+1)
            {
                p=gService.selectPageByTypeID(id, p.getTotalPage(), minPrice, maxPrice, press, sort);
            }
        }

        request.setAttribute("p",p);
        request.setAttribute("id",String.valueOf(id));
        
        // 将筛选参数传递回页面
        request.setAttribute("minPrice", minPriceStr);
        request.setAttribute("maxPrice", maxPriceStr);
        request.setAttribute("press", press);
        request.setAttribute("sort", sort);
        
        request.getRequestDispatcher("/goods_list.jsp").forward(request,response);
    }
}
