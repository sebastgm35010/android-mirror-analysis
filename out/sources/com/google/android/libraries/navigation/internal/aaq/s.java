package com.google.android.libraries.navigation.internal.aaq;

import android.opengl.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final float[] f8143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final float[] f8144c;

    public s(@NonNull com.google.android.libraries.navigation.internal.aar.j jVar, @NonNull String str, int i7, @NonNull float[] fArr) {
        com.google.android.libraries.navigation.internal.aad.s.k(jVar, "label");
        com.google.android.libraries.navigation.internal.aad.s.k(str, "fullText");
        this.f8142a = i7;
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "glTextureHandle");
        com.google.android.libraries.navigation.internal.aad.s.k(fArr, "model2worldMatrix");
        this.f8143b = fArr;
        int length = fArr.length;
        com.google.android.libraries.navigation.internal.aad.s.a(length == 16, String.format("model2worldMatrix.length:%s", Integer.valueOf(length)));
        float[] fArr2 = new float[16];
        this.f8144c = fArr2;
        Matrix.setIdentityM(fArr2, 0);
    }
}
