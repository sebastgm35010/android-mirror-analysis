package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f18820b;

    public eh(String str, Map map) {
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "policyName");
        this.f18819a = str;
        com.google.android.libraries.navigation.internal.ya.ar.r(map, "rawConfigValue");
        this.f18820b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eh) {
            eh ehVar = (eh) obj;
            if (this.f18819a.equals(ehVar.f18819a) && this.f18820b.equals(ehVar.f18820b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18819a, this.f18820b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("policyName", this.f18819a);
        akVarB.g("rawConfigValue", this.f18820b);
        return akVarB.toString();
    }
}
