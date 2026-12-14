package com.google.android.libraries.geo.mapcore.renderer.jni;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes4.dex */
public final class RendererJni {
    public static void a(int i7, int i8, float[] fArr) {
        GLES20.glUniform4fv(i7, i8, fArr, 0);
    }
}
