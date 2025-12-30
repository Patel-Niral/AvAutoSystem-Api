package com.avautoystem.AvAutoSystem.Controller;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import com.avautoystem.AvAutoSystem.ServiceInterface.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/avautosystem/v1")
@CrossOrigin(origins = "https://localhost:4200", allowCredentials = "true")
public class contactUsController {

    @Autowired
    private final ServiceInterface serviceInterface;

    public contactUsController(ServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @PostMapping("/public/register")
    public ResponseEntity<?> contactUs(@RequestBody ContactUsDto contactUsDto){
        return serviceInterface.contactUs(contactUsDto);
    }
}
