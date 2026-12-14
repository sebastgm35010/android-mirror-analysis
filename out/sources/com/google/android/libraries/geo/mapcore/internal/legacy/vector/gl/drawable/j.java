package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.renderer.fc;
import com.google.android.libraries.navigation.internal.ace.ba;
import com.google.android.libraries.navigation.internal.ps.bm;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak[] f4168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f4169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fc f4170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ba f4172e;

    public j(com.google.android.libraries.navigation.internal.ps.ar arVar, com.google.android.libraries.navigation.internal.ps.ai aiVar, fc fcVar, int i7) {
        this.f4168a = arVar.f32445d;
        b bVar = new b(aiVar, i7);
        this.f4169b = bVar;
        this.f4170c = fcVar;
        bm[] bmVarArrE = bVar.e();
        float f7 = 0.0f;
        for (bm bmVar : bmVarArrE) {
            float fAbs = Math.abs(bmVar.f32547h) + (bmVar.f32543d / 2.0f);
            if (fAbs > f7) {
                f7 = fAbs;
            }
        }
        this.f4171d = f7 + f7;
        this.f4172e = arVar.f32456o;
    }

    public static float a(List list) {
        Iterator it = list.iterator();
        float fMax = 1.0f;
        while (it.hasNext()) {
            fMax = Math.max(fMax, ((j) it.next()).f4171d);
        }
        return fMax;
    }

    public final com.google.android.libraries.navigation.internal.ps.ai b() {
        return ((a) this.f4169b).f4029a;
    }
}
