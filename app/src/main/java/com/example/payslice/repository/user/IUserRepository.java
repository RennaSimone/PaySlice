package com.example.payslice.repository.user;

import androidx.lifecycle.MutableLiveData;

import com.example.payslice.model.User;

import com.example.payslice.model.Result;

public interface IUserRepository {
        MutableLiveData<Result> getUser(String email, String password, boolean isUserRegistered);
        MutableLiveData<Result> getGoogleUser(String idToken);
        MutableLiveData<Result> getUserPreferences(String idToken);
        MutableLiveData<Result> logout();
        User getLoggedUser();
        void signUp(String email, String password);
        void signIn(String email, String password);
        void signInWithGoogle(String token);

    }

