package com.google.android.libraries.navigation.internal.ew;

import com.google.android.libraries.navigation.internal.acr.m;
import com.google.android.libraries.navigation.internal.en.g;
import com.google.android.libraries.navigation.internal.en.h;
import com.google.android.libraries.navigation.internal.en.q;
import com.google.android.libraries.navigation.internal.en.u;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends u {
    public a() {
        int i7 = m.NAVIGATION_STATUS.eP;
        g gVar = new g();
        gVar.f24041a = i7;
        gVar.f24043c = (byte) (gVar.f24043c | 3);
        q qVar = q.DISABLED;
        Objects.requireNonNull(qVar);
        gVar.f24042b = qVar;
        if (gVar.f24043c != 3) {
            throw new IllegalStateException();
        }
        super(new h(gVar.f24041a, qVar));
    }
}
