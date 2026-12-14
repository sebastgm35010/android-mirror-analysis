package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzns {
    zzns() {
    }

    static int zzd(int i7, int i8) {
        int i9 = i7 + (i7 >> 1) + 1;
        if (i9 < i8) {
            int iHighestOneBit = Integer.highestOneBit(i8 - 1);
            i9 = iHighestOneBit + iHighestOneBit;
        }
        if (i9 < 0) {
            return Integer.MAX_VALUE;
        }
        return i9;
    }

    public abstract zzns zzb(Object obj);
}
