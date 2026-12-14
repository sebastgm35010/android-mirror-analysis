package com.google.android.libraries.navigation.internal.aaq;

import android.opengl.GLES20;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8053a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final a f8054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final a f8055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final a f8056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final e f8059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final b f8060h;

    public f(@NonNull float[] fArr, @NonNull short[] sArr, @NonNull float[] fArr2, int i7) {
        e eVar = e.f8045a;
        b bVar = b.f8036a;
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "glShaderProgramHandle");
        this.f8057e = i7;
        this.f8058f = 12;
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8059g = eVar;
        this.f8060h = bVar;
        this.f8054b = eVar.c("vPosition", b(fArr), 3);
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(24).order(ByteOrder.nativeOrder()).asShortBuffer();
        shortBufferAsShortBuffer.put(sArr);
        shortBufferAsShortBuffer.position(0);
        com.google.android.libraries.navigation.internal.aad.s.k(shortBufferAsShortBuffer, "shortBuffer");
        int iA = eVar.a();
        GLES20.glBindBuffer(34962, iA);
        b bVar2 = eVar.f8052d;
        int iCapacity = shortBufferAsShortBuffer.capacity();
        bVar2.c(iCapacity + iCapacity, shortBufferAsShortBuffer);
        GLES20.glBindBuffer(34962, 0);
        this.f8055c = new a("indexBuffer", iA, 5123, 1);
        this.f8056d = eVar.c("vColor", b(fArr2), 4);
    }

    @NonNull
    private final FloatBuffer b(@NonNull float[] fArr) {
        FloatBuffer floatBufferF = this.f8059g.f(fArr.length * 4);
        floatBufferF.put(fArr);
        floatBufferF.position(0);
        return floatBufferF;
    }

    public final void a(@NonNull float[] fArr, @NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.s.a(true, "mvp.length != 4*4 : 16");
        com.google.android.libraries.navigation.internal.aad.s.k(str, "debugStr");
        com.google.android.libraries.navigation.internal.aad.p.f(f8053a, 2);
        GLES20.glUseProgram(this.f8057e);
        this.f8059g.g(this.f8057e, this.f8054b);
        this.f8059g.g(this.f8057e, this.f8056d);
        GLES20.glBindBuffer(34963, this.f8055c.f8033b);
        this.f8060h.j(GLES20.glGetUniformLocation(this.f8057e, "uMVPMatrix"), fArr);
        this.f8060h.f(12, this.f8055c.f8034c);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
    }
}
