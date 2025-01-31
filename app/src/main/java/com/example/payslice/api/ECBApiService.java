package com.example.payslice.api;

import retrofit2.Call;
import retrofit2.http.GET;
import com.example.payslice.model.ExchangeRates;

public interface ECBApiService {
    @GET("stats/eurofxref/eurofxref-daily.xml")
    Call<ExchangeRates> getExchangeRates();
}
