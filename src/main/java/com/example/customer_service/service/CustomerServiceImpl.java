package com.example.customer_service.service;

import com.example.customer_service.client.MovieClient;
import com.example.customer_service.dto.CustomerDto;
import com.example.customer_service.dto.GenreUpdateRequest;
import com.example.customer_service.exception.CustomerNotFoundException;
import com.example.customer_service.mapper.EntityDtoMapper;
import com.example.customer_service.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {


    @Autowired
    private MovieClient movieClient;

    @Autowired
    private CustomerRepository repository;


    @Override
    public CustomerDto getCustomer(Integer id) {
        var customer = this.repository.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));
        var movies = this.movieClient.getMovies(customer.getFavoriteGenre());
        return EntityDtoMapper.toDto(customer, movies);

    }

    @Override
    public void updateCustomerGenre(Integer id, GenreUpdateRequest request) {
        var customer = this.repository.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));
        customer.setFavoriteGenre(request.favoriteGenre());
        this.repository.save(customer);
    }
}
