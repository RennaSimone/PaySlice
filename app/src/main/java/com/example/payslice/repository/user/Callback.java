package com.example.payslice.repository.user;

public interface Callback<T> {
    void onComplete(T result);
}
