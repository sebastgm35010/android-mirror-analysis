package com.google.android.libraries.geo.navcore.service.base;

import com.google.android.libraries.navigation.internal.ip.x;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5357d;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f5354a = aVar;
        this.f5355b = aVar2;
        this.f5356c = aVar3;
        this.f5357d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        return new c((com.google.android.libraries.geo.navcore.guidance.impl.e) this.f5354a.a(), this.f5355b, this.f5356c, ((x) this.f5357d).a());
    }
}
