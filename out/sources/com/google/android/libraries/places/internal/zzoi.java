package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoi {
    static Object zza(@CheckForNull Object obj, int i7) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i7);
    }

    static Object[] zzb(Object[] objArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            zza(objArr[i8], i8);
        }
        return objArr;
    }
}
