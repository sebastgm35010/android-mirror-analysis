package com.google.android.libraries.navigation.internal.vy;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f38124a;

    public b(Context context) {
        Intrinsics.j(context, "context");
        this.f38124a = context.getSharedPreferences("com.google.geo_sdk.PREFERENCES_FILE", 0);
    }

    @Override // com.google.android.libraries.navigation.internal.vy.c
    public final bh a() {
        String string = this.f38124a.getString("zb", "");
        bh bhVarG = ax.g(string != null ? string : "");
        Intrinsics.i(bhVarG, "immediateFuture(...)");
        return bhVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.vy.c
    public final void b(String zwiebackCookie) {
        Intrinsics.j(zwiebackCookie, "zwiebackCookie");
        this.f38124a.edit().putString("zb", zwiebackCookie).apply();
    }
}
