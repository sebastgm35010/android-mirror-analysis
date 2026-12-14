package com.google.android.libraries.navigation.internal.ya;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f39431a = BuildConfig.TRAVIS;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ah f39432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(ah ahVar, ah ahVar2) {
        super(ahVar2);
        this.f39432b = ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.ah
    public final CharSequence a(Object obj) {
        return obj == null ? this.f39431a : this.f39432b.a(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.ah
    public final ah b() {
        throw new UnsupportedOperationException("already specified useForNull");
    }
}
