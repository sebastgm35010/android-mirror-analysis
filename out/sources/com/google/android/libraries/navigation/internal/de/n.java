package com.google.android.libraries.navigation.internal.de;

import android.content.Context;
import android.net.wifi.WifiManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.dc.a f22520c;

    public n(Context context, com.google.android.libraries.navigation.internal.gc.l lVar) {
        this.f22518a = context.getApplicationContext();
        this.f22519b = lVar.c();
    }

    private final boolean e(String str) {
        List listD = this.f22520c != null ? this.f22520c.d() : null;
        return listD != null && listD.contains(str);
    }

    public final void a(com.google.android.libraries.navigation.internal.dc.a aVar) {
        this.f22520c = aVar;
    }

    public final int b() {
        if (!this.f22519b) {
            return com.google.android.libraries.navigation.internal.dd.b.f22423b;
        }
        try {
            if (this.f22520c == null || !e("network")) {
                return com.google.android.libraries.navigation.internal.dd.b.f22423b;
            }
            return this.f22520c.j("network") ? com.google.android.libraries.navigation.internal.dd.b.f22424c : com.google.android.libraries.navigation.internal.dd.b.f22425d;
        } catch (SecurityException unused) {
            return com.google.android.libraries.navigation.internal.dd.b.f22422a;
        }
    }

    public final int c() {
        try {
            if (this.f22520c == null || !e("gps")) {
                return com.google.android.libraries.navigation.internal.dd.b.f22423b;
            }
            return this.f22520c.j("gps") ? com.google.android.libraries.navigation.internal.dd.b.f22424c : com.google.android.libraries.navigation.internal.dd.b.f22425d;
        } catch (SecurityException unused) {
            return com.google.android.libraries.navigation.internal.dd.b.f22422a;
        }
    }

    public final int d() {
        try {
            if (this.f22520c == null || !e("network")) {
                return com.google.android.libraries.navigation.internal.dd.b.f22423b;
            }
            if (!this.f22520c.j("network")) {
                return com.google.android.libraries.navigation.internal.dd.b.f22425d;
            }
            WifiManager wifiManager = (WifiManager) this.f22518a.getSystemService("wifi");
            if (wifiManager == null) {
                return com.google.android.libraries.navigation.internal.dd.b.f22423b;
            }
            int wifiState = wifiManager.getWifiState();
            if (wifiState == 3 || wifiState == 2) {
                return com.google.android.libraries.navigation.internal.dd.b.f22424c;
            }
            try {
                Boolean bool = (Boolean) wifiManager.getClass().getDeclaredMethod("isScanAlwaysAvailable", new Class[0]).invoke(wifiManager, new Object[0]);
                if (bool != null && bool.booleanValue()) {
                    return com.google.android.libraries.navigation.internal.dd.b.f22424c;
                }
            } catch (Throwable unused) {
            }
            return com.google.android.libraries.navigation.internal.dd.b.f22425d;
        } catch (SecurityException unused2) {
            return com.google.android.libraries.navigation.internal.dd.b.f22422a;
        }
    }
}
