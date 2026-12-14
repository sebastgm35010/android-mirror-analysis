package com.google.android.libraries.navigation.internal.cr;

import androidx.annotation.ColorInt;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class c extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ck f21740c;

    public c(int i7, int i8, ck ckVar) {
        this.f21738a = i7;
        this.f21739b = i8;
        Objects.requireNonNull(ckVar);
        this.f21740c = ckVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.v
    public final int a() {
        return this.f21739b;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.v
    @ColorInt
    public final int b() {
        return this.f21738a;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.v
    public final ck c() {
        return this.f21740c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f21738a == vVar.b() && this.f21739b == vVar.a() && this.f21740c.equals(vVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f21738a ^ 1000003) * 1000003) ^ this.f21739b) * 1000003) ^ this.f21740c.hashCode();
    }

    public final String toString() {
        return "{" + this.f21738a + SearchAddress.SEPARATOR + this.f21739b + SearchAddress.SEPARATOR + String.valueOf(this.f21740c) + "}";
    }
}
