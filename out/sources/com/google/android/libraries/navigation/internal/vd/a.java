package com.google.android.libraries.navigation.internal.vd;

import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f37932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.so.e f37933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Service f37934c;

    static {
        f37932a = Build.VERSION.SDK_INT >= 26 ? 201326592 : 134217728;
    }

    public a(Service service, com.google.android.libraries.navigation.internal.so.e eVar) {
        this.f37934c = service;
        this.f37933b = eVar;
    }

    public final int a() {
        return this.f37933b.f35965b;
    }

    public final PendingIntent b(ComponentName componentName) {
        if (componentName == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f37934c, 0, new Intent().setComponent(componentName), f37932a);
    }
}
