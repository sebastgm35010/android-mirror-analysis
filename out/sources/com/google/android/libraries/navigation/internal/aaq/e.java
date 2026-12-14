package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.GLUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.Data;
import com.google.android.libraries.navigation.internal.aad.ad;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f8052d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f8045a = new e(b.f8036a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal f8048e = new ad();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal f8049f = new ad();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f8050g = new ad();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f8051h = new ad();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f8046b = new ad();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f8047c = new ad();

    @VisibleForTesting
    public e(@NonNull b bVar) {
        this.f8052d = bVar;
    }

    @Nullable
    @VisibleForTesting
    static String e(int i7) {
        if (i7 == 0) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(i7);
        return String.format("*** GlError *** #%s|0x%x: %s", numValueOf, numValueOf, GLU.gluErrorString(i7));
    }

    @VisibleForTesting
    static final int k(@NonNull String str, int i7, @NonNull String str2) {
        com.google.android.libraries.navigation.internal.aad.s.k(str, "tag");
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        int iGlCreateShader = GLES20.glCreateShader(i7);
        GLES20.glShaderSource(iGlCreateShader, str2);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = (int[]) f8050g.get();
        iArr[0] = 0;
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
            return iGlCreateShader;
        }
        IllegalStateException illegalStateException = new IllegalStateException(String.format("glCompileShader() FAILED[%s]: %s", Integer.valueOf(iArr[0]), GLES20.glGetShaderInfoLog(iGlCreateShader)));
        com.google.android.libraries.navigation.internal.aad.p.f(str, 6);
        throw illegalStateException;
    }

    public final int a() {
        int[] iArr = (int[]) f8048e.get();
        iArr[0] = 0;
        GLES20.glGenBuffers(1, iArr, 0);
        return iArr[0];
    }

    public final int b(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        com.google.android.libraries.navigation.internal.aad.s.k(str, "tag");
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        int iK = k(str, 35633, str2);
        int iK2 = k(str, 35632, str3);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iK);
        GLES20.glAttachShader(iGlCreateProgram, iK2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = (int[]) f8051h.get();
        iArr[0] = 0;
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
            return iGlCreateProgram;
        }
        IllegalStateException illegalStateException = new IllegalStateException(String.format("glLinkProgram() FAILED[%s]: %s", Integer.valueOf(iArr[0]), GLES20.glGetProgramInfoLog(iGlCreateProgram)));
        com.google.android.libraries.navigation.internal.aad.p.f(str, 6);
        throw illegalStateException;
    }

    @NonNull
    public final a c(@NonNull String str, @NonNull FloatBuffer floatBuffer, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.k(floatBuffer, "floatBuffer");
        int iA = a();
        GLES20.glBindBuffer(34962, iA);
        this.f8052d.c(floatBuffer.capacity() * 4, floatBuffer);
        GLES20.glBindBuffer(34962, 0);
        return new a(str, iA, 5126, i7);
    }

    @Nullable
    public final String d() {
        return e(GLES20.glGetError());
    }

    @NonNull
    public final FloatBuffer f(int i7) {
        return ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public final void g(int i7, @NonNull a aVar) {
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "shaderProgram");
        com.google.android.libraries.navigation.internal.aad.s.k(aVar, "info");
        GLES20.glBindBuffer(34962, aVar.f8033b);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i7, aVar.f8032a);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, aVar.f8035d, aVar.f8034c, false, 0, 0);
    }

    public final void h(@NonNull a aVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(aVar, "glChannelInfo");
        int[] iArr = (int[]) f8049f.get();
        iArr[0] = aVar.f8033b;
        GLES20.glDeleteBuffers(1, iArr, 0);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0043  */
    public final void i(int i7, @NonNull Bitmap bitmap) {
        com.google.android.libraries.navigation.internal.aad.s.k(bitmap, "bitmap");
        int i8 = 1;
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "glTextureHandle");
        this.f8052d.b(i7);
        this.f8052d.h(10241, 9728.0f);
        this.f8052d.h(Data.MAX_DATA_BYTES, 9729.0f);
        this.f8052d.h(10242, 33071.0f);
        this.f8052d.h(10243, 33071.0f);
        ThreadLocal threadLocal = com.google.android.libraries.navigation.internal.aad.k.f6109a;
        Bitmap.Config config = bitmap.getConfig();
        if (config != null) {
            int i9 = com.google.android.libraries.navigation.internal.aad.i.f6107a[config.ordinal()];
            if (i9 != 1) {
                i8 = 2;
                if (i9 != 2 && i9 != 3) {
                    i8 = 4;
                }
            }
        } else {
            i8 = 4;
        }
        int[] iArr = (int[]) com.google.android.libraries.navigation.internal.aad.k.f6109a.get();
        iArr[0] = 0;
        GLES20.glGetIntegerv(3317, iArr, 0);
        int i10 = iArr[0];
        if (i8 != i10) {
            com.google.android.libraries.navigation.internal.aad.j.a(i8);
        }
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        if (i8 != i10) {
            com.google.android.libraries.navigation.internal.aad.j.a(i10);
        }
    }

    public final void j(@NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.s.k(str, "TAG");
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            while (iGlGetError != 0) {
                if (com.google.android.libraries.navigation.internal.aad.p.f(str, 6)) {
                    e(iGlGetError);
                }
                iGlGetError = GLES20.glGetError();
            }
        }
    }
}
