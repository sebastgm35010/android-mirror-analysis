package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.ec;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ec f32712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32713b;

    public k(ec ecVar, int i7) {
        if (ecVar == null) {
            throw new NullPointerException("Null tiePoint");
        }
        this.f32712a = ecVar;
        if (i7 == 0) {
            throw new NullPointerException("Null justification");
        }
        this.f32713b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aj
    public final ec a() {
        return this.f32712a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aj
    public final int b() {
        return this.f32713b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aj) {
            aj ajVar = (aj) obj;
            if (this.f32712a.equals(ajVar.a()) && this.f32713b == ajVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f32712a.hashCode() ^ 1000003) * 1000003) ^ ds.b(this.f32713b);
    }
}
