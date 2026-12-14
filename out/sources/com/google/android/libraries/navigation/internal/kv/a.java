package com.google.android.libraries.navigation.internal.kv;

import android.content.Context;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.kw.au;

/* JADX INFO: loaded from: classes4.dex */
public class a extends h {
    @Deprecated
    public i a(Context context, Looper looper, com.google.android.libraries.navigation.internal.kz.p pVar, Object obj, q qVar, r rVar) {
        return b(context, looper, pVar, obj, qVar, rVar);
    }

    public i b(Context context, Looper looper, com.google.android.libraries.navigation.internal.kz.p pVar, Object obj, com.google.android.libraries.navigation.internal.kw.r rVar, au auVar) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
