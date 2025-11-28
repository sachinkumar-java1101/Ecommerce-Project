package com.nit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entities.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long>{

}
