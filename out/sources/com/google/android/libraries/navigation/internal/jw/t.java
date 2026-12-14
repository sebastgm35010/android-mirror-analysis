package com.google.android.libraries.navigation.internal.jw;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f27179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hh.d f27180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f27181c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27185g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f27182d = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f27183e = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f27184f = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f27186h = "";

    public t(SharedPreferences sharedPreferences, com.google.android.libraries.navigation.internal.hh.d dVar, f fVar) {
        this.f27179a = sharedPreferences;
        this.f27180b = dVar;
        this.f27181c = fVar;
    }

    static String a() {
        Random random = new Random();
        long jCurrentTimeMillis = System.currentTimeMillis() * 1000;
        com.google.android.libraries.navigation.internal.yw.e eVar = (com.google.android.libraries.navigation.internal.yw.e) com.google.android.libraries.navigation.internal.yw.f.f42065a.q();
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.f fVar = (com.google.android.libraries.navigation.internal.yw.f) eVar.f15117b;
        fVar.f42067b |= 1;
        fVar.f42068c = jCurrentTimeMillis;
        int iNextInt = random.nextInt(16777216) - 536870912;
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.f fVar2 = (com.google.android.libraries.navigation.internal.yw.f) eVar.f15117b;
        fVar2.f42067b |= 2;
        fVar2.f42069d = iNextInt;
        int iNextInt2 = random.nextInt();
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.f fVar3 = (com.google.android.libraries.navigation.internal.yw.f) eVar.f15117b;
        fVar3.f42067b |= 4;
        fVar3.f42070e = iNextInt2;
        return com.google.android.libraries.navigation.internal.js.a.d((com.google.android.libraries.navigation.internal.yw.f) eVar.v());
    }

    public final synchronized void b() {
        this.f27179a.edit().putInt("sequenceId", this.f27183e.get()).putInt("activationId", this.f27182d.get()).putString("previousClientEventId", this.f27185g).putString("baseEventId", this.f27186h).apply();
    }
}
