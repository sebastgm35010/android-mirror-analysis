package com.google.android.libraries.navigation.internal.aaq;

import android.opengl.GLES20;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.aj;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8061a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final e f8066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public a f8068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public a f8069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public a f8070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f8071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final char[] f8072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private final String f8073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private final b f8074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final FloatBuffer f8075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FloatBuffer f8076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final CharBuffer f8077q;

    public g(@NonNull String str, int i7, int i8) {
        e eVar = e.f8045a;
        b bVar = b.f8036a;
        com.google.android.libraries.navigation.internal.aad.s.k(str, "debugName");
        this.f8073m = str;
        Integer numValueOf = Integer.valueOf(i7);
        com.google.android.libraries.navigation.internal.aad.s.g(i7, 1, 65536, String.format("widthQuads[%s] must be <= %s", numValueOf, 65536));
        this.f8062b = i7;
        Integer numValueOf2 = Integer.valueOf(i8);
        com.google.android.libraries.navigation.internal.aad.s.g(i8, 1, 65536, String.format("heightQuads[%s] must be <= %s", numValueOf2, 65536));
        this.f8063c = i8;
        int i9 = i7 + 1;
        this.f8064d = i9;
        int i10 = i8 + 1;
        this.f8065e = i10;
        String str2 = String.format("[%s x %s] quads size exceeds %s vertex limit", numValueOf, numValueOf2, 65536);
        int i11 = 0;
        com.google.android.libraries.navigation.internal.aad.s.a(((long) i9) * ((long) i10) < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, str2);
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8066f = eVar;
        this.f8074n = bVar;
        int i12 = i9 * i10;
        this.f8075o = eVar.f(i12 * 12);
        this.f8076p = eVar.f(i12 * 8);
        int i13 = i7 * i8 * 6;
        this.f8077q = ByteBuffer.allocateDirect(i13 + i13).order(ByteOrder.nativeOrder()).asCharBuffer();
        float[] fArr = new float[i12 * 3];
        this.f8071k = fArr;
        char[] cArr = new char[i13];
        this.f8072l = cArr;
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(cArr, (char) 0);
        this.f8067g = false;
        this.f8068h = null;
        this.f8069i = null;
        this.f8070j = null;
        int i14 = 0;
        while (i14 < i8) {
            for (int i15 = i11; i15 < i7; i15++) {
                int i16 = this.f8064d;
                int i17 = (i14 * i16) + i15;
                int i18 = i17 + 1;
                int i19 = i16 + i17;
                int i20 = i19 + 1;
                int i21 = ((i14 * i7) + i15) * 6;
                char c7 = (char) i17;
                this.f8077q.put(i21, c7);
                int i22 = i21 + 1;
                char c8 = (char) i18;
                this.f8077q.put(i22, c8);
                int i23 = i21 + 2;
                char c9 = (char) i19;
                this.f8077q.put(i23, c9);
                int i24 = i21 + 3;
                this.f8077q.put(i24, c8);
                int i25 = i21 + 4;
                this.f8077q.put(i25, c9);
                int i26 = i21 + 5;
                char c10 = (char) i20;
                this.f8077q.put(i26, c10);
                char[] cArr2 = this.f8072l;
                cArr2[i21] = c7;
                cArr2[i22] = c8;
                cArr2[i23] = c9;
                cArr2[i24] = c8;
                cArr2[i25] = c9;
                cArr2[i26] = c10;
            }
            i14++;
            i11 = 0;
        }
    }

    public static int a(@NonNull String str, @NonNull e eVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(str, "tag");
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        return eVar.b(str, "uniform   mat4  uMVPMatrix; attribute vec3  vPosition; attribute vec2  a_texCoord; varying   vec2  v_texCoord; void main() {   gl_Position = uMVPMatrix * vec4(vPosition,1);   v_texCoord = a_texCoord; }", "precision mediump float; uniform sampler2D u_Texture; uniform float     alpha; varying vec2      v_texCoord; void main() {   gl_FragColor = texture2D(u_Texture, v_texCoord);   gl_FragColor.a *= alpha; }");
    }

    public final void b() {
        if (this.f8067g) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8061a, 6);
            return;
        }
        try {
            this.f8068h = this.f8066f.c("vPosition", this.f8075o, 3);
            this.f8069i = this.f8066f.c("a_texCoord", this.f8076p, 2);
            e eVar = this.f8066f;
            CharBuffer charBuffer = this.f8077q;
            com.google.android.libraries.navigation.internal.aad.s.k(charBuffer, "charBuffer");
            int iA = eVar.a();
            GLES20.glBindBuffer(34962, iA);
            b bVar = eVar.f8052d;
            int iCapacity = charBuffer.capacity();
            bVar.c(iCapacity + iCapacity, charBuffer);
            GLES20.glBindBuffer(34962, 0);
            this.f8070j = new a("indexBuffer", iA, 5123, 6);
            this.f8067g = true;
        } catch (IllegalArgumentException e7) {
            throw new IllegalStateException(String.format("%s.glUploadBuffers() failed to acquire a glHandle", this.f8073m), e7);
        }
    }

    public final void c(int i7) {
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "shaderProgramHandle");
        if (!this.f8067g) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8061a, 6);
            return;
        }
        this.f8066f.g(i7, this.f8068h);
        this.f8066f.g(i7, this.f8069i);
        GLES20.glBindBuffer(34963, this.f8070j.f8033b);
    }

    public final void d() {
        if (!this.f8067g) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8061a, 6);
        } else {
            this.f8074n.f(this.f8062b * this.f8063c * 6, this.f8070j.f8034c);
        }
    }

    public final void e(int i7, int i8, float f7, float f8, float f9, float f10, float f11) {
        String str = f8061a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 2);
        Integer numValueOf = Integer.valueOf(i7);
        int i9 = this.f8064d;
        com.google.android.libraries.navigation.internal.aad.s.g(i7, 0, i9 - 1, String.format("i[%s] must be within [0,%s)", numValueOf, Integer.valueOf(i9)));
        Integer numValueOf2 = Integer.valueOf(i8);
        int i10 = this.f8065e;
        com.google.android.libraries.navigation.internal.aad.s.g(i8, 0, i10 - 1, String.format("j[%s] must be within [0,%s)", numValueOf2, Integer.valueOf(i10)));
        if (this.f8067g) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 6);
            return;
        }
        int i11 = (i8 * this.f8064d) + i7;
        int i12 = i11 * 3;
        this.f8075o.put(i12, f7);
        int i13 = i12 + 1;
        this.f8075o.put(i13, f8);
        int i14 = i12 + 2;
        this.f8075o.put(i14, f9);
        float[] fArr = this.f8071k;
        fArr[i12] = f7;
        fArr[i13] = f8;
        fArr[i14] = f9;
        int i15 = i11 + i11;
        this.f8076p.put(i15, f10);
        this.f8076p.put(i15 + 1, f11);
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("debugName", this.f8073m);
        aj ajVarE = ajVarF.c("widthQuads", this.f8062b).c("heightQuads", this.f8063c).e("isGLUploaded", this.f8067g);
        ajVarE.g("vertexChannelInfo", this.f8068h);
        ajVarE.g("texCoordChannelInfo", this.f8069i);
        ajVarE.g("indexChannelInfo", this.f8070j);
        return ajVarE.toString();
    }
}
