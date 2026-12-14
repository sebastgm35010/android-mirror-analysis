package com.google.android.libraries.navigation.internal.ps;

import androidx.core.view.ViewCompat;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f32782a = new j(0, 0, 0, 0);

    public static y h() {
        h hVar = new h();
        hVar.f("");
        hVar.f32693a = null;
        hVar.g(0);
        hVar.d(ViewCompat.MEASURED_STATE_MASK);
        hVar.c(0);
        hVar.b(0);
        hVar.e(f32782a);
        return hVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract aa e();

    public abstract String f();

    public abstract byte[] g();
}
