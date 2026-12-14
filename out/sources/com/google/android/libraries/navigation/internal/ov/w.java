package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f30299e;

    public w(j jVar, float f7, float f8, float f9) {
        super(jVar, f7, f8);
        this.f30299e = f9 * f9;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final void c(n nVar) {
        this.f30205a.l(nVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final boolean d(n nVar) {
        return this.f30205a.t(nVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean e() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean h(n nVar) {
        return this.f30205a.s(nVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    @SuppressLint({"DefaultLocale"})
    public final int i(long j7, Deque deque, List list) {
        h hVar;
        h hVar2;
        Iterator it = deque.iterator();
        do {
            hVar = null;
            if (!it.hasNext()) {
                hVar2 = null;
                break;
            }
            hVar2 = (h) it.next();
        } while (hVar2.f30240d != 2);
        Iterator itDescendingIterator = deque.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            h hVar3 = (h) itDescendingIterator.next();
            if (hVar3.f30240d == 2) {
                hVar = hVar3;
                break;
            }
        }
        if (hVar2 == null || hVar == null || hVar.f30239c - j7 > 300) {
            return 1;
        }
        float fB = hVar.b(0) - hVar2.b(0);
        float fC = hVar.c(0) - hVar2.c(0);
        float fB2 = hVar.b(1) - hVar2.b(1);
        float fC2 = hVar.c(1) - hVar2.c(1);
        return Math.max((fB * fB) + (fC * fC), (fB2 * fB2) + (fC2 * fC2)) > this.f30299e ? 1 : 3;
    }
}
