package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.acg.af;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.gj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ URL f25661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aff.a f25662b;

    public c(URL url, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f25661a = url;
        this.f25662b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gj.a
    public final URL a() {
        if ((((af) this.f25662b.a()).f12560b & 32) != 0) {
            try {
                return new URL(((af) this.f25662b.a()).f12565g);
            } catch (MalformedURLException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 589)).p("Malformed Paint URL in client parameters.");
            }
        }
        return this.f25661a;
    }
}
