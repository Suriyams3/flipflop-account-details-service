package com.example.flipflop.account.details.service.repository;

import com.example.flipflop.account.details.service.entity.ProfileDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileDetailsRepository extends JpaRepository<ProfileDetails, String> {
}