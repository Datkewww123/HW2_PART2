package com.example.phobertsentimentapp;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/predict")
    Call<SentimentResponse> getSentiment(@Body SentimentRequest request);
}