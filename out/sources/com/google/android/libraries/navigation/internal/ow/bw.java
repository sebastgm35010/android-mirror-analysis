package com.google.android.libraries.navigation.internal.ow;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.nu.x f30457e = new bv();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.ya.an f30458a = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.nu.w f30459b = new com.google.android.libraries.navigation.internal.nu.w() { // from class: com.google.android.libraries.navigation.internal.ow.bu
        @Override // com.google.android.libraries.navigation.internal.nu.w
        public final com.google.android.libraries.navigation.internal.nu.aq a(List list, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
            return null;
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.nu.x f30460c = f30457e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int[] f30461d = new int[0];

    public final synchronized void a(com.google.android.libraries.navigation.internal.nu.w wVar) {
        this.f30459b = wVar;
    }

    public final synchronized void b(com.google.android.libraries.navigation.internal.nu.x xVar) {
        this.f30460c = xVar;
    }

    public final synchronized void c(int[] iArr) {
        this.f30461d = iArr;
    }
}
