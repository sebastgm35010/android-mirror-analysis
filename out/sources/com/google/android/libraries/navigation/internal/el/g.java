package com.google.android.libraries.navigation.internal.el;

import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.p;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.em.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f24006a;

    public g() {
        this(null);
    }

    @Override // com.google.android.libraries.navigation.internal.em.b
    public final m a() {
        return this.f24006a.f29299a;
    }

    @Override // com.google.android.libraries.navigation.internal.em.b
    public final boolean c() {
        Boolean bool = (Boolean) a().c();
        ar.q(bool);
        return bool.booleanValue();
    }

    public g(byte[] bArr) {
        this.f24006a = new p(Boolean.FALSE);
    }
}
