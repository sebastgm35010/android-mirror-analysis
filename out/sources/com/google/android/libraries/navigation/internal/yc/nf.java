package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class nf extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ln f40211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f40212b;

    public nf(ln lnVar, Object obj) {
        this.f40211a = lnVar;
        this.f40212b = obj;
    }

    final cr a() {
        return this.f40211a.f40141c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f40211a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        return this.f40212b;
    }
}
