package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ys.cf;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Serializable, ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ab f26999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f27000b;

    public x(cf cfVar) {
        this.f26999a = ab.c(cfVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ju.ad
    public final cf a() {
        return this.f26999a.f26946f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Objects.equals(this.f26999a, xVar.f26999a) && Objects.equals(this.f27000b, xVar.f27000b);
    }

    public final int hashCode() {
        return Objects.hash(this.f26999a, this.f27000b);
    }
}
