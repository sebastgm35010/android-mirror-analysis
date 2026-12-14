package com.google.android.libraries.navigation.internal.adh;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f15226a = new ArrayDeque();

    private static final int b(int i7) {
        int iBinarySearch = Arrays.binarySearch(dq.f15236a, i7);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public final void a(x xVar) {
        if (!xVar.h()) {
            if (!(xVar instanceof dq)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(xVar.getClass())));
            }
            dq dqVar = (dq) xVar;
            int i7 = dq.f15237h;
            a(dqVar.f15239e);
            a(dqVar.f15240f);
            return;
        }
        int iB = b(xVar.d());
        ArrayDeque arrayDeque = this.f15226a;
        int iC = dq.c(iB + 1);
        if (arrayDeque.isEmpty() || ((x) this.f15226a.peek()).d() >= iC) {
            this.f15226a.push(xVar);
            return;
        }
        int iC2 = dq.c(iB);
        x dqVar2 = (x) this.f15226a.pop();
        while (!this.f15226a.isEmpty() && ((x) this.f15226a.peek()).d() < iC2) {
            dqVar2 = new dq((x) this.f15226a.pop(), dqVar2);
        }
        dq dqVar3 = new dq(dqVar2, xVar);
        while (!this.f15226a.isEmpty()) {
            int iB2 = b(dqVar3.f15238d) + 1;
            ArrayDeque arrayDeque2 = this.f15226a;
            if (((x) arrayDeque2.peek()).d() >= dq.c(iB2)) {
                break;
            } else {
                dqVar3 = new dq((x) this.f15226a.pop(), dqVar3);
            }
        }
        this.f15226a.push(dqVar3);
    }
}
