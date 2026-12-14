package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f6388a;

    public c(Context context) {
        StrictMode.ThreadPolicy threadPolicyB = com.google.android.libraries.navigation.internal.aad.w.f6123a.b();
        try {
            this.f6388a = context.getSharedPreferences("com.google.maps.api.android.lib6.impl.PREFERENCES_FILE", 0);
        } finally {
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyB);
        }
    }
}
