package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.gt.b f25506a = new com.google.android.libraries.navigation.internal.gt.a("ZwiebackCookieRequirementSatisfied", Boolean.TRUE.toString());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.gt.b f25507b = new com.google.android.libraries.navigation.internal.gt.a("ZwiebackCookieRequirementSatisfied", Boolean.FALSE.toString());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gh.e f25509d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f25508c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f25510e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f25511f = new AtomicInteger(0);

    public ao(com.google.android.libraries.navigation.internal.gh.e eVar) {
        this.f25509d = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final synchronized bh a() {
        by byVar;
        try {
            byVar = new by();
            com.google.android.libraries.navigation.internal.gt.b bVarB = b();
            if (Boolean.parseBoolean((String) ((com.google.android.libraries.navigation.internal.gt.a) bVarB).f25235a)) {
                this.f25511f.incrementAndGet();
                byVar.d(bVarB);
            } else {
                this.f25508c.add(byVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return byVar;
    }

    public final synchronized com.google.android.libraries.navigation.internal.gt.b b() {
        try {
            if (!this.f25510e.getAndSet(true)) {
                this.f25509d.c();
            }
            if (!this.f25509d.d() && this.f25511f.get() != 0) {
                return f25507b;
            }
            return f25506a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            this.f25511f.decrementAndGet();
            if (this.f25509d.d()) {
                Iterator it = this.f25508c.iterator();
                while (it.hasNext()) {
                    ((by) it.next()).d(f25506a);
                    this.f25511f.incrementAndGet();
                }
                this.f25508c.clear();
                return;
            }
            if (this.f25508c.isEmpty()) {
                return;
            }
            ((by) this.f25508c.get(0)).d(f25506a);
            this.f25508c.remove(0);
            this.f25511f.incrementAndGet();
        } catch (Throwable th) {
            throw th;
        }
    }
}
