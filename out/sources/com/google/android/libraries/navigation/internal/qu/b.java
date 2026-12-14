package com.google.android.libraries.navigation.internal.qu;

import com.google.android.libraries.navigation.internal.qt.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33894a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f33896c;

    static {
        new b(new ArrayList(), new d(), new d());
    }

    public b(ArrayList arrayList, d dVar, d dVar2) {
        ArrayList arrayList2 = new ArrayList();
        this.f33895b = arrayList2;
        arrayList2.addAll(arrayList);
        d dVar3 = new d(dVar2);
        this.f33896c = dVar3;
        float[] fArr = dVar3.f33887a;
        float f7 = fArr[0] * 0.5f;
        fArr[0] = f7;
        float f8 = fArr[1] * 0.5f;
        fArr[1] = f8;
        float f9 = fArr[2] * 0.5f;
        fArr[2] = f9;
        float[] fArr2 = dVar.f33887a;
        fArr[0] = f7 + fArr2[0];
        fArr[1] = f8 + fArr2[1];
        fArr[2] = f9 + fArr2[2];
    }

    public final boolean a() {
        return false;
    }
}
