package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends am implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bh f42350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Class f42351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f42352c;

    public c(bh bhVar, Class cls, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bhVar);
        this.f42350a = bhVar;
        this.f42351b = cls;
        this.f42352c = obj;
    }

    public static bh h(bh bhVar, Class cls, com.google.android.libraries.navigation.internal.ya.aa aaVar, Executor executor) {
        b bVar = new b(bhVar, cls, aaVar);
        bhVar.l(bVar, br.b(executor, bVar));
        return bVar;
    }

    public static bh i(bh bhVar, Class cls, t tVar, Executor executor) {
        a aVar = new a(bhVar, cls, tVar);
        bhVar.l(aVar, br.b(executor, aVar));
        return aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bh bhVar = this.f42350a;
        Class cls = this.f42351b;
        Object obj = this.f42352c;
        String strAm = super.am();
        String strN = bhVar != null ? com.google.android.libraries.navigation.internal.b.b.n(bhVar, "inputFuture=[", "], ") : "";
        if (cls == null || obj == null) {
            if (strAm != null) {
                return String.valueOf(strN).concat(strAm);
            }
            return null;
        }
        return strN + "exceptionType=[" + cls.toString() + "], fallback=[" + obj.toString() + "]";
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        o(this.f42350a);
        this.f42350a = null;
        this.f42351b = null;
        this.f42352c = null;
    }

    public abstract Object f(Object obj, Throwable th) throws Exception;

    public abstract void g(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objL;
        bh bhVar = this.f42350a;
        Class cls = this.f42351b;
        Object obj = this.f42352c;
        if (((obj == null) || ((bhVar == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f42350a = null;
        try {
            th = bhVar instanceof com.google.android.libraries.navigation.internal.zf.a ? ((com.google.android.libraries.navigation.internal.zf.a) bhVar).k() : null;
            objL = th == null ? ax.l(bhVar) : null;
        } catch (ExecutionException e7) {
            Throwable cause = e7.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + String.valueOf(bhVar.getClass()) + " threw " + String.valueOf(e7.getClass()) + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            d(objL);
            return;
        }
        if (!cls.isInstance(th)) {
            aC(bhVar);
            return;
        }
        try {
            Object objF = f(obj, th);
            this.f42351b = null;
            this.f42352c = null;
            g(objF);
        } catch (Throwable th2) {
            try {
                bs.a(th2);
                an(th2);
            } finally {
                this.f42351b = null;
                this.f42352c = null;
            }
        }
    }
}
