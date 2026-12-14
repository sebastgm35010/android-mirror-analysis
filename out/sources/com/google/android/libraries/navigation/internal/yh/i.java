package com.google.android.libraries.navigation.internal.yh;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class i extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f40393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f40394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final boolean f40395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f40396d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicLong f40397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f40398g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.yg.j f40399e;

    static {
        String str = Build.FINGERPRINT;
        f40393a = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f40394b = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f40395c = "eng".equals(str3) || "userdebug".equals(str3);
        f40396d = new AtomicReference();
        f40397f = new AtomicLong();
        f40398g = new ConcurrentLinkedQueue();
    }

    public i(String str) {
        super(str);
        if (f40393a || f40394b) {
            this.f40399e = new b().a(a());
        } else {
            if (!f40395c) {
                this.f40399e = null;
                return;
            }
            k kVar = m.f40415c;
            String str2 = kVar.f40402a;
            this.f40399e = new k(kVar.f40403b, Level.OFF, kVar.f40404c, kVar.f40405d).a(a());
        }
    }

    public static void e() {
        while (true) {
            h hVar = (h) f40398g.poll();
            if (hVar == null) {
                return;
            }
            f40397f.getAndDecrement();
            com.google.android.libraries.navigation.internal.yg.f fVar = hVar.f40392b;
            com.google.android.libraries.navigation.internal.yg.j jVar = hVar.f40391a;
            if (fVar.C() || jVar.d(fVar.m())) {
                jVar.c(fVar);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yh.a, com.google.android.libraries.navigation.internal.yg.j
    public final void b(RuntimeException runtimeException, com.google.android.libraries.navigation.internal.yg.f fVar) {
        if (this.f40399e != null) {
            this.f40399e.b(runtimeException, fVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    @SuppressLint({"LongLogTag"})
    public final void c(com.google.android.libraries.navigation.internal.yg.f fVar) {
        if (this.f40399e != null) {
            this.f40399e.c(fVar);
            return;
        }
        if (f40397f.incrementAndGet() > 20) {
            f40398g.poll();
        }
        f40398g.offer(new h(this, fVar));
        if (this.f40399e != null) {
            e();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final boolean d(Level level) {
        return this.f40399e == null || this.f40399e.d(level);
    }
}
