package com.avautoystem.AvAutoSystem.Controller;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import com.avautoystem.AvAutoSystem.ServiceInterface.ServiceInterface;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/avautosystem/v1")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class contactUsController {

    private final Logger LOGGER = LogManager.getLogger();


    private final ServiceInterface serviceInterface;

    public contactUsController(ServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @PostMapping("/public/contactus")
    public ResponseEntity<?> ContactUs(@RequestBody ContactUsDto contactUsDto){
        LOGGER.printf(Level.INFO,"Contact us,  Controller Beginining");

        ResponseEntity<?> response = serviceInterface.contactUs(contactUsDto);

        LOGGER.printf(Level.INFO,"Contact us,  Controller End");

        return  response;
    }
}
