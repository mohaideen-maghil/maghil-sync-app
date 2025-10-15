package com.example.sync.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MhOrderDto {

//    private String locationId;
//    private String customerId;
//    private String addressId;
//    private String deviceId;
//    private String staffId;
//    private String fullName;
//    private String altPersonName;
//    private String addressLine1;
//    private String addressLine2;
//    private String addressLine3;
//    private String city;
//    private String state;
//    private String postalCd;
//    private String countryCd;
//    private String email;
//    private String phone;
//    private String comment;
//    private String orderNo;
//    private String orderTypeId;
//    private Integer totalItems;
//    private Double orderTotal;
//    private Date orderDate;
//    private Time orderTime;
//    private String deliveryProviderId;
//    private String deliveryStaffId;
//    private Date deliveryDate;
//    private Time deliveryTime;
//    private Date pickupDate;
//    private Time pickupTime;
//    private Date etaDate;
//    private Time etaTime;
//    private String orderSource;
//    private Integer isServiceChargeRemoved;
//    private Integer isTaxRemoved;
//    private String orderSourceName;
//    private String orderSourceDetail;
//    private Integer statusId;
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
//    private Timestamp statusUpdatedAt;
//    private String ipAddress;
//    private String userAgent;
//    private String sectionId;
//    private String customNote;
//
//
//    private List<MhTestOrderItemsDto> items;

    String orderId;
    String locationId;
    String locationName;
    String branchName;
    Integer sortOrder;
    String locationAddress;
    Double locationLat;
    Double locationLng;
    MhMediaDTO locationMedia;
    String customerId;
    String deviceId;
    String tableId;
    String tableName;
    String sectionId;
    String staffId;
    String fullName;
    String email;
    String phone;
    String totalItems;
    String comment;
    String orderDate;
    String orderTime;
    String orderNo;
    String serverStaffId;
    String orderSourceName;
    String orderSourceNo;
    String orderSource;
    String orderSourceDetail;
    String otp;
    String reservationId;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    BigDecimal refundAmount;

    String orderTypeId;
    String orderTypeGroup;
    double orderTotal;
    double pendingAmount;
    String status;
    String deliveryDate;
    String deliveryTime;
    String pickUpTime;
    String pickUpDate;
    String etaTime;
    String etaDate;
    String address;
    String altPersonName;
    String addressLine1;
    String addressLine2;
    String addressLine3;
    String city;
    String state;
    String postalCd;
    String countryCd;
    String addressId;
    String deliveryStaffId;
    String offerId;
    String orderTotalWithOutTip;
    BigDecimal refundedAmount;
    double discount;
    String discountType;
    String discountReason;
    Boolean isScheduleOrder;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    double couponAmount;

    int guestCount;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    boolean isNewCouponApplied;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    double additionalCharges;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    String offerReason;

    String serviceTax;
    String itemTax;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    int isServiceChargeRemoved;

    int addingNewItems;

    Boolean isCaptured;

    String tip;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    String offerCode;

    Boolean isTransactionCompleted;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    List<String> removedItemId;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    List<String> removedOptionId;

    MhTransactionsDTO paymentStatus;


    List<String> deliveryStaffDetails = new ArrayList<>();
    List<OrderItem> items = new ArrayList<>();
    List<OrderItem> refundedItems = new ArrayList<>();
    List<KotThrottlingItemDetails> kotThrottlingItemDetails = new ArrayList<>();
    List<OrderTotal> totals = new ArrayList<>();
    List<TransactionInfo> transactions = new ArrayList<>();
    List<TransactionInfo> transactionsWithTip = new ArrayList<>();
    TransactionInfo preAuthorizedCard;
    List<KOTResponse> kotItems = new ArrayList<>();
    String serverStaffName;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isAutoAcceptFeatureIsEnabled;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isCashPaymentNotification;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isNewBatch;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isFCMNotification;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isCoupon;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isStatusChanged;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    Boolean isPayNowOrder;
    Boolean isOrderMerged;
    int isTaxRemoved;
    double cpPaymentTipAmount;
    Boolean isOrderCancelled;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    Timestamp statusUpdatedAt;
    Boolean isMasterDevice;
    boolean ignoreCancelOrderPrint;
    boolean orderMovingBackward;
    boolean isNotToSendKHOrderNotification;
    boolean sendQSROrderPrint;
    String tipType;
    Boolean isEventOrder;
    String startEventTime;
    String eventDate;
    String eventSlug;
    String slotTime;
    boolean isNewOrder;
    String customNote;
    @JsonProperty("isQSROrder")
    Boolean isQSROrder;
    @JsonProperty("isKioskOrder")
    Boolean isKioskOrder;
    String splitId;
    String paymentType;
    OfflinePaymentRequest offlinePaymentRequest;
    CardPaymentRequest cardPaymentRequest;
    DiscountRequest discountRequest;
    RestaurantInfo restaurantInfo;

    // amount to be refunded
    boolean toRefund;
    String kotNo;
    Boolean isOfflineKot;

    String forceCheckOutReason;
    String localOrderTime;

    Boolean isSalesOrder;
    String refundReason;
    @JsonProperty("isCompOff")
    Boolean isCompOff;
    String refundMode;
    List<TransactionInfo> refundTransactions = new ArrayList<>();
}

