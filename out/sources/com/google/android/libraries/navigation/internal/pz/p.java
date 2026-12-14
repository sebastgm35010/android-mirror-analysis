package com.google.android.libraries.navigation.internal.pz;

import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f33157a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f33159c;

    public p(float f7, com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        this.f33158b = f7;
        ArrayList arrayList = new ArrayList();
        this.f33159c = arrayList;
        arrayList.add(akVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pz.q
    public final boolean a(x xVar, float f7) {
        char c7;
        synchronized (this.f33157a) {
            for (int i7 = 0; i7 < this.f33159c.size(); i7++) {
                try {
                    if (!this.f33157a.contains(Integer.valueOf(i7))) {
                        com.google.android.libraries.geo.mapcore.api.model.ak akVar = (com.google.android.libraries.geo.mapcore.api.model.ak) this.f33159c.get(i7);
                        float f8 = this.f33158b * f7;
                        if (xVar.f33172a != null && akVar.n().f((int) Math.ceil((com.google.android.libraries.navigation.internal.oj.j.c(xVar.f33174c) * f8) / 2.0f)).b(xVar.f33172a)) {
                            float f9 = xVar.f33177f + (f8 / 2.0f);
                            float[] fArr = xVar.f33176e;
                            com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(Math.round(fArr[0] * 10.0f), Math.round(fArr[1] * 10.0f));
                            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
                            com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z();
                            com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z();
                            com.google.android.libraries.geo.mapcore.api.model.z zVar5 = new com.google.android.libraries.geo.mapcore.api.model.z();
                            boolean z6 = false;
                            for (int i8 = 0; i8 < akVar.e(); i8++) {
                                akVar.t(i8, zVar3);
                                if (com.google.android.libraries.navigation.internal.oj.j.m(xVar.f33174c, zVar3, xVar.f33178g)) {
                                    float[] fArr2 = xVar.f33178g;
                                    float f10 = fArr2[0];
                                    c7 = Ascii.MIN;
                                    zVar4.J(Math.round(f10 * 10.0f), Math.round(fArr2[1] * 10.0f));
                                    if (z6) {
                                        float f11 = f9 * 10.0f;
                                        if (com.google.android.libraries.geo.mapcore.api.model.z.k(zVar5, zVar4, zVar, zVar2) <= f11 * f11) {
                                            return true;
                                        }
                                    }
                                    zVar5.U(zVar4);
                                    z6 = true;
                                } else {
                                    c7 = Ascii.MIN;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public p(float f7, List list) {
        this.f33158b = f7;
        this.f33159c = list;
    }
}
