package com.domain.demoapi.service;

import com.domain.demoapi.entity.Address;
import com.domain.demoapi.entity.Contact;
import com.domain.demoapi.entity.User;
import com.domain.demoapi.model.AddressResponse;
import com.domain.demoapi.model.CreateAddressRequest;
import com.domain.demoapi.model.UpdateAddressRequest;
import com.domain.demoapi.repository.AddressRepository;
import com.domain.demoapi.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AddressService {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public AddressResponse create(User user, CreateAddressRequest request){
        validationService.validate(request);

        Contact contact = contactRepository.findFirstByUserAndId(user, request.getContactId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "contact is not found"));
        Address address = new Address();
        address.setContact(contact);
        address.setId(UUID.randomUUID().toString());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setProvince(request.getProvince());
        address.setCountry(request.getCountry());
        address.setPostalCode(request.getPostalCode());

        addressRepository.save(address);

        return toAdressReponse(address);
    }

    private AddressResponse toAdressReponse(Address adress) {
        return AddressResponse.builder()
                .id(adress.getId())
                .street(adress.getStreet())
                .city(adress.getCity())
                .province(adress.getProvince())
                .country(adress.getCountry())
                .postalCode(adress.getPostalCode())
                .build();
    }

    @Transactional(readOnly = true)
    public AddressResponse get (User user, String contactId, String addressId) {
        Contact contact = contactRepository.findFirstByUserAndId(user, contactId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "contact is not found"));

        Address address = addressRepository.findFirstByContactAndId(contact, addressId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "address is not found"));

        return toAdressReponse(address);
    }

    @Transactional
    public AddressResponse update (User user, UpdateAddressRequest request){
        validationService.validate(request);
        Contact contact = contactRepository.findFirstByUserAndId(user, request.getContactId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "contact is not found"));

        Address address = addressRepository.findFirstByContactAndId(contact, request.getAddressId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "address is not found"));

        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setProvince(request.getProvince());
        address.setCountry(request.getCountry());
        address.setPostalCode(request.getPostalCode());
        addressRepository.save(address);

        return toAdressReponse(address);
    }

    @Transactional
    public void remove(User user, String contactId, String addressId) {
        Contact contact = contactRepository.findFirstByUserAndId(user, contactId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "contact is not found"));

        Address address = addressRepository.findFirstByContactAndId(contact, addressId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "address is not found"));

        addressRepository.delete(address);
    }

    @Transactional(readOnly = true)
    public List<AddressResponse> list(User user, String contactId) {
        Contact contact = contactRepository.findFirstByUserAndId(user, contactId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "contact is not found"));

        List<Address> addresses = addressRepository.findAllByContact(contact);
        return addresses.stream().map(address -> toAdressReponse(address)).collect(Collectors.toList());

    }
}
