package com.nit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entities.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {

}
