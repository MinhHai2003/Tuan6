<%@ page import="org.example._21054971_nguyenhodangquang_tuan06.models.Product" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 6/22/2024
  Time: 9:37 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <title>Product List</title>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
    <style>
        .a {
            width: 168px;
            height: 200px;
            border: 1px solid black;
            padding: 5px;
            margin: 10px;
            float: left;
            text-align: center;
        }
        .hinh {
            width: 80px;
            height: 100px;
        }
    </style>
</head>
<body>
    <div class="d-flex flex-column vh-100">
        <!-- navbar -->
        <div class="navbar navbar-expand-lg navbar-light bg-light">
            <!-- navbar content -->
            <div class="container-fluid">
                <a class="navbar-brand" href="/ModelList.jsp">Navbar</a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarNav">
                    <ul class="navbar nav">
                        <li class="nav-item">
                            <a class="nav-link active" aria-current="page" href="/ModelList.jsp">Model List</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="/ShoppingCart.jsp">Shopping Cart (<%= session.getAttribute("totalQuantity") %>)</a>
                        </li>
                    </ul>
                </div>
            </div>
        </div>

        <!-- sidebar and content -->
        <div class="d-flex flex-grow-1">
            <!-- sidebar -->
            <div class="bg-light border-right" style="width: 20%;">
                <!-- sidebar content -->
                <div class="list-group list-group-flush">
                    <a href="/ModelList.jsp" class="list-group
                    list-group-item list-group-item-action">Model List</a>
                    <a href="/ShoppingCart.jsp" class="list-group
                    list-group-item list-group-item-action">Shopping Cart (<%= session.getAttribute("totalQuantity") %>)</a>
                </div>
            </div>

            <!-- content -->
            <div class="w-100">
                <!-- content -->
                    <%
                        Object obj = session.getAttribute("ds");
                        List<Product> list = (List<Product>) obj;
                    %>

                <div class="d-flex flex-wrap">
                    <c:if test="${empty ds}">
                        <%
                        // set attribute ds
                        request.setAttribute("ds", list);
                        %>
                    </c:if>

                    <c:forEach items="${ds}" var="sp">
                        <div class="flex-grow-1">
                            <form name="modeLDetail" method="POST" action="/CartController">
                                    ${sp.model} <br/>
                                <img src="${pageContext.request.contextPath}${sp.imgURL}" class="hinh"> <br/>
                                Price: ${sp.price} <br />
                                <input type="text" size="2" value="1" name="quantity"><br>
                                <input type="hidden" name="modeLNo" value="${sp.id}">
                                <input type="hidden" name="price" value="${sp.price}">
                                <input type="hidden" name="description" value="${sp.model}">
                                <input type="hidden" name="action" value="add">
                                 <a href="ProductDetail.jsp?id=${sp.id}">Product Detail</a> <br/>
                                <input type="submit" name="addToCart" value="Add To Cart">
                            </form>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
