package com.example.mydropwizardapp;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;

public class Seller {

    private String seller_ID;

    @NotEmpty
    private String name;

    @NotEmpty
    private String city;

    @NotEmpty
    private String state;

    @NotEmpty
    private String phone;

    public Seller() {
    }

    public Seller(String seller_ID, String name, String city, String state, String phone) {
        this.seller_ID = seller_ID;
        this.name = name;
        this.city = city;
        this.state = state;
        this.phone = phone;
    }

    @JsonProperty
    public String getSeller_ID() {
        return seller_ID;
    }

    @JsonProperty
    public void setSeller_ID(String seller_ID) {
        this.seller_ID = seller_ID;
    }

    @JsonProperty
    public String getName() {
        return name;
    }

    @JsonProperty
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty
    public String getCity() {
        return city;
    }

    @JsonProperty
    public void setCity(String city) {
        this.city = city;
    }

    @JsonProperty
    public String getState() {
        return state;
    }

    @JsonProperty
    public void setState(String state) {
        this.state = state;
    }

    @JsonProperty
    public String getPhone() {
        return phone;
    }

    @JsonProperty
    public void setPhone(String phone) {
        this.phone = phone;
    }
}