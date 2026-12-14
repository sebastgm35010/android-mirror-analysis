package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class bz extends f implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final bx f19350b;

    protected bz(bx bxVar) {
        this.f19350b = bxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long a() {
        return ((f) this.f19350b).f19490a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long b(long j7, long j8) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long c(long j7) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    @Deprecated
    public final Long d(Object obj) {
        return bw.a(this.f19350b, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final boolean e(long j7) {
        return this.f19350b.e(j7);
    }

    public boolean equals(Object obj) {
        return obj == this || this.f19350b.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.aew.d
    @Deprecated
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return d(obj);
    }

    public int hashCode() {
        return this.f19350b.hashCode();
    }

    @Deprecated
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final Long put(Long l6, Long l7) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final Long remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return ((cv) this.f19350b).f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bx
    public final long t(long j7) {
        return this.f19350b.t(j7);
    }

    public final String toString() {
        return this.f19350b.toString();
    }
}
