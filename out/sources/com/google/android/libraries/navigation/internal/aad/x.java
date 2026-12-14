package com.google.android.libraries.navigation.internal.aad;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public static boolean a(@Nullable String str) {
        return str == null || str.isEmpty();
    }

    public static String b(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (i7 > 0) {
                sb.append(",");
            }
            sb.append(strArr[i7]);
        }
        return sb.toString();
    }
}
