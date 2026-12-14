package net.easyconn.carman.common.httpapi.response;

/* JADX INFO: loaded from: classes7.dex */
public class Product {
    private String category;
    private String product_discount;
    private String product_id;
    private String product_name;
    private String product_original_price;
    private String product_price;
    private int trial_days;

    public String getCategory() {
        return this.category;
    }

    public String getProduct_discount() {
        return this.product_discount;
    }

    public String getProduct_id() {
        return this.product_id;
    }

    public String getProduct_name() {
        return this.product_name;
    }

    public String getProduct_original_price() {
        return this.product_original_price;
    }

    public String getProduct_price() {
        return this.product_price;
    }

    public int getTrial_days() {
        return this.trial_days;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setProduct_discount(String str) {
        this.product_discount = str;
    }

    public void setProduct_id(String str) {
        this.product_id = str;
    }

    public void setProduct_name(String str) {
        this.product_name = str;
    }

    public void setProduct_original_price(String str) {
        this.product_original_price = str;
    }

    public void setProduct_price(String str) {
        this.product_price = str;
    }

    public void setTrial_days(int i7) {
        this.trial_days = i7;
    }
}
