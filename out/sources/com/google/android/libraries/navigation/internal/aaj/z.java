package com.google.android.libraries.navigation.internal.aaj;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7235b;

    public z(long j7, long j8) {
        this.f7234a = j7;
        this.f7235b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (com.google.android.libraries.navigation.internal.aad.r.a(Long.valueOf(this.f7234a), Long.valueOf(zVar.f7234a))) {
            if (com.google.android.libraries.navigation.internal.aad.r.a(Long.valueOf(this.f7235b), Long.valueOf(zVar.f7235b))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f7234a), Long.valueOf(this.f7235b)});
    }
}
