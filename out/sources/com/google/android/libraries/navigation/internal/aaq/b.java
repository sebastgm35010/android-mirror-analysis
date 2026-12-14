package com.google.android.libraries.navigation.internal.aaq;

import android.opengl.GLES20;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8036a = new b();

    private b() {
    }

    public final void a() {
        GLES20.glActiveTexture(33984);
    }

    public final void b(int i7) {
        GLES20.glBindTexture(3553, i7);
    }

    public final void c(int i7, Buffer buffer) {
        GLES20.glBufferData(34962, i7, buffer, 35044);
    }

    public final void d(int i7, int[] iArr) {
        GLES20.glDeleteTextures(i7, iArr, 0);
    }

    public final void e() {
        GLES20.glDepthMask(false);
    }

    public final void f(int i7, int i8) {
        GLES20.glDrawElements(4, i7, i8, 0);
    }

    public final void g(int i7, int[] iArr) {
        GLES20.glGenTextures(i7, iArr, 0);
    }

    public final void h(int i7, float f7) {
        GLES20.glTexParameterf(3553, i7, f7);
    }

    public final void i(int i7) {
        GLES20.glUniform1i(i7, 0);
    }

    public final void j(int i7, float[] fArr) {
        GLES20.glUniformMatrix4fv(i7, 1, false, fArr, 0);
    }
}
