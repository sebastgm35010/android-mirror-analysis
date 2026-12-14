package com.google.android.libraries.navigation.internal.adh;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.adh.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f15227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f15228b;

    public Cdo(x xVar) {
        if (!(xVar instanceof dq)) {
            this.f15227a = null;
            this.f15228b = (u) xVar;
            return;
        }
        dq dqVar = (dq) xVar;
        ArrayDeque arrayDeque = new ArrayDeque(dqVar.f15241g);
        this.f15227a = arrayDeque;
        arrayDeque.push(dqVar);
        this.f15228b = b(dqVar.f15239e);
    }

    private final u b(x xVar) {
        while (xVar instanceof dq) {
            dq dqVar = (dq) xVar;
            this.f15227a.push(dqVar);
            int i7 = dq.f15237h;
            xVar = dqVar.f15239e;
        }
        return (u) xVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final u next() {
        u uVarB;
        u uVar = this.f15228b;
        if (uVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f15227a;
            uVarB = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            dq dqVar = (dq) this.f15227a.pop();
            int i7 = dq.f15237h;
            uVarB = b(dqVar.f15240f);
        } while (uVarB.A());
        this.f15228b = uVarB;
        return uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15228b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
