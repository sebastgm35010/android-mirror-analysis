package com.google.android.libraries.navigation.internal.en;

import androidx.core.os.BuildCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {
    static /* synthetic */ String d(com.google.android.libraries.navigation.internal.acr.m mVar, String str) {
        return mVar.eP + str;
    }

    public abstract m a();

    public abstract void b(p... pVarArr);

    public final m c() {
        if (!BuildCompat.isAtLeastO()) {
            b(new p[0]);
        }
        return a();
    }
}
