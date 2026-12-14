package com.google.android.libraries.navigation.internal.bs;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z[] f21207a;

    public w(z[] zVarArr) {
        this.f21207a = zVarArr;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.z
    public final boolean a() {
        for (z zVar : this.f21207a) {
            if (!zVar.a()) {
                return false;
            }
        }
        return this.f21207a.length > 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return Arrays.equals(((w) obj).f21207a, this.f21207a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f21207a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (z zVar : this.f21207a) {
            sb.append(zVar);
        }
        return sb.toString();
    }
}
