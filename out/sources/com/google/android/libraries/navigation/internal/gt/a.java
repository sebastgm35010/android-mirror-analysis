package com.google.android.libraries.navigation.internal.gt;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25236b;

    public a(String str, Object obj) {
        Objects.requireNonNull(str);
        this.f25236b = str;
        Objects.requireNonNull(obj);
        this.f25235a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.b
    public final Object a() {
        return this.f25235a;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.b
    public final String b() {
        return this.f25236b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f25236b.equals(bVar.b()) && this.f25235a.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25236b.hashCode() ^ 1000003) * 1000003) ^ this.f25235a.hashCode();
    }

    public final String toString() {
        return "{" + this.f25236b + SearchAddress.SEPARATOR + String.valueOf(this.f25235a) + "}";
    }
}
