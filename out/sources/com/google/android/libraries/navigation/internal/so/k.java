package com.google.android.libraries.navigation.internal.so;

import android.content.Intent;
import com.google.android.libraries.navigation.internal.nh.t;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.sp.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f35972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f35973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f35974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f35975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f35976e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35979h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.az.a f35983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rn.a f35984m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f35980i = new g(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f35981j = new j(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f35982k = new h(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f35977f = new i(this);

    public k(com.google.android.libraries.navigation.internal.az.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.rn.a aVar2, Executor executor, c cVar, p pVar) {
        this.f35983l = aVar;
        this.f35972a = eVar;
        this.f35973b = fVar;
        this.f35984m = aVar2;
        this.f35976e = executor;
        this.f35974c = pVar;
        this.f35975d = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sp.a
    public final boolean a(Intent intent) {
        p pVar = this.f35974c;
        if (intent.hasExtra("declinesuggestion")) {
            com.google.android.libraries.navigation.internal.ua.d dVar = pVar.f36011p;
            if (dVar != null) {
                pVar.b(dVar.o(), false);
                return true;
            }
        } else {
            if (!intent.hasExtra("acceptsuggestion")) {
                return false;
            }
            com.google.android.libraries.navigation.internal.ua.d dVar2 = pVar.f36011p;
            if (dVar2 instanceof com.google.android.libraries.navigation.internal.ua.a) {
                pVar.b(((com.google.android.libraries.navigation.internal.ua.a) dVar2).e(), true);
                return true;
            }
        }
        return true;
    }
}
