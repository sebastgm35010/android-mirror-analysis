package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class p extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final float f30277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final float f30278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float f30279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected float f30280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30281i;

    public p(int i7, j jVar, float f7, float f8) {
        super(jVar, f7, f8);
        this.f30277e = (float) Math.toRadians(45.0d);
        this.f30278f = 0.25f;
        this.f30279g = 0.125f;
        this.f30280h = 1.0f;
        this.f30281i = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    @SuppressLint({"DefaultLocale"})
    public int i(long j7, Deque deque, List list) {
        if (deque.size() < 3) {
            return 2;
        }
        h hVar = (h) deque.getLast();
        if (hVar.f30240d != this.f30281i) {
            return 1;
        }
        Iterator itDescendingIterator = deque.descendingIterator();
        h hVar2 = null;
        h hVar3 = hVar;
        float fAbs = 0.0f;
        float fAbs2 = 0.0f;
        float fAbs3 = 0.0f;
        float fAbs4 = 0.0f;
        while (itDescendingIterator.hasNext()) {
            h hVar4 = (h) itDescendingIterator.next();
            if (hVar4.f30240d != hVar.f30240d) {
                break;
            }
            if (j(hVar4.f30237a) >= this.f30277e || (hVar4.f30238b * (this.f30281i - 1)) / this.f30207c < 0.25f) {
                return 1;
            }
            if (hVar2 != null) {
                fAbs += Math.abs(k(hVar4, 0) - k(hVar2, 0));
                fAbs3 += Math.abs(l(hVar4, 0) - l(hVar2, 0));
                fAbs2 += Math.abs(k(hVar4, hVar4.f30240d - 1) - k(hVar2, hVar2.f30240d - 1));
                fAbs4 += Math.abs(l(hVar4, hVar4.f30240d - 1) - l(hVar2, hVar2.f30240d - 1));
            }
            hVar2 = hVar4;
            hVar3 = hVar2;
        }
        if (fAbs + fAbs2 > (fAbs3 + fAbs4) * this.f30280h) {
            return 1;
        }
        float fL = l(hVar, 0) - l(hVar3, 0);
        float fL2 = l(hVar, hVar.f30240d - 1) - l(hVar3, hVar3.f30240d - 1);
        if (fL * fL2 < 0.0f) {
            return 1;
        }
        float fAbs5 = Math.abs(fL);
        float f7 = this.f30208d;
        return Math.min(fAbs5 / f7, Math.abs(fL2) / f7) < this.f30279g ? 2 : 3;
    }

    protected abstract float j(float f7);

    protected abstract float k(h hVar, int i7);

    protected abstract float l(h hVar, int i7);
}
