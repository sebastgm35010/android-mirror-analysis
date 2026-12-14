package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends am implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bh f42390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f42391b;

    public j(bh bhVar, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bhVar);
        this.f42390a = bhVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        this.f42391b = obj;
    }

    public static bh h(bh bhVar, com.google.android.libraries.navigation.internal.ya.aa aaVar, Executor executor) {
        i iVar = new i(bhVar, aaVar);
        bhVar.l(iVar, br.b(executor, iVar));
        return iVar;
    }

    public static bh i(bh bhVar, t tVar, Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        h hVar = new h(bhVar, tVar);
        bhVar.l(hVar, br.b(executor, hVar));
        return hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bh bhVar = this.f42390a;
        Object obj = this.f42391b;
        String strAm = super.am();
        String strN = bhVar != null ? com.google.android.libraries.navigation.internal.b.b.n(bhVar, "inputFuture=[", "], ") : "";
        if (obj == null) {
            if (strAm != null) {
                return String.valueOf(strN).concat(strAm);
            }
            return null;
        }
        return strN + "function=[" + obj.toString() + "]";
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        o(this.f42390a);
        this.f42390a = null;
        this.f42391b = null;
    }

    public abstract Object f(Object obj, Object obj2) throws Exception;

    public abstract void g(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        bh bhVar = this.f42390a;
        Object obj = this.f42391b;
        if ((isCancelled() | (bhVar == null)) || (obj == null)) {
            return;
        }
        this.f42390a = null;
        if (bhVar.isCancelled()) {
            aC(bhVar);
            return;
        }
        try {
            try {
                Object objF = f(obj, ax.l(bhVar));
                this.f42391b = null;
                g(objF);
            } catch (Throwable th) {
                try {
                    bs.a(th);
                    an(th);
                } finally {
                    this.f42391b = null;
                }
            }
        } catch (Error e7) {
            an(e7);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e8) {
            an(e8.getCause());
        } catch (Exception e9) {
            an(e9);
        }
    }
}
