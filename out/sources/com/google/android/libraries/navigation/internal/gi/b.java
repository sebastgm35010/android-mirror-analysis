package com.google.android.libraries.navigation.internal.gi;

import android.content.ServiceConnection;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lp.b f24966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f24967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f24968c;

    public b(c cVar, com.google.android.libraries.navigation.internal.lp.b bVar, ServiceConnection serviceConnection) {
        this.f24966a = bVar;
        this.f24967b = serviceConnection;
        this.f24968c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f24968c;
        e eVar = cVar.f24969a;
        ServiceConnection serviceConnection = this.f24967b;
        f fVar = cVar.f24970b;
        com.google.android.libraries.navigation.internal.lp.b bVar = this.f24966a;
        try {
            try {
                Bundle bundle = new Bundle(3);
                bundle.putString("PACKAGE_NAME", eVar.f24974b);
                bundle.putString("API_KEY", eVar.f24973a);
                bundle.putBoolean("M4B", false);
                bundle.putInt("CLIENT_TYPE", 5);
                Bundle bundleE = bVar.e(bundle);
                short s6 = bundleE.getShort("ERROR_CODE", (short) -1);
                if (s6 == -1) {
                    String string = bundleE.getString("API_TOKEN");
                    if (string != null) {
                        fVar.c(string, bundleE.getLong("VALIDITY_DURATION"));
                    } else {
                        fVar.a((short) 7);
                    }
                } else if (s6 == 1 || s6 == 2 || s6 == 3 || s6 == 4 || s6 != 5) {
                    eVar.a();
                    fVar.a(s6);
                } else {
                    fVar.b();
                }
            } catch (Exception unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(518)).p("Exception when sending the token request.");
                fVar.b();
            }
        } finally {
            eVar.b(serviceConnection);
        }
    }
}
