package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f21103b;

    public f(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21103b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.a
    public final er a() {
        return this.f21103b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ht.i(this.f21103b, ((a) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21103b.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f21103b) + "}";
    }
}
