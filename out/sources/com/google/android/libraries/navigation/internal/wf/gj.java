package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aco.ig;

/* JADX INFO: loaded from: classes4.dex */
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ig f38596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38599d;

    public final int a() {
        return this.f38597b - this.f38598c;
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.ya.al.b(this).c("Total Distance", this.f38597b).c("Traveled Distance", a()).c("Remaining Distance", this.f38598c).c("Distance to next Destination", this.f38599d).toString();
    }
}
