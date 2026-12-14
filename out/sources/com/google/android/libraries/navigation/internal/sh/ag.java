package com.google.android.libraries.navigation.internal.sh;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes4.dex */
final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35430a;

    public ag(Context context) {
        this.f35430a = context;
    }

    private final boolean b(String str) {
        return ContextCompat.checkSelfPermission(this.f35430a, str) == 0;
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT < 31) {
            return b("android.permission.BLUETOOTH");
        }
        return b("android.permission.BLUETOOTH_SCAN") && b("android.permission.BLUETOOTH_CONNECT") && b("android.permission.BLUETOOTH");
    }
}
