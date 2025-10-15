<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 6/22/2024
  Time: 9:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<jsp:useBean id="cart" scope="session" class="org.example._21054971_nguyenhodangquang_tuan06.models.CartBean" />
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <title>Shopping Cart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">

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
            <table width="100%" border="1">
                <tr bgcolor="#CCCCCC">
                    <td>Model Description</td> <td>Quantity</td>
                    <td>Unit Price</td> <td>Total</td>
                </tr>

                <c:if test="${cart.lineItemCount==0}">
                    <tr>
                        <td colspan="4">Cart is currently empty -<br/>
                    </tr>
                </c:if>
                <c:forEach var="cartItem" items="${cart.cartItems}" varStatus="counter">
                    <form name="item" method="POST" action="/CartController">
                        <tr>
                            <td>
                                    <c:out value="${cartItem.strPartNumber}" /></b> <br/>
                                <c:out value="${cartItem.strModelDescription}" />
                            </td>
                            <td>
                                <input type="hidden" name="itemIndex" value='<c:out value="${counter.count}"/>'>
                                <input type='text' name="quantity" value='<c:out value="${cartItem.iQuantity}"/>' size='2'>
                                <input type="submit" name="action" value="Update">
                                <input type="submit" name="action" value="Delete">
                            </td>
                            <td>$<c:out value="${cartItem.dblUnitCost}" /></td>
                            <td>$<c:out value="${cartItem.dblTotalcost}" /></td>
                        </tr>
                    </form>
                </c:forEach>
                <tr>
                    <td colspan="2"></td>
                    <td></td>
                    <td>Subtotal: $<c:out value="${cart.orderTotal}" /></td>
                </tr>
                <%
                    session.setAttribute("totalPrice", cart.getOrderTotal());
                %>
                <tr>
<%--                    checkout and continue shopping, align under subtotal, and they are button--%>
                    <td colspan="2"></td>
                    <td><a href="/Checkout.jsp" class="btn btn-primary">Checkout</a></td>
                    <td><a href="/ModelList.jsp" class="btn btn-primary">Continue shopping</a></td>
                </tr>
            </table>
        </div>
    </div>
</div>

</body>
</html>

