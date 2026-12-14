package com.google.android.libraries.navigation.internal.gi;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.libraries.navigation.internal.hp.m;
import com.google.android.libraries.navigation.internal.io.l;
import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bf;
import com.google.android.libraries.navigation.internal.ya.bj;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24972d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gi.e");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f24975c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f24976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24977f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24978g = "com.google.android.gms";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24979h = "com.google.android.gms.maps.auth.ApiTokenService";

    public e(Context context, String str, String str2, Executor executor) {
        this.f24976e = context;
        this.f24973a = str;
        this.f24974b = str2;
        this.f24975c = l.a(executor);
    }

    public final void a() {
        String strF;
        if (this.f24977f) {
            return;
        }
        String strB = j.b(this.f24976e.getPackageManager(), this.f24974b);
        if (strB == null) {
            strF = null;
        } else {
            ah ahVar = new ah(":");
            ar.b(true, "The length may not be less than 1");
            strF = ahVar.f(new bj(new bf()).g(strB.toUpperCase(Locale.US)));
        }
        m.b("Authorization failure.\nIn the Google Developer Console (https://console.developers.google.com)\nEnsure that the \"Google Maps Android API\" is enabled.\nEnsure that the following Android Key exists:\n\tAPI Key: " + this.f24973a + "\n\tAndroid Application (<cert_fingerprint>;<package_name>): " + strF + ";" + this.f24974b);
        this.f24977f = true;
    }

    final void b(ServiceConnection serviceConnection) {
        this.f24976e.unbindService(serviceConnection);
    }

    public final void c(f fVar) {
        ar.r(fVar, "callback");
        if (this.f24976e.bindService(new Intent().setClassName(this.f24978g, this.f24979h), new c(this, fVar), 1)) {
            return;
        }
        m.b("Google Play services is not present on this device.");
        this.f24975c.execute(new d(fVar));
    }
}
