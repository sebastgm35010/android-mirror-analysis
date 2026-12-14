package com.google.android.libraries.navigation.internal.aad;

import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;
import com.google.maps.api.android.lib6.common.apiexception.ApiNullPointerException;

/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public static void a(boolean z6, @NonNull Object obj) {
        if (z6) {
            return;
        }
        s.k(obj, "Developer error message cannot be null.");
        throw new ApiIllegalArgumentException(String.valueOf(obj));
    }

    public static void b(boolean z6, @NonNull Object obj) {
        if (z6) {
            return;
        }
        s.k(obj, "Developer error message cannot be null.");
        throw new ApiIllegalStateException(String.valueOf(obj));
    }

    public static void c(@NonNull Object obj, @NonNull Object obj2) {
        if (obj == null) {
            throw new ApiNullPointerException((String) obj2);
        }
    }
}
