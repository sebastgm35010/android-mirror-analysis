package com.google.android.libraries.navigation.internal.nt;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.nu.an;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static c f(com.google.android.libraries.navigation.internal.ny.h hVar, com.google.android.libraries.navigation.internal.nx.d dVar, com.google.android.libraries.navigation.internal.ny.g gVar) {
        return new b(hVar.a(dVar));
    }

    public static c g(an anVar) {
        return new a(h.f(anVar));
    }

    public abstract Cdo a(Object obj);

    public abstract dq b(Object obj);

    public abstract dw c();

    public abstract Object e();
}
