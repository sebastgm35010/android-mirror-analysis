package com.google.android.libraries.navigation.internal.yb;

import java.util.AbstractQueue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class bg extends AbstractQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bj f39646a = new be();

    @Override // java.util.Queue
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bj peek() {
        bj bjVar = this.f39646a;
        bj bjVar2 = ((be) bjVar).f39643a;
        if (bjVar2 == bjVar) {
            return null;
        }
        return bjVar2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        bj bjVar = ((be) this.f39646a).f39643a;
        while (true) {
            bj bjVar2 = this.f39646a;
            if (bjVar == bjVar2) {
                be beVar = (be) bjVar2;
                beVar.f39643a = bjVar2;
                beVar.f39644b = bjVar2;
                return;
            } else {
                bj bjVarG = bjVar.g();
                bi.g(bjVar);
                bjVar = bjVarG;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((bj) obj).g() != an.INSTANCE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        bj bjVar = this.f39646a;
        return ((be) bjVar).f39643a == bjVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new bf(this, peek());
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        bj bjVar = (bj) obj;
        bi.e(bjVar.i(), bjVar.g());
        bi.e(((be) this.f39646a).f39644b, bjVar);
        bi.e(bjVar, this.f39646a);
        return true;
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ Object poll() {
        bj bjVar = this.f39646a;
        bj bjVar2 = ((be) bjVar).f39643a;
        if (bjVar2 == bjVar) {
            return null;
        }
        remove(bjVar2);
        return bjVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        bj bjVar = (bj) obj;
        bj bjVarI = bjVar.i();
        bj bjVarG = bjVar.g();
        bi.e(bjVarI, bjVarG);
        bi.g(bjVar);
        return bjVarG != an.INSTANCE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i7 = 0;
        for (bj bjVarG = ((be) this.f39646a).f39643a; bjVarG != this.f39646a; bjVarG = bjVarG.g()) {
            i7++;
        }
        return i7;
    }
}
