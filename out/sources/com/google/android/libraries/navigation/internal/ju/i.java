package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ys.ca;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class i extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ht.b f26975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ht.b f26976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ht.b f26977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ht.b f26978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ca f26979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f26981g;

    @Override // com.google.android.libraries.navigation.internal.ju.z
    public final aa a() {
        ca caVar;
        if (this.f26981g != 1 || (caVar = this.f26979e) == null) {
            throw new IllegalStateException();
        }
        return new j(caVar, this.f26980f, this.f26975a, this.f26976b, this.f26977c, this.f26978d);
    }

    @Override // com.google.android.libraries.navigation.internal.ju.z
    public final void b(int i7) {
        this.f26980f = i7;
        this.f26981g = (byte) 1;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.z
    public final void c(ca caVar) {
        Objects.requireNonNull(caVar);
        this.f26979e = caVar;
    }
}
