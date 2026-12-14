package com.google.android.libraries.navigation.internal.po;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.pq.e f32213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List f32214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f32215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f32216d;

    public b(boolean z6, com.google.android.libraries.navigation.internal.pq.e eVar, List list, String str) {
        this.f32216d = z6;
        this.f32213a = eVar;
        this.f32214b = list;
        this.f32215c = str;
    }

    public final boolean a() {
        return (!this.f32216d || this.f32213a == null || this.f32214b == null) ? false : true;
    }
}
