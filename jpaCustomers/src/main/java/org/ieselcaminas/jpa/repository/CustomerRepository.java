package org.ieselcaminas.jpa.repository;

import org.ieselcaminas.jpa.entity.Customer;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CustomerRepository extends CrudRepository<Customer, Long> {


    List<Customer> findByFirstName(String firstName);
    Customer findFirstCustomerByFirstName(String firstName);

    Iterable<Object> findCustomersByFirstName(String pepe);
}


