package com.google.android.libraries.navigation.internal.bp;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
final class av implements com.google.android.libraries.navigation.internal.ya.aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ double f20659a;

    public av(double d7) {
        this.f20659a = d7;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Rect rect = (Rect) obj;
        double dWidth = ((double) rect.width()) / ((double) rect.height());
        double d7 = this.f20659a;
        return Double.valueOf(d7 < dWidth ? d7 / dWidth : dWidth / d7);
    }
}
