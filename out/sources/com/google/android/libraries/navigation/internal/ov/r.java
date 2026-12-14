package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f30285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f30286g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30287e;

    static {
        float radians = (float) Math.toRadians(5.0d);
        f30285f = radians;
        f30286g = radians + radians;
    }

    public r(j jVar, float f7, float f8) {
        super(jVar, f7, f8);
        this.f30287e = true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final void c(n nVar) {
        this.f30205a.k(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final boolean d(n nVar) {
        return this.f30205a.r(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean h(n nVar) {
        return this.f30205a.q(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    @SuppressLint({"DefaultLocale"})
    public final int i(long j7, Deque deque, List list) {
        h hVar;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((b) list.get(i7)).f()) {
                return 1;
            }
        }
        if (deque.size() < 3) {
            return 2;
        }
        Iterator it = deque.iterator();
        do {
            if (!it.hasNext()) {
                hVar = null;
                break;
            }
            hVar = (h) it.next();
        } while (hVar.f30240d <= 1);
        h hVar2 = (h) deque.getLast();
        if (hVar == null || hVar2.f30240d <= 1) {
            return 1;
        }
        if (!this.f30287e) {
            return 3;
        }
        float f7 = list.isEmpty() ? f30285f : f30286g;
        float fAbs = Math.abs(b.a(hVar.f30237a, hVar2.f30237a));
        if (fAbs < f7) {
            return 1;
        }
        float f8 = (this.f30207c + this.f30208d) * 0.5f;
        float f9 = hVar2.f30238b / f8;
        if (f9 < 0.75f) {
            return 1;
        }
        float fAbs2 = Math.abs(f9 - (hVar.f30238b / f8));
        if (fAbs2 != 0.0f) {
            float f10 = fAbs / fAbs2;
            if (f10 < 0.5f) {
                return 1;
            }
            if (f10 < 0.9f) {
                return 2;
            }
        }
        return 3;
    }
}
