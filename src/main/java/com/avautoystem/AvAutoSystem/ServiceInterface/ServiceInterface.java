package com.avautoystem.AvAutoSystem.ServiceInterface;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import org.springframework.http.ResponseEntity;

public interface ServiceInterface {
    ResponseEntity<?> contactUs(ContactUsDto contactUsDto);
}
