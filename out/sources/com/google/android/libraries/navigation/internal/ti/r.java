package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f36641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36643c;

    public r(bd bdVar, int i7, int i8) {
        this.f36641a = bdVar;
        this.f36642b = i7;
        this.f36643c = i8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f36641a == rVar.f36641a && this.f36642b == rVar.f36642b && this.f36643c == rVar.f36643c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36641a, Integer.valueOf(this.f36642b), Integer.valueOf(this.f36643c)});
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("routeDescription", this.f36641a);
        return akVarB.c("startPoint", this.f36642b).c("endPoint", this.f36643c).toString();
    }
}
