package com.malak.ebankingbackend.repositories;

import com.malak.ebankingbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerReposetory extends JpaRepository<Customer,Long> {

}
