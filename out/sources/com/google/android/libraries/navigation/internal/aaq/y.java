package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8185a = "y";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Bitmap.Config f8186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final x f8187c;

    public y(@NonNull Bitmap.Config config) {
        x xVar = x.f8184a;
        com.google.android.libraries.navigation.internal.aad.s.b(true, "paintTextSizePx[%s] <= 0", Float.valueOf(50.0f));
        com.google.android.libraries.navigation.internal.aad.s.b(true, "outlineWidthPx[%s] <= 0", Float.valueOf(1.5f));
        com.google.android.libraries.navigation.internal.aad.s.k(config, "bitmapConfig");
        this.f8186b = config;
        this.f8187c = xVar;
    }
}
