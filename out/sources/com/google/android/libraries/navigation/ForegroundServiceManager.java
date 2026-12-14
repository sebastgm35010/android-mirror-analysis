package com.google.android.libraries.navigation;

import android.app.Service;
import android.content.Intent;
import com.google.maps.api.android.lib6.common.apiexception.ApiExpectedException;

/* JADX INFO: loaded from: classes4.dex */
public class ForegroundServiceManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vc.c f5586a;

    public static class ForegroundExpectedException extends Exception implements ApiExpectedException {
        public ForegroundExpectedException(Exception exc) {
            super("ERROR: Unable to start foreground service. ".concat(String.valueOf(exc.getMessage())), exc);
        }
    }

    public ForegroundServiceManager(com.google.android.libraries.navigation.environment.ak akVar, Integer num, String str, Intent intent, NotificationContentProvider notificationContentProvider) {
        com.google.android.libraries.navigation.internal.vc.c cVarAH = akVar.aH();
        this.f5586a = cVarAH;
        if (num != null) {
            cVarAH.f37917a = num.intValue();
        }
        cVarAH.a(str);
        if (notificationContentProvider != null) {
            g gVar = new g(notificationContentProvider);
            cVarAH.f37920d = false;
            cVarAH.f37919c = gVar;
        }
        cVarAH.b(intent);
    }

    public void startForeground(Service service) throws Throwable {
        try {
            try {
                this.f5586a.c(service);
            } catch (RuntimeException e7) {
                try {
                    throw new ForegroundExpectedException(e7);
                } catch (RuntimeException e8) {
                    e = e8;
                    com.google.android.libraries.navigation.environment.b.c(e);
                    throw e;
                }
            }
        } catch (Error e9) {
            e = e9;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public void stopForeground(Service service) {
        try {
            com.google.android.libraries.navigation.internal.vc.c.e(service);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void updateNotification() {
        try {
            this.f5586a.d();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
