<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <title>分类</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
    <link type="text/css" rel="stylesheet" href="css/bootstrap.css">
    <link type="text/css" rel="stylesheet" href="css/style.css">
    <link rel="shortcut icon" href="https://pic1.imgdb.cn/item/635d4e7f16f2c2beb1394e9a.png">
    <script type="text/javascript" src="js/jquery.min.js"></script>
    <script type="text/javascript" src="js/bootstrap.min.js"></script>
    <script type="text/javascript" src="js/simpleCart.min.js"></script>
    <script type="text/javascript" src="layer/layer.js"></script>
    <script type="text/javascript" src="js/cart.js"></script>
</head>
<body>

<!--header-->
<jsp:include page="header.jsp">
    <jsp:param name="flag" value="2"></jsp:param>
</jsp:include>
<!--//header-->


<!--products-->
<div class="products">
    <div class="container">
        <h2><c:choose><c:when test="${empty t}">全部系列</c:when><c:otherwise>${t.name}</c:otherwise> </c:choose></h2>

        <!-- 筛选和排序区域 -->
        <div class="col-md-12 filter-sort-sec">
            <form method="get" action="${pageContext.request.contextPath }/goods_list">
                <input type="hidden" name="typeid" value="${id}">
                <div class="row">
                    <div class="col-md-3">
                        <label>价格区间：</label>
                        <input type="number" name="minPrice" placeholder="最低价" value="${minPrice}" step="0.01">
                        <span> - </span>
                        <input type="number" name="maxPrice" placeholder="最高价" value="${maxPrice}" step="0.01">
                    </div>
                    <div class="col-md-3">
                        <label>出版社：</label>
                        <input type="text" name="press" placeholder="出版社" value="${press}">
                    </div>
                    <div class="col-md-3">
                        <label>排序：</label>
                        <select name="sort">
                            <option value="" ${empty sort ? 'selected' : ''}>默认排序</option>
                            <option value="price_asc" ${sort == 'price_asc' ? 'selected' : ''}>价格从低到高</option>
                            <option value="price_desc" ${sort == 'price_desc' ? 'selected' : ''}>价格从高到低</option>
                        </select>
                    </div>
                    <div class="col-md-3">
                        <br>
                        <input type="submit" value="筛选" class="btn btn-primary">
                        <a href="${pageContext.request.contextPath }/goods_list?typeid=${id}" class="btn btn-default">重置</a>
                    </div>
                </div>
            </form>
        </div>
        <br>
        <!-- 商品列表区域 -->
        <div class="col-md-12 product-model-sec">

            <c:forEach items="${p.list}" var="g">
                <div class="product-grid">
                    <a href="${pageContext.request.contextPath }/goods_detail?id=${g.id}">
                        <div class="more-product"><span> </span></div>
                        <div class="product-img b-link-stripe b-animate-go  thickbox">
                            <img src="${pageContext.request.contextPath }/${g.cover}" class="img-responsive" alt="${g.name}" width="240" height="240">
                            <div class="b-wrapper">
                                <h4 class="b-animate b-from-left  b-delay03">
                                    <button href="${pageContext.request.contextPath }/goods_detail?id=${g.id}">查看详情</button>
                                </h4>
                            </div>
                        </div>
                    </a>
                    <div class="product-info simpleCart_shelfItem">
                        <div class="product-info-cust prt_name">
                            <h4>${g.name}</h4>
                            <span class="item_price">¥ ${g.price}</span>
                            <input type="button" class="item_add items" value="加入购物车" onclick="buy(${g.id})">
                            <div class="clearfix"> </div>
                        </div>
                    </div>
                </div>
            </c:forEach>

        </div>

        <%--页数选择--%>
        <jsp:include page="page.jsp">
            <jsp:param name="url" value="${pageContext.request.contextPath }/goods_list"></jsp:param>
            <jsp:param name="param" value="&typeid=${id}&minPrice=${param.minPrice}&maxPrice=${param.maxPrice}&press=${param.press}&sort=${param.sort}"></jsp:param>
        </jsp:include>
        </div>
    </div>
</div>
<!--//products-->



    <!--footer-->
    <jsp:include page="footer.jsp"/>
    <!--//footer-->


</body>
</html>
