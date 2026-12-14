package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.ze.bx;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f32829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f32830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f32831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final br f32832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ez f32833e = lw.f40155b;

    public ar(com.google.android.libraries.navigation.internal.aei.a aVar, Executor executor, n nVar, br brVar) {
        this.f32829a = aVar;
        this.f32830b = new bx(executor);
        this.f32831c = nVar;
        this.f32832d = brVar;
    }
}
