package com.google.android.libraries.navigation.internal.uy;

import android.content.Intent;
import com.google.android.libraries.navigation.internal.acv.al;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rt.b f37800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.so.e f37801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f37805f;

    public a(com.google.android.libraries.navigation.internal.rt.b bVar, com.google.android.libraries.navigation.internal.so.e eVar) {
        this.f37800a = bVar;
        this.f37801b = eVar;
    }

    private final void h() {
        this.f37800a.a(new com.google.android.libraries.navigation.internal.rt.d(com.google.android.libraries.navigation.internal.rt.c.a(com.google.android.libraries.navigation.internal.rz.d.d(al.DRIVE))));
        j(true, false);
    }

    private final void i() {
        if (!this.f37804e && (this.f37802c || this.f37805f)) {
            if (this.f37803d) {
                return;
            }
            h();
        } else if (this.f37803d) {
            this.f37800a.b(false);
            j(false, false);
        }
    }

    private final void j(boolean z6, boolean z7) {
        this.f37803d = z6;
        this.f37804e = z7;
    }

    public final synchronized void a() {
        this.f37802c = false;
        i();
    }

    public final synchronized void b() {
        this.f37802c = true;
        i();
    }

    public final synchronized void c() {
        this.f37805f = true;
        i();
    }

    public final synchronized void d() {
        this.f37805f = false;
        i();
    }

    public final synchronized void e(com.google.android.libraries.navigation.internal.rt.d dVar, Intent intent) {
        if (intent != null) {
            try {
                this.f37801b.f35966c = intent;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f37800a.a(dVar);
        j(false, true);
    }

    public final synchronized void f() {
        if (!this.f37802c && !this.f37805f) {
            if (this.f37804e) {
                this.f37800a.b(true);
                j(false, false);
                return;
            }
            return;
        }
        h();
    }

    public final boolean g() {
        return this.f37803d;
    }
}
