package com.google.android.libraries.geo.navcore.ui.header.views;

import com.google.android.libraries.navigation.internal.bs.bn;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bn f5494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.tw.g f5495b;

    public l(bn bnVar, com.google.android.libraries.navigation.internal.tw.g gVar) {
        this.f5494a = bnVar;
        this.f5495b = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return this.f5494a.equals(((l) obj).f5494a);
    }
}
