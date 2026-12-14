package com.google.android.libraries.navigation.internal.gl;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.gm.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f25043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f25044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f25045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f25046d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f25047e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25048f = false;

    public e(Application application, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f25043a = application;
        this.f25044b = dVar;
        this.f25045c = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gm.a
    public final boolean a() {
        return this.f25048f;
    }

    public final void b() {
        this.f25048f = true;
        this.f25045c.a(new com.google.android.libraries.navigation.internal.gn.a());
    }

    public final void c() {
        this.f25048f = false;
        this.f25045c.a(new com.google.android.libraries.navigation.internal.gn.a());
    }

    public final boolean d() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f25043a.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }
}
