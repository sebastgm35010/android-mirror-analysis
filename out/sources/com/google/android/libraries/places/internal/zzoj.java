package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzoj implements Comparator {
    protected zzoj() {
    }

    public static zzoj zza(Comparator comparator) {
        return new zznk(comparator);
    }
}
