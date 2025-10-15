package org.example._21054971_nguyenhodangquang_tuan06.models;

import jakarta.persistence.*;

import java.util.Objects;

@Entity(name = "Orders")
public class Order {
    @Id @Column(name = "payment_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int paymentId;
    @Column(name = "full_name")
    private String fullName;
    @Column(name = "shipping_address")
    private String shippingAddress;
    @Column(columnDefinition = "varchar(255)", name = "payment_method")
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    private double total;

    public Order() {
    }

    public Order(String fullName, String shippingAddress, double total, PaymentMethod paymentMethod) {
        this.fullName = fullName;
        this.shippingAddress = shippingAddress;
        this.total = total;
        this.paymentMethod = paymentMethod;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(paymentId, order.paymentId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(paymentId);
    }

    @Override
    public String toString() {
        return "Order{" +
                "paymentId='" + paymentId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                ", paymentMethod=" + paymentMethod +
                ", total=" + total +
                '}';
    }
}
