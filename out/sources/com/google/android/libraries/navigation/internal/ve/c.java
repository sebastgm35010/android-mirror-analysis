package com.google.android.libraries.navigation.internal.ve;

import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class c implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f37951a;

    public c(d dVar) {
        this.f37951a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(m mVar) {
        Boolean bool = (Boolean) mVar.c();
        ar.q(bool);
        boolean zBooleanValue = bool.booleanValue();
        d dVar = this.f37951a;
        if (zBooleanValue != dVar.f37959h) {
            dVar.f37959h = zBooleanValue;
            dVar.a();
        }
    }
}
