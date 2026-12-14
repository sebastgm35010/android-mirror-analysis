package com.google.android.libraries.navigation.internal.bw;

import java.util.EnumSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumSet f21384a;

    public c(EnumSet enumSet) {
        Objects.requireNonNull(enumSet);
        this.f21384a = enumSet;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.g
    public final EnumSet a() {
        return this.f21384a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return this.f21384a.equals(((g) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21384a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f21384a) + "}";
    }
}
