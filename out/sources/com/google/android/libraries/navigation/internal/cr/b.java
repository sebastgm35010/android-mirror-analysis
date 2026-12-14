package com.google.android.libraries.navigation.internal.cr;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bs.am f21694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.zp.l f21696c;

    public b(com.google.android.libraries.navigation.internal.bs.am amVar, boolean z6, com.google.android.libraries.navigation.internal.zp.l lVar) {
        Objects.requireNonNull(amVar);
        this.f21694a = amVar;
        this.f21695b = z6;
        Objects.requireNonNull(lVar);
        this.f21696c = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.p
    public final com.google.android.libraries.navigation.internal.bs.am a() {
        return this.f21694a;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.p
    public final com.google.android.libraries.navigation.internal.zp.l b() {
        return this.f21696c;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.p
    public final boolean c() {
        return this.f21695b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f21694a.equals(pVar.a()) && this.f21695b == pVar.c() && this.f21696c.equals(pVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f21694a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f21695b ? 1237 : 1231)) * 1000003) ^ this.f21696c.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.zp.l lVar = this.f21696c;
        return "{" + String.valueOf(this.f21694a) + SearchAddress.SEPARATOR + this.f21695b + SearchAddress.SEPARATOR + String.valueOf(lVar) + "}";
    }
}
