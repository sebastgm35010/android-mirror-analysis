package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.nu.au;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f33864a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qs.r");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f33865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f33866c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f33867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ou.a f33868e;

    public r(int i7, au auVar, com.google.android.libraries.navigation.internal.ou.a aVar) {
        this.f33865b = new o(i7, auVar);
        this.f33868e = aVar;
    }

    public final j a(i iVar, k kVar) {
        int iA;
        synchronized (this) {
            this.f33866c.add(kVar);
            iA = this.f33865b.a(iVar);
            this.f33867d = null;
        }
        return new j(iA);
    }

    @Override // com.google.android.libraries.navigation.internal.qs.s
    public final synchronized l b() {
        try {
            if (this.f33867d == null) {
                List list = this.f33866c;
                this.f33867d = new n(er.o(list), this.f33868e);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33867d.a();
    }

    @Override // com.google.android.libraries.navigation.internal.qs.s
    public final p c() {
        return this.f33865b.c();
    }
}
