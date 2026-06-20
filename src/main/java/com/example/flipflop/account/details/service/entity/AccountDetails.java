package com.example.flipflop.account.details.service.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "account_details")
public class AccountDetails {

    @Id
    @Column(name = "account_number")
    private String accountNumber;

    @Column(name = "account_balance", nullable = false)
    private BigDecimal accountBalance;

    @Column(name = "account_open_date", nullable = false)
    private LocalDate accountOpenDate;

    @Column(name = "debit_card_number")
    private String debitCardNumber;

    @Column(name = "debit_card_expiry_date")
    private LocalDate debitCardExpiryDate;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_number")
    private ProfileDetails profileDetails;

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public BigDecimal getAccountBalance() { return accountBalance; }
    public void setAccountBalance(BigDecimal accountBalance) { this.accountBalance = accountBalance; }
    public LocalDate getAccountOpenDate() { return accountOpenDate; }
    public void setAccountOpenDate(LocalDate accountOpenDate) { this.accountOpenDate = accountOpenDate; }
    public String getDebitCardNumber() { return debitCardNumber; }
    public void setDebitCardNumber(String debitCardNumber) { this.debitCardNumber = debitCardNumber; }
    public LocalDate getDebitCardExpiryDate() { return debitCardExpiryDate; }
    public void setDebitCardExpiryDate(LocalDate debitCardExpiryDate) { this.debitCardExpiryDate = debitCardExpiryDate; }
    public void setProfileDetails(ProfileDetails profileDetails) { this.profileDetails = profileDetails; }
}
