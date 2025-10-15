package org.example._21054971_nguyenhodangquang_tuan06.models;

public enum PaymentMethod {
    PAYPAL("paypol"), ATM_DEBIT("atm-debit"), VISA_MASTER_CARD("visa-masterecard");
    private String paymentMethod;

    PaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
}
