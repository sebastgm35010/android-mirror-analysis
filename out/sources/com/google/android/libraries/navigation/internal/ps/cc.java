package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.iz;
import com.google.android.libraries.navigation.internal.ace.jb;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afb.be f32605a = new com.google.android.libraries.navigation.internal.afb.bu();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f32606b;

    public cc(jb jbVar) {
        this.f32606b = er.o(jbVar.f12376c);
        for (iz izVar : jbVar.f12375b) {
            this.f32605a.a((izVar.f12367b << 32) | ((long) izVar.f12368c), izVar.f12369d);
        }
    }
}
