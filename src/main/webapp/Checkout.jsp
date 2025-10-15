<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 6/29/2024
  Time: 10:28 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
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
            <%-- Check out include, fullname, shipping address, total price, payment method and two 2 button save and cancle in a table           --%>
            <form method="post" action="/CheckoutController">
            <table class="table">
                <tr>
                    <td>Full Name:</td>
                    <td><input type="text" name="fullName"></td>
                </tr>
                <tr>
                    <td>Shipping Address:</td>
                    <td><input type="text" name="shippingAddress"></td>
                </tr>
                <tr>
                    <td>Total Price:</td>
                    <td><input type="text" name="totalPrice" value="<%= session.getAttribute("totalPrice") %>"></td>
                </tr>
                <tr>
                    <td>Payment Method:</td>
                    <td>

                            <input type="radio" id="paypal" name="paymentMethod" value="paypal" checked>
                            <label for="paypal">PayPal</label>
                            <input type="radio" id="atm-debit" name="paymentMethod" value="atm-debit">
                            <label for="atm-debit">ATM/Debit</label>
                            <input type="radio" id="visa" name="paymentMethod" value="visa-mastercard">
                            <label for="visa">Visa</label>
                    </td>
                </tr>
                <tr>
                    <td>

                            <input type="submit" name="action" value="Save" class="class="btn btn-primary">

                    </td>
                    <td><a href="ModelList.jsp" class="btn btn-primary">Cancel</a></td>
                </tr>
            </table>
            </form>
        </div>
    </div>
</div>
</body>
</html>
