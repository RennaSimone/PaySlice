package com.example.payslice.util;

import android.app.Application;

import com.example.payslice.repository.user.IUserRepository;
import com.example.payslice.repository.user.UserRepository;
import com.example.payslice.source.user.BaseUserAuthenticationRemoteDataSource;
import com.example.payslice.source.user.BaseUserDataRemoteDataSource;
import com.example.payslice.source.user.UserAuthenticationFirebaseDataSource;
import com.example.payslice.source.user.UserFirebaseDataSource;

public class ServiceLocator {

    private static volatile ServiceLocator INSTANCE = null;

    private ServiceLocator() {}

    // Metodo per ottenere l'istanza del ServiceLocator
    public static ServiceLocator getInstance() {
        if (INSTANCE == null) {
            synchronized (ServiceLocator.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ServiceLocator();
                }
            }
        }
        return INSTANCE;
    }

    public IUserRepository getUserRepository(Application application) {
        SharedPreferencesUtils sharedPreferencesUtil = new SharedPreferencesUtils(application);

        BaseUserAuthenticationRemoteDataSource userRemoteAuthenticationDataSource =
                new UserAuthenticationFirebaseDataSource();

        BaseUserDataRemoteDataSource userDataRemoteDataSource =
                new UserFirebaseDataSource(sharedPreferencesUtil);

        return new UserRepository(userRemoteAuthenticationDataSource,
                userDataRemoteDataSource);
    }
}

