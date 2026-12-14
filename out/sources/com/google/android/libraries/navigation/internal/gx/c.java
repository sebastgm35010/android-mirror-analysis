package com.google.android.libraries.navigation.internal.gx;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gt.e;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.gz.l;
import com.google.android.libraries.navigation.internal.gz.m;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f25426b;

    public c(com.google.android.libraries.navigation.internal.aei.a aVar, Executor executor) {
        this.f25425a = aVar;
        this.f25426b = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.m
    public final l a(cy cyVar, aj ajVar, e eVar) {
        return new b(cyVar, eVar, this.f25425a, ajVar, this.f25426b);
    }
}
