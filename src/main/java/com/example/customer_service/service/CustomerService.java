package com.example.customer_service.service;

import com.example.customer_service.dto.CustomerDto;
import com.example.customer_service.dto.GenreUpdateRequest;

public interface CustomerService {

    CustomerDto getCustomer(Integer id);

    void updateCustomerGenre(Integer id, GenreUpdateRequest request);
}
