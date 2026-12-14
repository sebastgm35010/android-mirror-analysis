package com.google.android.libraries.navigation.internal.hm;

import android.content.res.Configuration;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class c extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Configuration f25970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25971b;

    public c(Configuration configuration, int i7) {
        Objects.requireNonNull(configuration);
        this.f25970a = configuration;
        this.f25971b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.t
    public final int a() {
        return this.f25971b;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.t
    public final Configuration b() {
        return this.f25970a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f25970a.equals(tVar.b()) && this.f25971b == tVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25970a.hashCode() ^ 1000003) * 1000003) ^ this.f25971b;
    }

    public final String toString() {
        return "{" + this.f25970a.toString() + SearchAddress.SEPARATOR + this.f25971b + "}";
    }
}
