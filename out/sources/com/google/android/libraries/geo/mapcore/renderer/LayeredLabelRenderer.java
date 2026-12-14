package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.UsedByReflection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LayeredLabelRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f4466a = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f4467b = {Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f4468c = (int) Math.ceil(30.25d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aa f4469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4470e = new ArrayList(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.a f4471f = new com.google.android.libraries.navigation.internal.qt.a();

    @UsedByReflection
    static class LayeredLabelShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f4474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final db f4475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String[] f4476e;

        public LayeredLabelShaderProgram(br brVar) {
            db dbVar = new db();
            this.f4475d = dbVar;
            cz czVar = dbVar.f4860d;
            String[] strArr = {czVar.f4836a, czVar.f4837b, czVar.f4838c, czVar.f4844i, czVar.f4839d, czVar.f4845j, czVar.f4840e, czVar.f4846k, czVar.f4841f, czVar.f4847l, czVar.f4842g, czVar.f4848m, czVar.f4843h, czVar.f4849n};
            this.f4476e = strArr;
            int iA = brVar.a(dbVar.f4857a, dbVar.f4858b, strArr);
            this.f4949w = iA;
            this.f4472a = brVar.b(iA, dbVar.f4859c.f4856c);
            this.f4473b = brVar.b(this.f4949w, dbVar.f4859c.f4855b);
            this.f4474c = brVar.b(this.f4949w, dbVar.f4859c.f4854a);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4475d.f4858b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4475d.f4857a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4476e;
        }
    }

    public LayeredLabelRenderer(ax axVar, br brVar) {
        this.f4469d = new aa(256, 33, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.geo.mapcore.renderer.cy
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return new cx((ag) obj);
            }
        }, brVar, new LayeredLabelShaderProgram(brVar), axVar, "layered_label");
    }

    public static void a(float f7, float f8, List list, int i7, float f9, y yVar) {
        int i8 = yVar.f5201b;
        float[] fArr = yVar.f5200a;
        fArr[i8] = f7;
        fArr[i8 + 1] = f8;
        yVar.f5201b = i8 + 3;
        fArr[i8 + 2] = f9;
        for (int i9 = 0; i9 < list.size(); i9++) {
            int i10 = i7 + i7;
            int i11 = i10 + 1;
            cw cwVar = (cw) list.get(i9);
            float[] fArr2 = yVar.f5200a;
            int i12 = yVar.f5201b;
            int i13 = i12 + 1;
            yVar.f5201b = i13;
            float[] fArr3 = cwVar.f4828d;
            fArr2[i12] = fArr3[i10];
            fArr2[i13] = fArr3[i11];
            float[] fArr4 = cwVar.f4829e;
            fArr2[i12 + 2] = fArr4[i10];
            fArr2[i12 + 3] = fArr4[i11];
            yVar.f5201b = i12 + 5;
            fArr2[i12 + 4] = cwVar.f4825a;
        }
        int size = 6 - list.size();
        for (int i14 = 0; i14 < size; i14++) {
            float[] fArr5 = yVar.f5200a;
            int i15 = yVar.f5201b;
            fArr5[i15] = -1.0f;
            fArr5[i15 + 1] = -1.0f;
            fArr5[i15 + 2] = 0.0f;
            fArr5[i15 + 3] = 0.0f;
            yVar.f5201b = i15 + 5;
            fArr5[i15 + 4] = 0.0f;
        }
    }

    public static boolean b() {
        return bp.a().f4648f >= 14 && bp.a().f4647e >= f4468c;
    }
}
