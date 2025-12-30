package com.avautoystem.AvAutoSystem.ServiceImplementation;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import com.avautoystem.AvAutoSystem.Entity.ContactUsEntity;
import com.avautoystem.AvAutoSystem.Repository.ContactUsRepository;
import com.avautoystem.AvAutoSystem.ServiceInterface.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ServiceImplementation implements ServiceInterface {

    private final ContactUsEntity contactUsEntity;

    private  final ContactUsRepository contactUsRepository;

    @Autowired
    private JavaMailSender mailSender;

    public ServiceImplementation(ContactUsEntity contactUsEntity, ContactUsRepository contactUsRepository) {
        this.contactUsEntity = contactUsEntity;
        this.contactUsRepository = contactUsRepository;
    }

    @Override
    public ResponseEntity<?> contactUs(ContactUsDto contactUsDto) {
        try {
            contactUsEntity.setUsername(contactUsDto.getFull_name());
            contactUsEntity.setEmail(contactUsDto.getEmail());
            contactUsEntity.setPhone_number(contactUsDto.getPhone_number());
            contactUsEntity.setOrganization_name(contactUsDto.getOrganization_name());
            contactUsEntity.setService_asked(contactUsDto.getService_asked());
            contactUsEntity.setProject_details(contactUsDto.getProject_details());

            contactUsRepository.save(contactUsEntity);

            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Mail Recieved");
        } catch (Exception e) {
            System.out.println("❌ Exception in contactUs service implementation : \n ❌" + e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
        }
    }

}
