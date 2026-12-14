package com.google.android.libraries.navigation.internal.pe;

import android.content.Intent;
import android.net.Uri;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.d;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c implements d, com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f31284a;

    public a(String str) {
        this.f31284a = new Intent().setAction("android.intent.action.VIEW").setData(Uri.parse(str));
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("intent").k("action", this.f31284a.getAction()).k(ModelSourceWrapper.URL, this.f31284a.getDataString()).l("synthetic", true);
    }

    @Override // com.google.android.libraries.navigation.internal.kh.d
    public final /* synthetic */ String d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c, com.google.android.libraries.navigation.internal.kh.a
    public final String e() {
        return "intent";
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.h();
        akVarB.g("action", this.f31284a.getAction());
        akVarB.g(ModelSourceWrapper.URL, this.f31284a.getDataString());
        akVarB.g("synthetic", Boolean.TRUE);
        return akVarB.toString();
    }
}
