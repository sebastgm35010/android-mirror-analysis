package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjb {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    public static int zza(@Nullable String str) {
        byte b7;
        if (str == null) {
            return 13;
        }
        switch (str) {
            case "REQUEST_DENIED":
                b7 = 3;
                break;
            case "INVALID_REQUEST":
                b7 = 4;
                break;
            case "ZERO_RESULTS":
                b7 = 1;
                break;
            case "OK":
                b7 = 0;
                break;
            case "NOT_FOUND":
                b7 = 5;
                break;
            case "OVER_QUERY_LIMIT":
                b7 = 2;
                break;
            default:
                b7 = -1;
                break;
        }
        if (b7 == 0 || b7 == 1) {
            return 0;
        }
        if (b7 == 2) {
            return PlacesStatusCodes.OVER_QUERY_LIMIT;
        }
        if (b7 == 3) {
            return PlacesStatusCodes.REQUEST_DENIED;
        }
        if (b7 == 4) {
            return PlacesStatusCodes.INVALID_REQUEST;
        }
        if (b7 != 5) {
            return 13;
        }
        return PlacesStatusCodes.NOT_FOUND;
    }

    @Nullable
    public static String zzb(@Nullable String str, @Nullable String str2) {
        return TextUtils.isEmpty(str2) ? str : str2;
    }
}
