package com.google.android.libraries.navigation.internal.bu;

import com.google.android.libraries.navigation.internal.aco.ai;
import com.google.android.libraries.navigation.internal.aco.aj;
import com.google.android.libraries.navigation.internal.aco.gi;
import com.google.android.libraries.navigation.internal.aco.gk;
import com.google.android.libraries.navigation.internal.aco.gl;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gi f21275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ai f21276b;

    public r() {
        gi giVar = (gi) gl.f13977a.q();
        this.f21275a = giVar;
        int i7 = gk.f13953c;
        if (!giVar.f15117b.G()) {
            giVar.x();
        }
        gl glVar = (gl) giVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        glVar.f13980c = i8;
        glVar.f13979b |= 1;
        this.f21276b = (ai) aj.f13356a.q();
    }
}
