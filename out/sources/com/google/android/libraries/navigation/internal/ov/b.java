package com.google.android.libraries.navigation.internal.ov;

import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final j f30205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float f30207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final float f30208d;

    public b(j jVar, float f7, float f8) {
        this.f30205a = jVar;
        this.f30207c = f7;
        this.f30208d = f8;
    }

    protected static float a(float f7, float f8) {
        if (Float.isNaN(f7) || Float.isNaN(f8)) {
            return 0.0f;
        }
        float f9 = ((f8 - f7) + 6.2831855f) % 6.2831855f;
        return ((double) f9) > 3.141592653589793d ? f9 - 6.2831855f : f9;
    }

    public final void b(n nVar) {
        if (!this.f30206b) {
            throw new IllegalStateException("Gesture already inactive: ".concat(getClass().getName()));
        }
        this.f30206b = false;
        c(nVar);
    }

    protected abstract void c(n nVar);

    protected abstract boolean d(n nVar);

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public abstract boolean h(n nVar);

    protected abstract int i(long j7, Deque deque, List list);
}
