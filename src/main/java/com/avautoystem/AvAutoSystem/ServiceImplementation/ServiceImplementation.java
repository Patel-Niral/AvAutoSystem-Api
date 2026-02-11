package com.avautoystem.AvAutoSystem.ServiceImplementation;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import com.avautoystem.AvAutoSystem.Entity.ContactUsEntity;
import com.avautoystem.AvAutoSystem.MailService.GmailSenderService;
import com.avautoystem.AvAutoSystem.Repository.ContactUsRepository;
import com.avautoystem.AvAutoSystem.ServiceInterface.ServiceInterface;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ServiceImplementation implements ServiceInterface {

    private final Logger LOGGER = LogManager.getLogger();

    @Autowired
    private ContactUsRepository contactUsRepository;

    @Autowired
    private GmailSenderService mailSender;

    @Override
    public ResponseEntity<?> ContactUs(ContactUsDto contactUsDto) {
        LOGGER.printf(Level.INFO,"Contact us, Service Beginning");

        try {
            // create a new entity instance
            ContactUsEntity contactUsEntity = new ContactUsEntity();
            contactUsEntity.setUsername(contactUsDto.getFull_name());
            contactUsEntity.setEmail(contactUsDto.getEmail());
            contactUsEntity.setPhone_number(contactUsDto.getPhone_number());
            contactUsEntity.setOrganization_name(contactUsDto.getOrganization_name());
            contactUsEntity.setService_asked(contactUsDto.getService_asked());
            contactUsEntity.setProject_details(contactUsDto.getProject_details());

//            mailSender.SendMail(contactUsDto);
//            // save to DB
//            contactUsRepository.save(contactUsEntity);

            long t1 = System.currentTimeMillis();
            contactUsRepository.save(contactUsEntity);
            LOGGER.info("🕐 DB insert took {} ms", System.currentTimeMillis() - t1);


            long t2 = System.currentTimeMillis();
            mailSender.SendMail(contactUsDto);
            LOGGER.info(" 🕐 Mail took {} ms", System.currentTimeMillis() - t2);


            LOGGER.printf(Level.INFO,"Contact us, Service Ending");
            return ResponseEntity.ok("Mail Received");
        } catch (Exception e) {
            System.out.println("❌ Exception in contactUs service implementation : \n ❌" + e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
        }
    }
}
