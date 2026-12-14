package com.google.android.libraries.navigation.internal.en;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24036b;

    public e(String str, int i7) {
        Objects.requireNonNull(str);
        this.f24035a = str;
        this.f24036b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.en.o
    public final int a() {
        return this.f24036b;
    }

    @Override // com.google.android.libraries.navigation.internal.en.o
    public final String b() {
        return this.f24035a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f24035a.equals(oVar.b()) && this.f24036b == oVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f24035a.hashCode() ^ 1000003) * 1000003) ^ this.f24036b;
    }

    public final String toString() {
        return "{" + this.f24035a + SearchAddress.SEPARATOR + this.f24036b + "}";
    }
}
