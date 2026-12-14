package com.google.android.libraries.navigation.internal.en;

import android.annotation.TargetApi;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(26)
public abstract class p {
    public static n h(int i7) {
        c cVar = new c();
        cVar.f24020a = i7;
        cVar.f24021b = (byte) (cVar.f24021b | 1);
        cVar.g(false);
        cVar.f(false);
        if (i7 == 4) {
            cVar.f(true);
            cVar.g(true);
        }
        return cVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract an c();

    public abstract an d();

    public abstract String e();

    public abstract boolean f();

    public abstract boolean g();
}
