package com.google.android.libraries.navigation.internal.bc;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
abstract class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.adi.c f20450a;

    public a(com.google.android.libraries.navigation.internal.adi.c cVar) {
        Objects.requireNonNull(cVar);
        this.f20450a = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bc.h
    protected final com.google.android.libraries.navigation.internal.adi.c a() {
        return this.f20450a;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f20450a) + "}";
    }
}
