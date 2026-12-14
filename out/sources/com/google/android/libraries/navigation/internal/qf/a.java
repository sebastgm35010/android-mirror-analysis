package com.google.android.libraries.navigation.internal.qf;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.cj;
import com.google.android.libraries.navigation.internal.ps.t;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SoftReference f33614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final bw f33615b;

    public a(bw bwVar) {
        ar arVar = cj.f32638a;
        bw bwVar2 = true != (bwVar instanceof t) ? null : bwVar;
        this.f33615b = bwVar2;
        this.f33614a = bwVar2 == null ? new SoftReference(bwVar) : null;
    }
}
