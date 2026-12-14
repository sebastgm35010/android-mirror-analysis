package com.google.android.libraries.navigation.internal.aer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f18394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bs f18395c;

    public bw(List list, c cVar, bs bsVar) {
        this.f18393a = Collections.unmodifiableList(new ArrayList(list));
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "attributes");
        this.f18394b = cVar;
        this.f18395c = bsVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bw)) {
            return false;
        }
        bw bwVar = (bw) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18393a, bwVar.f18393a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18394b, bwVar.f18394b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18395c, bwVar.f18395c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18393a, this.f18394b, this.f18395c});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("addresses", this.f18393a);
        akVarB.g("attributes", this.f18394b);
        akVarB.g("serviceConfig", this.f18395c);
        return akVarB.toString();
    }
}
