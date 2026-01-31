package org.pushapp;

import org.pushapp.provider.AppProvider;
import org.pushapp.provider.AppProviderImpl;

public class AppSystem {

    private static AppSystem instance;
    private AppProvider provider;

    public static AppSystem getInstance() {
        if (instance == null) {
            instance = new AppSystem();
        }
        return instance;
    }

    private AppSystem() {
        provider = new AppProviderImpl(

        );
    }

}
