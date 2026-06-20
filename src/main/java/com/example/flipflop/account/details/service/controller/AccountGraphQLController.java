package com.example.flipflop.account.details.service.controller;


import com.example.flipflop.account.details.service.entity.ProfileDetails;
import com.example.flipflop.account.details.service.repository.ProfileDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class AccountGraphQLController {

    @Autowired
    private ProfileDetailsRepository profileRepository;

    @QueryMapping
    public ProfileDetails getCustomerProfile(@Argument String accountNumber) {
        return profileRepository.findById(accountNumber).orElse(null);
    }
}