package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Pet savePet(Pet pet, Long ownerId) {
        Customer customer = customerRepository.findById(ownerId).orElse(null);
        pet.setCustomer(customer);
        pet = petRepository.save(pet);

        if (customer != null) {
            if (customer.getPets() == null) {
                customer.setPets(new ArrayList<>());
            }
            customer.getPets().add(pet);
            customerRepository.save(customer);
        }
        return pet;
    }

    public Pet getPetById(Long id) {
        return petRepository.findById(id).orElse(null);
    }

    public List<Pet> getPetsByCustomerId(Long customerId) {
        return petRepository.findAllByCustomerId(customerId);
    }
}
