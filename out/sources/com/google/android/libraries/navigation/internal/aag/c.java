package com.google.android.libraries.navigation.internal.aag;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i f7036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7037b;

    public c(i iVar) {
        this.f7036a = iVar;
    }

    protected static float a(float f7, float f8) {
        if (Float.isNaN(f7) || Float.isNaN(f8)) {
            return 0.0f;
        }
        float f9 = ((f8 - f7) + 6.2831855f) % 6.2831855f;
        return ((double) f9) > 3.141592653589793d ? f9 - 6.2831855f : f9;
    }

    public final void b(j jVar) {
        if (!this.f7037b) {
            throw new IllegalStateException("Gesture already inactive: ".concat(getClass().getName()));
        }
        this.f7037b = false;
        c(jVar);
    }

    protected abstract void c(j jVar);

    protected abstract boolean d(j jVar);

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    protected abstract boolean h(j jVar);

    protected abstract int i(long j7, LinkedList linkedList, List list);
}
