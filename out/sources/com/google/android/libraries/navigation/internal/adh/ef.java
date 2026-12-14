package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f15264a = 100;

    public abstract int a(Object obj);

    public abstract int b(Object obj);

    public abstract Object c(Object obj);

    public abstract Object d(Object obj);

    public abstract Object e(Object obj, Object obj2);

    public abstract Object f();

    public abstract Object g(Object obj);

    public abstract void h(Object obj, int i7, int i8);

    public abstract void i(Object obj, int i7, long j7);

    public abstract void j(Object obj, int i7, Object obj2);

    public abstract void k(Object obj, int i7, x xVar);

    public abstract void l(Object obj, int i7, long j7);

    public abstract void m(Object obj);

    public abstract void n(Object obj, Object obj2);

    public abstract void o(Object obj, Object obj2);

    public abstract void p(Object obj, ev evVar) throws IOException;

    public abstract void q(Object obj, ev evVar) throws IOException;

    final boolean r(Object obj, dl dlVar, int i7) throws IOException {
        int i8 = ((ad) dlVar).f15043b;
        int iA = eu.a(i8);
        int iB = eu.b(i8);
        if (iB == 0) {
            l(obj, iA, dlVar.k());
            return true;
        }
        if (iB == 1) {
            i(obj, iA, dlVar.j());
            return true;
        }
        if (iB == 2) {
            k(obj, iA, dlVar.o());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw new cb();
            }
            h(obj, iA, dlVar.e());
            return true;
        }
        Object objF = f();
        int iC = eu.c(iA, 4);
        int i9 = i7 + 1;
        if (i9 >= f15264a) {
            throw new cc("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (dlVar.c() != Integer.MAX_VALUE && r(objF, dlVar, i9)) {
        }
        if (iC != ((ad) dlVar).f15043b) {
            throw new cc("Protocol message end-group tag did not match expected tag.");
        }
        j(obj, iA, g(objF));
        return true;
    }

    public abstract void s();
}
