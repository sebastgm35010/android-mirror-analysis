package com.google.android.libraries.navigation.internal.aeh;

import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f18119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f18120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f18121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f18122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f18123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f18124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f18125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f18126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f18127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f18128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f18129k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f18130l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Matrix f18131m = null;

    public final g a(g gVar) {
        g gVar2 = new g();
        gVar2.f18119a = gVar.f18119a;
        gVar2.f18120b = this.f18119a;
        gVar2.f18121c = gVar.f18121c;
        gVar2.f18122d = gVar.f18122d;
        gVar2.f18124f = gVar.f18124f;
        gVar2.f18123e = gVar.f18123e;
        gVar2.f18125g = gVar.f18125g;
        gVar2.f18126h = gVar.f18126h;
        gVar2.f18127i = gVar.f18127i;
        gVar2.f18128j = gVar.f18128j;
        gVar2.f18129k = this.f18129k;
        gVar2.f18130l = this.f18130l;
        gVar2.f18131m = this.f18131m;
        Matrix matrix = gVar.f18131m;
        if (matrix != null) {
            Matrix matrix2 = this.f18131m;
            if (matrix2 == null) {
                gVar2.f18131m = matrix;
            } else {
                Matrix matrix3 = new Matrix(matrix2);
                matrix3.preConcat(gVar.f18131m);
                gVar2.f18131m = matrix3;
            }
        }
        return gVar2;
    }
}
