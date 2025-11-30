package com.domain.demoapi.controller;

import com.domain.demoapi.entity.User;
import com.domain.demoapi.model.AddressResponse;
import com.domain.demoapi.model.CreateAddressRequest;
import com.domain.demoapi.model.UpdateAddressRequest;
import com.domain.demoapi.model.WebResponse;
import com.domain.demoapi.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping(
            path = "/api/contacts/{contactId}/addresses",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE

    )
    public WebResponse<AddressResponse> create(User user, @RequestBody CreateAddressRequest request, @PathVariable("contactId") String contactId){
        request.setContactId(contactId);
        AddressResponse addressReponse = addressService.create(user, request);
        return WebResponse.<AddressResponse>builder().data(addressReponse).build();

    }

    @GetMapping(
            path = "/api/contacts/{contactId}/addresses/{addressId}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<AddressResponse> get(User user,
                                            @PathVariable("contactId") String contactId,
                                            @PathVariable("addressId") String addressId){
        AddressResponse addressResponse = addressService.get(user, contactId, addressId);
        return WebResponse.<AddressResponse>builder().data(addressResponse).build();
    }

    @PutMapping(
            path = "/api/contacts/{contactId}/addresses/{addressId}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE

    )
    public WebResponse<AddressResponse> update(User user,
                                               @RequestBody UpdateAddressRequest request,
                                               @PathVariable("contactId") String contactId,
                                               @PathVariable("addressId") String addressId){
        request.setContactId(contactId);
        request.setAddressId(addressId);
        AddressResponse addressReponse = addressService.update(user, request);
        return WebResponse.<AddressResponse>builder().data(addressReponse).build();

    }

    @DeleteMapping(
            path = "/api/contacts/{contactId}/addresses/{addressId}",
            produces = MediaType.APPLICATION_JSON_VALUE

    )
    public WebResponse<String> remove(User user,
                                      @PathVariable("contactId") String contactId,
                                      @PathVariable("addressId") String addressId){
        addressService.remove(user, contactId, addressId);
        return WebResponse.<String>builder().data("OK").build();

    }

    @GetMapping(
            path = "/api/contacts/{contactId}/addresses/",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<AddressResponse>> list(User user,
                                                   @PathVariable("contactId") String contactId){
        List<AddressResponse> addressResponses = addressService.list(user, contactId);
        return WebResponse.<List<AddressResponse>>builder().data(addressResponses).build();

    }



}
