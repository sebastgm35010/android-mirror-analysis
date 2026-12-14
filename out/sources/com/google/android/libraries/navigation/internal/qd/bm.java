package com.google.android.libraries.navigation.internal.qd;

import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
final class bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.aq f33413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.bp f33416e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.bb f33417f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.za.e f33418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ez f33419h;

    public bm(int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar, String str, String str2, com.google.android.libraries.navigation.internal.za.e eVar, ez ezVar) {
        this.f33412a = i7;
        this.f33413b = aqVar;
        this.f33414c = str;
        this.f33415d = str2;
        this.f33418g = eVar;
        this.f33419h = ezVar;
    }

    public final com.google.android.libraries.navigation.internal.ps.v a() {
        com.google.android.libraries.navigation.internal.ps.bb bbVar;
        com.google.android.libraries.navigation.internal.za.e eVar;
        ez ezVar;
        com.google.android.libraries.navigation.internal.ps.bp bpVar = this.f33416e;
        if (bpVar == null || (bbVar = this.f33417f) == null || (eVar = this.f33418g) == null || (ezVar = this.f33419h) == null) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.ps.v(this.f33412a, this.f33413b, bpVar, bbVar, eVar, ezVar);
    }
}
