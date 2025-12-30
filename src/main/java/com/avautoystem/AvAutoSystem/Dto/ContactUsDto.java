package com.avautoystem.AvAutoSystem.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class ContactUsDto {
    String full_name;
    String email;
    String phone_number;
    String organization_name;
    String service_asked;
    String project_details;
}
