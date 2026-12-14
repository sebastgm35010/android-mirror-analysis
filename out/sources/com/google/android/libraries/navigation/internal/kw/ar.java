package com.google.android.libraries.navigation.internal.kw;

import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ar {
    public static ao a(@NonNull Object obj, @NonNull String str) {
        com.google.android.libraries.navigation.internal.kz.ba.k(obj, "Listener must not be null");
        com.google.android.libraries.navigation.internal.kz.ba.k(str, "Listener type must not be null");
        com.google.android.libraries.navigation.internal.kz.ba.i(str, "Listener type must not be empty");
        return new ao(obj, str);
    }

    public static aq b(@NonNull Object obj, @NonNull Looper looper, @NonNull String str) {
        com.google.android.libraries.navigation.internal.kz.ba.k(obj, "Listener must not be null");
        com.google.android.libraries.navigation.internal.kz.ba.k(looper, "Looper must not be null");
        com.google.android.libraries.navigation.internal.kz.ba.k(str, "Listener type must not be null");
        return new aq(looper, obj, str);
    }
}
