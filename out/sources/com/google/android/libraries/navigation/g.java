package com.google.android.libraries.navigation;

import android.app.Notification;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.vc.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final NotificationContentProvider f6012a;

    public g(NotificationContentProvider notificationContentProvider) {
        this.f6012a = notificationContentProvider;
    }

    @Override // com.google.android.libraries.navigation.internal.vc.h
    public final Notification a() {
        try {
            return this.f6012a.getNotification();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
