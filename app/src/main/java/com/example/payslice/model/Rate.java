package com.example.payslice.model;

import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Root;

@Root(name = "Cube", strict = false)
public class Rate {
    @Attribute(name = "currency", required = false)
    private String currency;

    @Attribute(name = "rate", required = false)
    private float rate;

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRate() {
        return (double) rate;    }

    public void setRate(float rate) {
        this.rate = rate;
    }
}
