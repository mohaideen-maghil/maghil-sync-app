package com.example.sync.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

import com.example.sync.config.Conditional;

/**
 * This is a standard request entity for payment gateway API calls.
 * Contains generic fields for a  request regardless of the payment aggregator
 * Any API consumer interacting with the Payment Controller need to pass the request in this format
 */
@Data
@NoArgsConstructor
@Conditional(
        whenPopulated = "capturePaymentIndicator",
        values = {"true"},
        required = {"token"})
public class CardPaymentRequest extends PaymentRequest {

    @NotNull(message = "Location Id is required")
    private String locationId;
    private String orderNumber;
    private String token;
    private Boolean capturePaymentIndicator;
    private String accountNumber;
    private String expiry;
    private String postalCode;
    @NotNull(message = "TenderType is required")
    private TenderType tenderType;
    private String mobileNumber;
    private String email;
    private String terminalNo;
    private boolean needToUpdateOrderStatus = true;
    private String recaptchaToken;
    private boolean isToValidateRecaptchaToken;
    private boolean isToIgnoreValidation;
    private String cvv;
    private String paymentProviderId;
    private String expiryMonth;
    private String expiryYear;
    private String staffId;
    private String authorizationResponse;
    private boolean isToAuthorizationVoid;
    private double authorizedAmount;
    private double amountTendered;
    private String customerName;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String streetCode;
    private String splitId;
    private String customerId;
    private String cardId;
    String paymentToken;
    @Builder
    public CardPaymentRequest(String orderId, BigDecimal totalPaymentAmount,
                              String paymentCurrency, String locationId,
                              String orderNumber, String token,
                              Boolean capturePaymentIndicator,String accountNumber,
                              String expiry,TenderType tenderType,String email, String mobileNumber,
                              String postalCode,
                              String terminalNo,
                              boolean needToUpdateOrderStatus,
                              String recaptchaToken,
                              boolean isToIgnoreValidation,
                              String cvv,
                              String paymentProviderId,
                              String expiryMonth,
                              String expiryYear,
                              String staffId,
                              String authorizationResponse,
                              boolean isToAuthorizationVoid,
                              double authorizedAmount,double amountTendered,
                              String customerName,
                              String addressLine1,
                              String addressLine2,
                              String city,
                              String state,
                              String streetCode,
                              String splitId,
                              String customerId,
                              String cardId,String paymentToken) {
        super(orderId, totalPaymentAmount, paymentCurrency);
        this.locationId = locationId;
        this.orderNumber = orderNumber;
        this.token = token;
        this.capturePaymentIndicator = capturePaymentIndicator;
        this.accountNumber = accountNumber;
        this.expiry = expiry;
        this.tenderType = tenderType;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.postalCode = postalCode;
        this.terminalNo = terminalNo;
        this.needToUpdateOrderStatus = needToUpdateOrderStatus;
        this.recaptchaToken = recaptchaToken;
        this.isToIgnoreValidation = isToIgnoreValidation;
        this.cvv = cvv;
        this.paymentProviderId = paymentProviderId;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.staffId = staffId;
        this.authorizationResponse = authorizationResponse;
        this.isToAuthorizationVoid = isToAuthorizationVoid;
        this.authorizedAmount = authorizedAmount;
        this.amountTendered = amountTendered;
        this.customerName = customerName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.streetCode = streetCode;
        this.splitId = splitId;
        this.customerId = customerId;
        this.cardId = cardId;
        this.paymentToken = paymentToken;
    }
}
