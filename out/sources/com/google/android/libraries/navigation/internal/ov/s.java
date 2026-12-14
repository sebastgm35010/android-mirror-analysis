package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f30288e = (float) Math.toRadians(10.0d);

    public s(j jVar, float f7, float f8) {
        super(jVar, f7, f8);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final void c(n nVar) {
        this.f30205a.l(nVar, false);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final boolean d(n nVar) {
        return this.f30205a.t(nVar, false);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean h(n nVar) {
        return this.f30205a.s(nVar, false);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    @SuppressLint({"DefaultLocale"})
    public final int i(long j7, Deque deque, List list) {
        if (deque.size() < 3) {
            return 2;
        }
        h hVar = (h) deque.getLast();
        float f7 = hVar.f30237a;
        Iterator itDescendingIterator = deque.descendingIterator();
        h hVar2 = hVar;
        while (itDescendingIterator.hasNext()) {
            h hVar3 = (h) itDescendingIterator.next();
            if (hVar3.f30240d != hVar.f30240d) {
                break;
            }
            if (Math.abs(b.a(f7, hVar3.f30237a)) > f30288e) {
                return 1;
            }
            hVar2 = hVar3;
        }
        if (f30288e < 0.0f) {
            return 1;
        }
        return Math.abs(hVar2.f30238b - hVar.f30238b) / ((this.f30207c + this.f30208d) * 0.5f) < (true != list.isEmpty() ? 0.2f : 0.1f) ? 2 : 3;
    }
}
