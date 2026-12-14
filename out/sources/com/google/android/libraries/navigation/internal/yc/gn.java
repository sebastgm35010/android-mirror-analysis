package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class gn extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterable f39945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f39946b;

    public gn(Iterable iterable, int i7) {
        this.f39945a = iterable;
        this.f39946b = i7;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterable iterable = this.f39945a;
        if (iterable instanceof List) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), this.f39946b), list.size()).iterator();
        }
        int i7 = this.f39946b;
        Iterator it = iterable.iterator();
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        com.google.android.libraries.navigation.internal.ya.ar.b(i7 >= 0, "numberToAdvance must be nonnegative");
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            it.next();
        }
        return new gm(it);
    }
}
