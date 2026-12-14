package com.google.android.libraries.navigation;

import android.app.Application;
import android.app.Notification;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NotificationContentProviderBase implements NotificationContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f5644a;

    public NotificationContentProviderBase(Application application) {
        try {
            this.f5644a = application;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.NotificationContentProvider
    public abstract Notification getNotification();

    public void updateNotification() {
        try {
            NavigationApi.getForegroundServiceManager(this.f5644a).updateNotification();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
