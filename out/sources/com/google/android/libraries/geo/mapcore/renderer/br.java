package com.google.android.libraries.geo.mapcore.renderer;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import androidx.work.Data;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;

/* JADX INFO: loaded from: classes4.dex */
public class br {
    private float A;
    private final long B;
    private ByteBuffer C;
    private final SparseArray D;
    private int E;
    private int F;
    private int G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bs f4659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bs f4660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f4661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f4664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bs f4665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public fb f4666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bs[] f4667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f4669o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Resources f4670r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f4677y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f4678z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4655q = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.renderer.br");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f4653a = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f4654p = bq.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4656b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4657c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4658d = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4671s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4672t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4673u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4674v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4675w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f4676x = -1;

    public br(Resources resources, long j7) {
        bs bsVar = bs.f4679a;
        this.f4659e = bsVar;
        this.f4660f = bsVar;
        this.f4662h = false;
        this.f4664j = new int[]{0, 0, 0, 0};
        this.C = ByteBuffer.allocateDirect(4096).order(ByteOrder.nativeOrder());
        this.F = 1;
        this.D = new SparseArray();
        this.G = 1;
        this.f4668n = 0;
        this.E = -1;
        this.f4669o = new HashMap();
        com.google.android.libraries.navigation.internal.ya.ar.q(resources);
        this.f4670r = resources;
        this.f4661g = new boolean[bp.a().f4648f];
        this.f4667m = new bs[8];
        for (int i7 = 0; i7 < 8; i7++) {
            this.f4667m[i7] = bs.f4679a;
        }
        this.B = j7;
    }

    public static final void S(int i7, int i8, int[] iArr) {
        GLES20.glUniform4iv(i7, i8, iArr, 0);
    }

    public static final void T(int i7, float[] fArr) {
        GLES20.glUniformMatrix3fv(i7, 1, false, fArr, 0);
    }

    public static final void U(int i7, float[] fArr) {
        GLES20.glUniformMatrix4fv(i7, 1, false, fArr, 0);
    }

    public static final void V(float[] fArr) {
        GLES20.glVertexAttrib4fv(2, fArr, 0);
    }

    public static final void X(int i7, int i8, Bitmap bitmap) {
        GLUtils.texSubImage2D(3553, 0, i7, i8, bitmap);
    }

    private static String Z(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        Scanner scanner = new Scanner(str);
        int i7 = 1;
        while (scanner.hasNextLine()) {
            sb.append(String.format(Locale.US, "%03d", Integer.valueOf(i7)));
            sb.append(": ");
            sb.append(scanner.nextLine());
            sb.append("\n");
            i7++;
        }
        return sb.toString();
    }

    private final ByteBuffer aa(int i7) {
        if (i7 > this.B) {
            return ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder());
        }
        int iCapacity = this.C.capacity();
        if (iCapacity < i7) {
            while (i7 > iCapacity) {
                iCapacity += iCapacity;
            }
            this.C = ByteBuffer.allocateDirect(iCapacity).order(ByteOrder.nativeOrder());
        }
        return this.C;
    }

    private static void ab(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String strConcat = str.concat("\n");
        while (iGlGetError != 0) {
            strConcat = strConcat + "Error code: " + iGlGetError + "\n";
            iGlGetError = GLES20.glGetError();
        }
        new RuntimeException(strConcat);
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1287)).p("GlContext error");
    }

    private final ByteBuffer ac(float[] fArr, int i7) {
        ByteBuffer byteBufferAa = aa(i7 * 4);
        byteBufferAa.asFloatBuffer().put(fArr, 0, i7);
        byteBufferAa.rewind();
        return byteBufferAa;
    }

    public final void A() {
        k(bs.f4679a);
    }

    public final boolean B() {
        return this.f4656b != -1;
    }

    public final void C(int i7, bs bsVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bsVar);
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (this.f4667m[i8] != bsVar) {
            if (this.G != i7) {
                GLES20.glActiveTexture(33983 + i7);
                this.G = i7;
            }
            GLES20.glBindTexture(3553, bsVar.f4682d);
            this.f4667m[i8] = bsVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public final void D(int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i7 - 1;
        if (i14 != 0) {
            i9 = 9729;
            if (i14 != 1) {
                i9 = 9987;
                i10 = 9729;
            }
            i11 = i8 - 1;
            i12 = 33071;
            if (i11 != 0) {
                i13 = 10497;
                if (i11 != 1) {
                    i12 = 10497;
                } else if (i11 == 2) {
                    i13 = 33071;
                    i12 = 10497;
                }
            } else {
                i13 = 33071;
            }
            GLES20.glTexParameteri(3553, 10241, i9);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, i10);
            GLES20.glTexParameteri(3553, 10242, i12);
            GLES20.glTexParameteri(3553, 10243, i13);
            if (i7 == 3) {
                GLES20.glGenerateMipmap(3553);
            }
        }
        i9 = 9728;
        i10 = i9;
        i11 = i8 - 1;
        i12 = 33071;
        if (i11 != 0) {
            i13 = 10497;
            if (i11 != 1) {
                i12 = 10497;
            } else if (i11 == 2) {
                i13 = 33071;
                i12 = 10497;
            }
        } else {
            i13 = 33071;
        }
        GLES20.glTexParameteri(3553, 10241, i9);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, i10);
        GLES20.glTexParameteri(3553, 10242, i12);
        GLES20.glTexParameteri(3553, 10243, i13);
        if (i7 == 3) {
            GLES20.glGenerateMipmap(3553);
        }
    }

    public final void E(bs bsVar, int i7, int i8, int i9, int i10) {
        bs bsVar2 = this.f4667m[0];
        C(1, bsVar);
        GLES20.glTexImage2D(3553, 0, 6408, i7, i8, 0, 6408, 5121, null);
        D(i9, i10);
        C(1, bsVar2);
        bsVar.f4683e = i7 * i8 * 4;
    }

    public final void F(bs bsVar, int i7, int i8, int i9, int i10, int i11, ByteBuffer byteBuffer) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bsVar);
        bs bsVar2 = this.f4667m[0];
        C(1, bsVar);
        GLES20.glTexImage2D(3553, 0, i7, i8, i9, 0, i7, 5121, byteBuffer);
        D(i10, i11);
        C(1, bsVar2);
        bsVar.f4683e = i8 * i9 * 4;
    }

    public final ByteBuffer G(byte[] bArr, int i7) {
        ByteBuffer byteBufferAa = aa(i7);
        byteBufferAa.put(bArr, 0, i7);
        byteBufferAa.rewind();
        return byteBufferAa;
    }

    public final ByteBuffer H(int[] iArr, int i7) {
        ByteBuffer byteBufferAa = aa(i7 * 4);
        byteBufferAa.asIntBuffer().put(iArr, 0, i7);
        byteBufferAa.rewind();
        return byteBufferAa;
    }

    public final ByteBuffer I(short[] sArr, int i7) {
        ByteBuffer byteBufferAa = aa(i7 + i7);
        byteBufferAa.asShortBuffer().put(sArr, 0, i7);
        byteBufferAa.rewind();
        return byteBufferAa;
    }

    public final bs J(String str, int i7) {
        bs bsVar = new bs(i7);
        bsVar.a(null, this.f4665k);
        this.f4665k = bsVar;
        return bsVar;
    }

    public final void K(float[] fArr, int i7, int i8) {
        if (!B()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f4655q.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1288)).p("Started frame before we created our EGL context");
        }
        ab("Unknown GL error(s) in frameStart:");
        this.f4663i = false;
        com.google.android.libraries.navigation.internal.ya.ar.k(!this.f4662h);
        this.f4662h = true;
        GLES20.glDisable(3089);
        GLES20.glColorMask(true, true, true, true);
        GLES20.glDepthMask(true);
        GLES20.glStencilMask(-1);
        GLES20.glClearColor(fArr[0], fArr[1], fArr[2], fArr[3]);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClearStencil(0);
        GLES20.glClear(17664);
        GLES20.glViewport(0, 0, i7, i8);
        p();
    }

    public final void L(float[] fArr, int i7) {
        s(34962, i7 * 4, ac(fArr, i7), 35044);
    }

    public final void M(int i7, int[] iArr, int i8) {
        s(34962, i8 * 4, H(iArr, i8), 35044);
    }

    public final void N(short[] sArr, int i7, int i8) {
        s(34963, i7 + i7, I(sArr, i7), i8);
    }

    public final void O(int i7, int i8, float[] fArr, int i9) {
        GLES20.glBufferSubData(i7, i8, i9 * 4, ac(fArr, i9));
    }

    public final void P(int i7, int i8) {
        GLES20.glDrawArrays(i7, 0, i8);
    }

    public final void Q(int i7, int i8, int i9) {
        GLES20.glDrawElements(i7, i8, 5123, i9);
    }

    public final void R(int i7, int i8, int[] iArr) {
        GLES20.glUniform2iv(i7, i8, iArr, 0);
    }

    public final void W(int i7, int i8, int i9, int i10, byte[] bArr) {
        GLES20.glTexSubImage2D(3553, 0, i7, i8, i9, i10, 6408, 5121, G(bArr, bArr.length));
    }

    public final void Y(bs bsVar, int i7, int i8, int i9, int i10, int[] iArr) {
        F(bsVar, 6408, i7, i8, 1, 2, H(iArr, iArr.length));
    }

    public final int a(String str, String str2, String[] strArr) {
        int iC = c(35633, str);
        int iC2 = c(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        int iGlGetError = GLES20.glGetError();
        if (iGlCreateProgram == 0 || iGlGetError != 0) {
            throw new ew("glCreateProgram failed", "<no info log>", Z(str), Z(str2));
        }
        GLES20.glAttachShader(iGlCreateProgram, iC);
        int iGlGetError2 = GLES20.glGetError();
        if (iGlGetError2 != 0) {
            throw new ew("glAttachShader(vertShader) failed", com.google.android.libraries.navigation.internal.b.b.l(iGlGetError2, iC, "Shader id: ", "\nGL error code: "), Z(str), Z(str2));
        }
        GLES20.glAttachShader(iGlCreateProgram, iC2);
        if (GLES20.glGetError() != 0) {
            throw new ew("glAttachShader(fragShader) failed", com.google.android.libraries.navigation.internal.b.b.b(iC2, "Shader id "), Z(str), Z(str2));
        }
        for (int i7 = 0; i7 < strArr.length; i7++) {
            String str3 = strArr[i7];
            if (!str3.equals("unused")) {
                GLES20.glBindAttribLocation(iGlCreateProgram, i7, str3);
                int iGlGetError3 = GLES20.glGetError();
                if (iGlGetError3 != 0) {
                    throw new ew("glBindAttribLocation failed", "Attrib name: " + str3 + "\nAttrib index: " + i7 + "\nGL error code: " + iGlGetError3, Z(str), Z(str2));
                }
            }
        }
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, this.f4664j, 0);
        int[] iArr = this.f4664j;
        int iGlGetError4 = GLES20.glGetError();
        if (iArr[0] == 1 && iGlGetError4 == 0) {
            return iGlCreateProgram;
        }
        throw new ew("glLinkProgram failed", GLES20.glGetProgramInfoLog(iGlCreateProgram), Z(str), Z(str2));
    }

    public final int b(int i7, String str) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i7, str);
        if (GLES20.glGetError() != 0) {
            throw new ew("Error while getting uniform location for ".concat(str));
        }
        if (iGlGetUniformLocation != -1) {
            return iGlGetUniformLocation;
        }
        throw new ew("Unable to get uniform location for ".concat(str));
    }

    final int c(int i7, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i7);
        int iGlGetError = GLES20.glGetError();
        if (iGlCreateShader == 0 || iGlGetError != 0) {
            throw new ew(com.google.android.libraries.navigation.internal.b.b.l(iGlGetError, iGlCreateShader, "glCreateShader failed with return value ", " and GL error code "), "<no info log>", i7, "<unused source>");
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, this.f4664j, 0);
        int[] iArr = this.f4664j;
        int iGlGetError2 = GLES20.glGetError();
        if (iArr[0] == 0 || iGlGetError2 != 0) {
            throw new ew("glCompileShader failed", GLES20.glGetShaderInfoLog(iGlCreateShader), i7, Z(str));
        }
        return iGlCreateShader;
    }

    public final bs d(String str) {
        GLES20.glGenBuffers(1, this.f4664j, 0);
        return J(String.valueOf(str).concat("_indices"), this.f4664j[0]);
    }

    public final bs e(String str) {
        GLES20.glGenTextures(1, this.f4664j, 0);
        return J(String.valueOf(str).concat("_texture"), this.f4664j[0]);
    }

    public final bs f(String str) {
        GLES20.glGenBuffers(1, this.f4664j, 0);
        return J(String.valueOf(str).concat("_vertices"), this.f4664j[0]);
    }

    public final eb g(Class cls) {
        eb ebVar;
        eb ebVar2 = (eb) this.f4669o.get(cls);
        if (ebVar2 != null) {
            return ebVar2;
        }
        try {
            ebVar = (eb) cls.newInstance();
            try {
                this.f4669o.put(cls, ebVar);
            } catch (IllegalAccessException | InstantiationException unused) {
                ebVar2 = ebVar;
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1285)).s("Failed to instantiate ShaderProgram class %s", cls);
                ebVar = ebVar2;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
        }
        com.google.android.libraries.navigation.internal.ya.ar.q(ebVar);
        return ebVar;
    }

    public final eh h(int i7) {
        eh ehVar = (eh) this.D.get(i7);
        if (ehVar != null) {
            return ehVar;
        }
        eh ehVar2 = new eh(com.google.android.libraries.navigation.internal.b.b.b(i7, "resource"), 3, 1);
        Resources resources = this.f4670r;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i8 = displayMetrics.densityDpi;
        options.inDensity = i8;
        options.inTargetDensity = i8;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i7, options);
        if (bitmapDecodeResource != null) {
            int width = bitmapDecodeResource.getWidth();
            int height = bitmapDecodeResource.getHeight();
            boolean zJ = com.google.android.libraries.navigation.internal.hp.l.j(bitmapDecodeResource.getWidth());
            int height2 = bitmapDecodeResource.getHeight();
            if (!zJ || !com.google.android.libraries.navigation.internal.hp.l.j(height2)) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                int width2 = bitmapDecodeResource.getWidth();
                int height3 = bitmapDecodeResource.getHeight();
                int iF = com.google.android.libraries.navigation.internal.hp.l.f(width2, 1);
                int iF2 = com.google.android.libraries.navigation.internal.hp.l.f(height3, 1);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iF, iF2, config);
                bitmapCreateBitmap.setDensity(bitmapDecodeResource.getDensity());
                bitmapCreateBitmap.eraseColor(0);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
                if (iF > width2) {
                    canvas.drawBitmap(bitmapDecodeResource, new Rect(width2 - 1, 0, width2, height3), new Rect(width2, 0, width2 + 1, height3), paint);
                }
                if (iF2 > height3) {
                    canvas.drawBitmap(bitmapDecodeResource, new Rect(0, height3 - 1, width2, height3), new Rect(0, height3, width2, height3 + 1), paint);
                }
                if (iF > width2 && iF2 > height3) {
                    canvas.drawBitmap(bitmapDecodeResource, new Rect(width2 - 1, height3 - 1, width2, height3), new Rect(width2, height3, width2 + 1, height3 + 1), paint);
                }
                bitmapDecodeResource.recycle();
                bitmapDecodeResource = bitmapCreateBitmap;
            }
            ehVar2.a(bitmapDecodeResource, width, height);
        }
        this.D.put(i7, ehVar2);
        return ehVar2;
    }

    public final void i(bs bsVar) {
        int i7 = bsVar.f4682d;
        if (i7 != this.f4660f.f4682d) {
            GLES20.glBindBuffer(34963, i7);
        }
        this.f4660f = bsVar;
    }

    public final void j(int i7) {
        if (this.E == i7) {
            return;
        }
        GLES20.glUseProgram(i7);
        this.E = i7;
    }

    public final void k(bs bsVar) {
        int i7 = bsVar.f4682d;
        if (i7 != this.f4659e.f4682d) {
            GLES20.glBindBuffer(34962, i7);
        }
        this.f4659e = bsVar;
    }

    public final void l(bs bsVar) {
        if (bsVar == this.f4659e) {
            A();
        }
        if (bsVar == this.f4660f) {
            z();
        }
        int[] iArr = this.f4664j;
        iArr[0] = bsVar.f4682d;
        GLES20.glDeleteBuffers(1, iArr, 0);
        y(bsVar);
    }

    public final void m(bs bsVar) {
        if (bsVar.b()) {
            for (int i7 = 0; i7 < 8; i7++) {
                bs[] bsVarArr = this.f4667m;
                if (bsVarArr[i7] == bsVar) {
                    bsVarArr[i7] = bs.f4679a;
                }
            }
            int[] iArr = this.f4664j;
            iArr[0] = bsVar.f4682d;
            GLES20.glDeleteTextures(1, iArr, 0);
            y(bsVar);
        }
    }

    public final void n(int i7) {
        if (this.f4661g[i7]) {
            GLES20.glDisableVertexAttribArray(i7);
            this.f4661g[i7] = false;
        }
    }

    public final void o(int i7) {
        if (this.f4661g[i7]) {
            return;
        }
        GLES20.glEnableVertexAttribArray(i7);
        this.f4661g[i7] = true;
    }

    public final void p() {
        this.f4657c = -1;
        this.f4658d = -1;
        this.f4671s = -1;
        this.f4672t = -1;
        this.f4673u = false;
        this.f4674v = Integer.MIN_VALUE;
        this.f4675w = Integer.MIN_VALUE;
        this.f4676x = Integer.MIN_VALUE;
        this.f4677y = Float.NaN;
        this.f4678z = Float.NaN;
        this.A = Float.NaN;
        for (int i7 = 0; i7 < 8; i7++) {
            GLES20.glActiveTexture(33984 + i7);
            GLES20.glBindTexture(3553, 0);
            this.f4667m[i7] = bs.f4679a;
        }
        GLES20.glActiveTexture(33984);
        this.G = 1;
        this.E = -1;
        bs bsVar = bs.f4679a;
        GLES20.glBindBuffer(34962, bsVar.f4682d);
        GLES20.glBindBuffer(34963, bsVar.f4682d);
        this.f4659e = bsVar;
        this.f4660f = bsVar;
        for (int i8 = 0; i8 < this.f4661g.length; i8++) {
            GLES20.glDisableVertexAttribArray(i8);
            this.f4661g[i8] = false;
        }
    }

    public final void q() {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        this.f4662h = false;
        ab("Unknown GL error(s) in frameEnd:");
    }

    public final void r(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.f4657c == i7 && this.f4658d == i8) {
            return;
        }
        if (i7 == 1 && i8 == 0) {
            GLES20.glDisable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
        } else {
            GLES20.glEnable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
            GLES20.glBlendFunc(i7, i8);
        }
        this.f4657c = i7;
        this.f4658d = i8;
    }

    public final void s(int i7, int i8, Buffer buffer, int i9) {
        GLES20.glBufferData(i7, i8, buffer, i9);
        if (i7 == 34962) {
            this.f4659e.f4683e = i8;
        } else {
            this.f4660f.f4683e = i8;
        }
    }

    public final void t(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.f4671s == i7) {
            return;
        }
        if (i7 == 519) {
            GLES20.glDisable(2929);
        } else {
            GLES20.glEnable(2929);
            GLES20.glDepthFunc(i7);
        }
        this.f4671s = i7;
    }

    public final void u(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.f4672t == i7) {
            return;
        }
        GLES20.glDepthMask(1 == i7);
        this.f4672t = i7;
    }

    public final void v(float f7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.A == f7) {
            return;
        }
        GLES20.glLineWidth(f7);
        this.A = f7;
    }

    public final void w(float f7, float f8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.f4677y == f7 && this.f4678z == f8) {
            return;
        }
        if (f7 == 0.0f && f8 == 0.0f) {
            GLES20.glDisable(32823);
        } else {
            GLES20.glEnable(32823);
            GLES20.glPolygonOffset(f7, f8);
        }
        this.f4677y = f7;
        this.f4678z = f8;
    }

    public final void x(boolean z6, int i7, int i8, int i9) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4662h);
        if (this.f4673u == z6 && this.f4674v == i7 && this.f4675w == i8 && this.f4676x == i9) {
            return;
        }
        if (z6) {
            GLES20.glEnable(2960);
            GLES20.glStencilFunc(i7, i8, i9);
            if (i7 == 519) {
                GLES20.glStencilOp(7681, 7681, 7681);
            } else {
                GLES20.glStencilOp(7680, 7680, 7680);
            }
            GLES20.glStencilMask(i9);
        } else {
            GLES20.glDisable(2960);
        }
        this.f4673u = z6;
        this.f4674v = i7;
        this.f4675w = i8;
        this.f4676x = i9;
    }

    public final void y(bs bsVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(bsVar.b());
        if (this.f4665k == bsVar) {
            this.f4665k = bsVar.f4681c;
        }
        bs bsVar2 = bsVar.f4680b;
        if (bsVar2 != null) {
            bsVar2.f4681c = bsVar.f4681c;
        }
        bs bsVar3 = bsVar.f4681c;
        if (bsVar3 != null) {
            bsVar3.f4680b = bsVar2;
        }
        bsVar.f4680b = null;
        bsVar.f4681c = null;
        bsVar.f4685g = false;
    }

    public final void z() {
        i(bs.f4679a);
    }
}
