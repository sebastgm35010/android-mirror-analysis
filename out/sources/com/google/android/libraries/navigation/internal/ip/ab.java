package com.google.android.libraries.navigation.internal.ip;

import android.content.Context;
import com.google.android.libraries.navigation.internal.io.ak;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26662b;

    public ab(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f26661a = aVar;
        this.f26662b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f26661a.a();
        return new ak(context.getApplicationContext(), (com.google.android.libraries.navigation.internal.mb.b) this.f26662b.a());
    }
}
