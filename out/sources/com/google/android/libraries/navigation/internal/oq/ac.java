package com.google.android.libraries.navigation.internal.oq;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ov.o f30150a;

    public ac(com.google.android.libraries.navigation.internal.ov.o oVar) {
        this.f30150a = oVar;
    }

    public final boolean a() {
        com.google.android.libraries.navigation.internal.ov.o oVar = this.f30150a;
        return oVar == com.google.android.libraries.navigation.internal.ov.o.LAST_FINGER_UP || oVar == com.google.android.libraries.navigation.internal.ov.o.FINGER_ACTION_CANCEL;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("type", this.f30150a);
        return akVarB.toString();
    }
}
