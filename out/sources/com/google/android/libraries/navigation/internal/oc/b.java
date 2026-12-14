package com.google.android.libraries.navigation.internal.oc;

import com.google.android.libraries.navigation.internal.ace.jn;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jn f29711a;

    public b(jn jnVar) {
        this.f29711a = jnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.f
    public final jn a() {
        return this.f29711a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f29711a.equals(((f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f29711a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "LabelConfig{vertexEncoding=" + String.valueOf(this.f29711a) + "}";
    }
}
