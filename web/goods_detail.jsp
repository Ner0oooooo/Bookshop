<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<!DOCTYPE html>
<html>
<head>
	<title>商品详情</title>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
	<link type="text/css" rel="stylesheet" href="css/bootstrap.css">
	<link type="text/css" rel="stylesheet" href="css/style.css">
	<link type="text/css" rel="stylesheet" href="css/flexslider.css">
	<link rel="shortcut icon" href="https://pic1.imgdb.cn/item/635d4e7f16f2c2beb1394e9a.png">
	<script type="text/javascript" src="js/jquery.min.js"></script>
	<script type="text/javascript" src="js/jquery.flexslider.js"></script>
	<script type="text/javascript" src="js/bootstrap.min.js"></script>
	<script type="text/javascript" src="layer/layer.js"></script>
	<script type="text/javascript" src="js/cart.js"></script>
	<script>
		$(function() {
		  $('.flexslider').flexslider({
			animation: "slide",
			controlNav: "thumbnails"
		  });
		});
	</script>
</head>
<body>
	 

	<!--header-->
    <jsp:include page="/header.jsp"/>
	<!--//header-->

	
	<!--//single-page-->
	<div class="single">
		<div class="container">
			<div class="single-grids">				
				<div class="col-md-4 single-grid">		
					<div class="flexslider">
						
						<ul class="slides">
							<li data-thumb="${pageContext.request.contextPath }${g.cover}">
								<div class="thumb-image"> <img src="${pageContext.request.contextPath }${g.cover}" data-imagezoom="true" class="img-responsive"> </div>
							</li>
							<li data-thumb="${pageContext.request.contextPath }${g.image1}">
								 <div class="thumb-image"> <img src="${pageContext.request.contextPath }${g.image1}" data-imagezoom="true" class="img-responsive"> </div>
							</li>
							<li data-thumb="${pageContext.request.contextPath }${g.image2}">
							   <div class="thumb-image"> <img src="${pageContext.request.contextPath }${g.image2}" data-imagezoom="true" class="img-responsive"> </div>
							</li> 
						</ul>
					</div>
				</div>	
				<div class="col-md-4 single-grid simpleCart_shelfItem" style="width: 50%">
					<h3>${g.name}</h3>
					<div class="tag"> <p>作者 : ${g.author}</p> </div>
					<div class="tag"> <p>出版社 : ${g.press}</p> </div>
					<div class="tag"> <p>ISBN : ${g.isbn}</p> </div>
					<div class="tag">
						<p>分类 : <a href="${pageContext.request.contextPath }/goods_list?typeid=${g.type.id}">${g.type.name}</a></p>
					</div>
					<p>介绍 : &nbsp;&nbsp;&nbsp;${g.intro}</p>
					<div class="galry">
						<div class="prices">
							<h5 class="item_price">¥ ${g.price}</h5>
						</div>
						<div class="clearfix"></div>
					</div>
					<div class="btn_form">
						<a href="javascript:;" class="add-cart item_add" onclick="buy(${g.id})">加入购物车</a>
					</div>
				</div>
				<div class="col-md-4 single-grid1">
					<!-- <h2>商品分类</h2> -->
					<ul>
                        <li><a  href="${pageContext.request.contextPath }/goods_list">全部系列</a></li>

                        <c:forEach items="${typeList}" var="t">
                            <li><a href="${pageContext.request.contextPath }/goods_list?typeid=${t.id}">${t.name}</a></li>
                        </c:forEach>
					</ul>
				</div>
				<div class="clearfix"> </div>
			</div>
		</div>
	</div>
	
	<!--用户评价-->	
	<div class="container">
		<div class="row">
			<div class="col-md-12">
				<h3>用户评价 (${commentCount})</h3>
				
				<!-- 评价列表 -->
				<div class="comments-list">
					<c:forEach items="${comments}" var="comment">
						<div class="comment-item">
							<div class="comment-header">
								<span class="comment-username">${comment.user.username}</span>
								<span class="comment-rating">
									<c:forEach begin="1" end="${comment.rating}">
										<span class="glyphicon glyphicon-star"></span>
									</c:forEach>
									<c:forEach begin="${comment.rating + 1}" end="5">
										<span class="glyphicon glyphicon-star-empty"></span>
									</c:forEach>
								</span>
								<span class="comment-time">${comment.createTime}</span>
							</div>
							<div class="comment-content">
								${comment.content}
							</div>
						</div>
						<hr>
					</c:forEach>
					
					<!-- 评价表单 -->
					<c:if test="${not empty sessionScope.user}">
						<h4>发表评价</h4>
						<form action="${pageContext.request.contextPath}/comment/submit" method="post">
							<input type="hidden" name="goodsId" value="${g.id}">
							
							<div class="form-group">
								<label>评分：</label>
								<div class="rating">
									<input type="radio" name="rating" value="5" checked> 5星
									<input type="radio" name="rating" value="4"> 4星
									<input type="radio" name="rating" value="3"> 3星
									<input type="radio" name="rating" value="2"> 2星
									<input type="radio" name="rating" value="1"> 1星
								</div>
							</div>
							
							<div class="form-group">
								<label>评价内容：</label>
								<textarea name="content" rows="5" class="form-control" required></textarea>
							</div>
							
							<button type="submit" class="btn btn-primary">提交评价</button>
						</form>
					</c:if>
					
					<c:if test="${empty sessionScope.user}">
						<p>请<a href="${pageContext.request.contextPath}/user_login.jsp">登录</a>后发表评价</p>
					</c:if>
				</div>
			</div>
		</div>
	</div>
	<br>
	<!--//用户评价-->	
	
	<!--footer-->
    <jsp:include page="/footer.jsp"/>
	<!--//footer-->


</body>
</html>