package com.google.android.libraries.navigation.internal.ea;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f23533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ec.a f23534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23536d;

    public e(l lVar, boolean z6, int i7, com.google.android.libraries.navigation.internal.ec.a aVar) {
        this.f23533a = lVar;
        this.f23535c = z6;
        this.f23534b = aVar;
        this.f23536d = i7;
    }

    final int a() {
        com.google.android.libraries.navigation.internal.ec.a aVar = this.f23534b;
        boolean z6 = this.f23535c;
        int i7 = this.f23536d;
        ez ezVar = z6 ? aVar.f23633f : aVar.f23632e;
        if (true != ezVar.containsKey(Integer.valueOf(i7))) {
            i7 = -1;
        }
        Integer num = (Integer) ezVar.get(Integer.valueOf(i7));
        ar.q(num);
        return num.intValue();
    }
}
