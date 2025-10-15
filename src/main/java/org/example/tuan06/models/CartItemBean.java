package org.example._21054971_nguyenhodangquang_tuan06.models;

public class CartItemBean {
    private String strPartNumber;
    private String strModelDescription;
    private double dblUnitCost;
    private int iQuantity;
    private double dblTotalcost;

    public CartItemBean() {
    }

    public CartItemBean(String strPartNumber, String strModelDescription, double dblUnitCost, int iQuantity, double dblTotalcost) {
        this.strPartNumber = strPartNumber;
        this.strModelDescription = strModelDescription;
        this.dblUnitCost = dblUnitCost;
        this.iQuantity = iQuantity;
        this.dblTotalcost = dblTotalcost;
    }

    public String getStrPartNumber() {
        return strPartNumber;
    }

    public void setStrPartNumber(String strPartNumber) {
        this.strPartNumber = strPartNumber;
    }

    public String getStrModelDescription() {
        return strModelDescription;
    }

    public void setStrModelDescription(String strModelDescription) {
        this.strModelDescription = strModelDescription;
    }

    public double getDblUnitCost() {
        return dblUnitCost;
    }

    public void setDblUnitCost(double dblUnitCost) {
        this.dblUnitCost = dblUnitCost;
    }

    public int getiQuantity() {
        return iQuantity;
    }

    public void setiQuantity(int iQuantity) {
        this.iQuantity = iQuantity;
    }

    public double getDblTotalcost() {
        return dblTotalcost;
    }

    public void setDblTotalcost(double dblTotalcost) {
        this.dblTotalcost = dblTotalcost;
    }
}
