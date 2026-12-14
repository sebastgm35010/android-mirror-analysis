package com.google.android.libraries.navigation.internal.aer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f18353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18354c;

    public av(List list, c cVar, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.r(list, "addresses");
        this.f18352a = Collections.unmodifiableList(new ArrayList(list));
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "attributes");
        this.f18353b = cVar;
        this.f18354c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof av)) {
            return false;
        }
        av avVar = (av) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18352a, avVar.f18352a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18353b, avVar.f18353b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18354c, avVar.f18354c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18352a, this.f18353b, this.f18354c});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("addresses", this.f18352a);
        akVarB.g("attributes", this.f18353b);
        akVarB.g("loadBalancingPolicyConfig", this.f18354c);
        return akVarB.toString();
    }
}
