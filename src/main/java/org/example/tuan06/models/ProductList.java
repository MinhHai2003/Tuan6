package org.example._21054971_nguyenhodangquang_tuan06.models;

import java.util.ArrayList;
import java.util.List;

public class ProductList {
    private static final List<Product> ds = new ArrayList<Product>();

    static {
        initData();
    }
    public static List<Product> queryProducts() {
        return ds;
    }
    public static Product queryProduct(String id) {
        for (Product sp : ds) {
            if (sp.getId().equals(id)) {
                return sp;
            }
        }
        return null;
    }
    private static void initData() {
        Product sp = new Product();

        sp.setId("PRO01");
        sp.setDescription("");
        sp.setPrice(99000);
        sp.setModel("Nokia Lumia");
        sp.setQuantity(10);
        sp.setImgURL("/images/dt1.png");
        ds.add(sp);


        sp = new Product();
        sp.setId("PRO02");
        sp.setDescription("");
        sp.setPrice(48000);
        sp.setModel("BlackBerry Passport");
        sp.setQuantity(10);
        sp.setImgURL("/images/dt2.png");
        ds.add(sp);

        sp = new Product();
        sp.setId("PRO03");
        sp.setDescription("");
        sp.setPrice(52000);
        sp.setModel("Sony Xperia Z5");
        sp.setQuantity(10);
        sp.setImgURL("/images/dt3.png");
        ds.add(sp);

        sp = new Product();
        sp.setId("PRO04");
        sp.setDescription("");
        sp.setPrice(83000);
        sp.setModel("HTC One M9");
        sp.setQuantity(10);
        sp.setImgURL("/images/dt4.png");
        ds.add(sp);

        sp = new Product();
        sp.setId("PRO05");
        sp.setDescription(""); sp.setPrice(71000);
        sp.setQuantity(10);
        sp.setModel("Samsung Galaxy Note 5");
        sp.setImgURL("/images/dt5.png");
        ds.add(sp);

    }
}
