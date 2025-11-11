package com.demo.assignment.model;

public class ProductStat extends Product{
    private Double totalRevenue;
    private Integer amountSell;

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Integer getAmountSell() {
        return amountSell;
    }

    public void setAmountSell(Integer amountSell) {
        this.amountSell = amountSell;
    }
}
