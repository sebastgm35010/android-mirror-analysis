package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.bx;

/* JADX INFO: loaded from: classes4.dex */
final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.pz.aq f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.pz.aq f4148b;

    public az(bx bxVar, int i7) {
        this.f4147a = new com.google.android.libraries.navigation.internal.pz.aq(bxVar);
        com.google.android.libraries.navigation.internal.pz.aq aqVar = new com.google.android.libraries.navigation.internal.pz.aq(bxVar);
        int iA = bxVar.a();
        int i8 = bxVar.f32591g;
        int i9 = i8 <= 0 ? iA : iA >> i8;
        float[] fArr = aqVar.f33075a;
        float f7 = i9;
        fArr[0] = f7;
        fArr[1] = f7;
        fArr[2] = iA;
        com.google.android.libraries.navigation.internal.pz.aq aqVar2 = new com.google.android.libraries.navigation.internal.pz.aq(bxVar);
        int iA2 = bxVar.a();
        int iMax = bxVar.f32591g - (Math.max(i7, 4) - 4);
        int i10 = iMax < 0 ? iA2 << (-iMax) : iA2 >> iMax;
        float[] fArr2 = aqVar2.f33075a;
        float f8 = i10;
        fArr2[0] = f8;
        fArr2[1] = f8;
        fArr2[2] = iA2;
        this.f4148b = aqVar2;
        com.google.android.libraries.navigation.internal.pz.aq.b(bxVar, 1.0f);
        com.google.android.libraries.navigation.internal.pz.aq.b(bxVar, (float) Math.pow(2.0d, 18 - bxVar.f32585a));
    }
}
