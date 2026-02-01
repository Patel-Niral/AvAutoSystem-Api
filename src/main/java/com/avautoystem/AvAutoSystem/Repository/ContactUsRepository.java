package com.avautoystem.AvAutoSystem.Repository;

import com.avautoystem.AvAutoSystem.Dto.ContactUsDto;
import com.avautoystem.AvAutoSystem.Entity.ContactUsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactUsRepository extends JpaRepository<ContactUsEntity, Long> {

}
