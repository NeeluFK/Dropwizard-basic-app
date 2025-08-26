package com.example.mydropwizardapp;

import io.dropwizard.core.Configuration;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;

public class SellerConfiguration extends Configuration {

    @NotEmpty // this means that csvfilepath cant be empty
    private String csvFilePath;

    // jsonproperty jackson ko batata hai ki csvfilepath se is field ko lekar yaha java field ki tarah treat krna hai
    @JsonProperty
    public String getCsvFilePath() {
        return csvFilePath;
    }

    @JsonProperty
    public void setCsvFilePath(String csvFilePath) {
        this.csvFilePath = csvFilePath;
    }
}