package com.google.android.libraries.navigation.internal.aag;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends c {
    public q(i iVar) {
        super(iVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final void c(j jVar) {
        this.f7036a.b(jVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean d(j jVar) {
        return this.f7036a.d(jVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    public final boolean e() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean h(j jVar) {
        return this.f7036a.c(jVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    public final int i(long j7, LinkedList linkedList, List list) {
        g gVar;
        g gVar2;
        Iterator it = linkedList.iterator();
        do {
            gVar = null;
            if (!it.hasNext()) {
                gVar2 = null;
                break;
            }
            gVar2 = (g) it.next();
        } while (gVar2.e() != 2);
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (listIterator.hasPrevious()) {
            g gVar3 = (g) listIterator.previous();
            if (gVar3.e() == 2) {
                gVar = gVar3;
                break;
            }
        }
        if (gVar2 == null || gVar == null || gVar.f() - j7 > 300) {
            return 1;
        }
        return Math.max(Math.max(Math.abs(gVar.a(0) - gVar2.a(0)) / gVar.b(), Math.abs(gVar.c(0) - gVar2.c(0)) / gVar.d()), Math.max(Math.abs(gVar.a(1) - gVar2.a(1)) / gVar.b(), Math.abs(gVar.c(1) - gVar2.c(1)) / gVar.d())) > 0.125f ? 1 : 3;
    }
}
