package com.example.payslice.source.user;

import android.util.Log;

import androidx.annotation.NonNull;

import com.example.payslice.model.User;
import com.example.payslice.util.SharedPreferencesUtils;

import java.util.Set;


/**
 * Class that gets the user information using Firebase Realtime Database.
 */
public class UserFirebaseDataSource extends BaseUserDataRemoteDataSource {


    public UserFirebaseDataSource(SharedPreferencesUtils sharedPreferencesUtil) {
        super();
    }

    @Override
    public void saveUserData(User user) {

    }

    @Override
    public void getUserFavoriteNews(String idToken) {

    }

    @Override
    public void getUserPreferences(String idToken) {

    }

    @Override
    public void saveUserPreferences(String favoriteCountry, Set<String> favoriteTopics, String idToken) {

    }
}