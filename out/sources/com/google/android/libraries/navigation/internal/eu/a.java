package com.google.android.libraries.navigation.internal.eu;

import com.google.android.libraries.navigation.internal.en.u;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f24150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24153d;

    public a(u uVar, boolean z6, boolean z7, boolean z8) {
        Objects.requireNonNull(uVar);
        this.f24150a = uVar;
        this.f24151b = z6;
        this.f24152c = z7;
        this.f24153d = z8;
    }

    @Override // com.google.android.libraries.navigation.internal.eu.b
    public final u a() {
        return this.f24150a;
    }

    @Override // com.google.android.libraries.navigation.internal.eu.b
    public final boolean b() {
        return this.f24151b;
    }

    @Override // com.google.android.libraries.navigation.internal.eu.b
    public final boolean c() {
        return this.f24152c;
    }

    @Override // com.google.android.libraries.navigation.internal.eu.b
    public final boolean d() {
        return this.f24153d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f24150a.equals(bVar.a()) && this.f24151b == bVar.b() && this.f24152c == bVar.c() && this.f24153d == bVar.d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f24150a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f24151b ? 1237 : 1231)) * 1000003) ^ (true != this.f24152c ? 1237 : 1231)) * 1000003) ^ (true != this.f24153d ? 1237 : 1231);
    }

    public final String toString() {
        return "{" + this.f24150a.toString() + SearchAddress.SEPARATOR + this.f24151b + SearchAddress.SEPARATOR + this.f24152c + SearchAddress.SEPARATOR + this.f24153d + "}";
    }
}
