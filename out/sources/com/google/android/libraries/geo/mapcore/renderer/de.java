package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/* JADX INFO: loaded from: classes4.dex */
public final class de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bt f4865a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    dh f4869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f4871g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f4873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f4874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f4877m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f4878n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f4879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f4880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f4881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f4882r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList f4866b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f4867c = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float[] f4872h = new float[16];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f4883s = new int[8];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f f4868d = new f();

    public de(bt btVar) {
        this.f4870f = 0;
        this.f4871g = 0;
        this.f4873i = -1;
        this.f4874j = -1;
        this.f4875k = -1;
        this.f4876l = -1;
        this.f4877m = -1;
        this.f4878n = -1;
        this.f4879o = -1;
        this.f4880p = -1;
        this.f4881q = -1;
        this.f4882r = -1;
        this.f4865a = btVar;
        dh dhVar = new dh();
        this.f4869e = dhVar;
        df dfVar = dhVar.f4894d;
        String[] strArr = {dfVar.f4884a, dfVar.f4885b, dfVar.f4886c};
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, this.f4869e.f4891a);
        GLES20.glCompileShader(iGlCreateShader);
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, this.f4869e.f4892b);
        GLES20.glCompileShader(iGlCreateShader2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        for (int i7 = 0; i7 < 3; i7++) {
            GLES20.glBindAttribLocation(iGlCreateProgram, i7, strArr[i7]);
        }
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, this.f4883s, 0);
        int iGlGetError = GLES20.glGetError();
        if (this.f4883s[0] != 1 || iGlGetError != 0) {
            GLES20.glGetProgramInfoLog(iGlCreateProgram);
            a(this.f4869e.f4891a);
            a(this.f4869e.f4892b);
        }
        this.f4870f = iGlCreateProgram;
        d dVar = this.f4868d.f5048d;
        String[] strArr2 = {dVar.f4850a, dVar.f4851b, dVar.f4852c, dVar.f4853d};
        int iGlCreateShader3 = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader3, this.f4868d.f5045a);
        GLES20.glCompileShader(iGlCreateShader3);
        int iGlCreateShader4 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader4, this.f4868d.f5046b);
        GLES20.glCompileShader(iGlCreateShader4);
        int iGlCreateProgram2 = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram2, iGlCreateShader3);
        GLES20.glAttachShader(iGlCreateProgram2, iGlCreateShader4);
        for (int i8 = 0; i8 < 4; i8++) {
            GLES20.glBindAttribLocation(iGlCreateProgram2, i8, strArr2[i8]);
        }
        GLES20.glLinkProgram(iGlCreateProgram2);
        GLES20.glGetProgramiv(iGlCreateProgram2, 35714, this.f4883s, 0);
        int iGlGetError2 = GLES20.glGetError();
        if (this.f4883s[0] != 1 || iGlGetError2 != 0) {
            a(this.f4868d.f5045a);
            a(this.f4868d.f5046b);
        }
        this.f4871g = iGlCreateProgram2;
        dg dgVar = this.f4869e.f4893c;
        this.f4873i = GLES20.glGetUniformLocation(this.f4870f, dgVar.f4887a);
        this.f4874j = GLES20.glGetUniformLocation(this.f4870f, dgVar.f4888b);
        this.f4875k = GLES20.glGetUniformLocation(this.f4870f, dgVar.f4890d);
        this.f4876l = GLES20.glGetUniformLocation(this.f4870f, dgVar.f4889c);
        e eVar = this.f4868d.f5047c;
        this.f4877m = GLES20.glGetUniformLocation(this.f4871g, eVar.f4943a);
        this.f4878n = GLES20.glGetUniformLocation(this.f4871g, eVar.f4944b);
        this.f4879o = GLES20.glGetUniformLocation(this.f4871g, eVar.f4948f);
        this.f4880p = GLES20.glGetUniformLocation(this.f4871g, eVar.f4945c);
        this.f4881q = GLES20.glGetUniformLocation(this.f4871g, eVar.f4946d);
        this.f4882r = GLES20.glGetUniformLocation(this.f4871g, eVar.f4947e);
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        Scanner scanner = new Scanner(str);
        int i7 = 1;
        while (scanner.hasNextLine()) {
            sb.append(String.format(Locale.getDefault(), "%03d", Integer.valueOf(i7)));
            sb.append(": ");
            sb.append(scanner.nextLine());
            sb.append("\n");
            i7++;
        }
        return sb.toString();
    }
}
