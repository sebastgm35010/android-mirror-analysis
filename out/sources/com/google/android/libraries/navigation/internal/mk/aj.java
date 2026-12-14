package com.google.android.libraries.navigation.internal.mk;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class aj extends ca {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f28727b;

    public aj(List list) {
        if (list == null) {
            throw new NullPointerException("Null verbRules");
        }
        this.f28727b = list;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ca
    public final List a() {
        return this.f28727b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ca) {
            return this.f28727b.equals(((ca) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f28727b.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RelativeLayoutRules{verbRules=" + this.f28727b.toString() + "}";
    }
}
