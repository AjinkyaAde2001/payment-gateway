package com.razorpay.merchant.service;

import com.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.razorpay.merchant.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
}
