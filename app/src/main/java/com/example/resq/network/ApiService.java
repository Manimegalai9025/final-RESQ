package com.example.resq.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import com.example.resq.model.*;
        import com.google.gson.JsonObject;

/**
 * RESQ - API Service Interface
 * Defines all API endpoints
 */
public interface ApiService {

    /**
     * Register new donor
     */
    @POST("register_donor")
    Call<ApiResponse> registerDonor(@Body JsonObject donorData);

    /**
     * Register new hospital
     */
    @POST("register_hospital")
    Call<ApiResponse> registerHospital(@Body JsonObject hospitalData);

    /**
     * User login
     */
    @POST("login")
    Call<ApiResponse> login(@Body JsonObject credentials);

    /**
     * Check donor eligibility
     */
    @POST("check_eligibility")
    Call<ApiResponse> checkEligibility(@Body JsonObject eligibilityData);

    /**
     * Post blood request (Hospital)
     */
    @POST("post_request")
    Call<ApiResponse> postBloodRequest(@Body JsonObject requestData);

    /**
     * Get matched donors for a request
     */
    @POST("get_matched_donors")
    Call<ApiResponse> getMatchedDonors(@Body JsonObject requestId);

    /**
     * Get all active blood requests
     */
    @GET("get_requests")
    Call<ApiResponse> getBloodRequests();
}