package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ck f28831a;

    public cq(ck ckVar) {
        this.f28831a = ckVar;
    }

    public final View a() {
        return this.f28831a.f28817c;
    }

    public final void b() {
        this.f28831a.m();
    }

    public final void c(cs csVar) {
        com.google.android.libraries.navigation.internal.xv.a aVarD = com.google.android.libraries.navigation.internal.xv.d.d("VH.bindModel ", csVar);
        try {
            this.f28831a.q(csVar, 2);
            aVarD.close();
        } catch (Throwable th) {
            try {
                aVarD.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void d() {
        this.f28831a.f28821g.f().b(this);
    }

    public final void e() {
        this.f28831a.q(null, 2);
    }
}
