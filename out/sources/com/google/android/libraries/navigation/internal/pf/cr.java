package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.hc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31651a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31652b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f31653c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f31654d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afa.bj f31655e = new com.google.android.libraries.navigation.internal.afa.bz();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f31656f = new ArrayList();

    public final void a(int i7, com.google.android.libraries.navigation.internal.yc.eg egVar) {
        Iterator<E> it = egVar.iterator();
        while (it.hasNext()) {
            g gVar = this.f31651a;
            gVar.f31801a.a((hc) it.next(), i7);
        }
    }
}
