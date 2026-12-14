package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.yw.ao;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ao f26957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26958b = 0;

    public ac(ao aoVar) {
        this.f26957a = aoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ac) && this.f26957a == ((ac) obj).f26957a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26957a, null});
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.h();
        akVarB.g("action", this.f26957a);
        akVarB.g("cardinalDirection", null);
        return akVarB.toString();
    }
}
