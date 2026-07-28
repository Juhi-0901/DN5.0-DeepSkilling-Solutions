package com.cognizant.springlearn.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Country {

    @NotBlank(message = "code is required")
    @Size(min = 2, max = 2, message = "code must be 2 chars")
    private String code;

    @NotBlank(message = "name is required")
    @Size(min = 2, max = 60, message = "name must be 2-60 chars")
    private String name;

    public Country() {}
    public Country(String code, String name) { this.code = code; this.name = name; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
}
