package com.appsoft1.project.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.appsoft1.project.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}
