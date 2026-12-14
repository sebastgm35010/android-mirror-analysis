package com.google.android.libraries.navigation.internal.jy;

import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f27275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f27276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f27277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f27278d = new q();

    public t(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aff.a aVar, i iVar) {
        this.f27275a = bVar;
        this.f27276b = aVar;
        this.f27277c = iVar;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public final void a(com.google.android.libraries.navigation.internal.hr.b bVar) {
        com.google.android.libraries.navigation.internal.mz.i.a();
        ?? A = bVar.a(Long.valueOf(this.f27275a.g().toEpochMilli() - TimeUnit.MINUTES.toMillis(((com.google.android.libraries.navigation.internal.ig.aa) this.f27276b).a().f16545f)), Long.valueOf(((com.google.android.libraries.navigation.internal.ig.aa) this.f27276b).a().f16546g));
        lr lrVar = (lr) A;
        int i7 = lrVar.f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            h hVar = (h) A.get(i8);
            this.f27278d.b(hVar.b(), hVar.a());
        }
        int i9 = lrVar.f40144c;
    }
}
