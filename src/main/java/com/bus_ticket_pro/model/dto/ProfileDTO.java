package com.bus_ticket_pro.model.dto;

import lombok.Data;

@Data
public class ProfileDTO {
    private String fullName;
    private String phone;
    private String email;
    private String address;
}