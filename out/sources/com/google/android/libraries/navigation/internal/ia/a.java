package com.google.android.libraries.navigation.internal.ia;

import android.content.Context;
import com.google.android.libraries.navigation.internal.hy.b;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static String a(Context context) {
        long jA = com.google.android.libraries.navigation.internal.ib.a.a(context);
        return jA == 0 ? "1" : Long.valueOf(jA).toString();
    }

    public static String b(b bVar) {
        return bVar.a().toString() + "-NavAPI-6.0.2";
    }
}
