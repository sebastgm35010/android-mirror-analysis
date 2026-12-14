package com.google.android.libraries.navigation.internal.ps;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ck f32663b;

    public cl(ck ckVar, List list) {
        this.f32663b = ckVar;
        this.f32662a = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.adc.d dVar = (com.google.android.libraries.navigation.internal.adc.d) it.next();
            this.f32662a.add(new bx(dVar.f14939c, dVar.f14940d, dVar.f14941e));
        }
    }
}
