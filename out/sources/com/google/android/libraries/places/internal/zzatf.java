package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzatf {
    static final zzatf zza = new zzatf(true);
    private static volatile boolean zzb = false;
    private final Map zzc;

    zzatf() {
        this.zzc = new HashMap();
    }

    public static zzatf zza() {
        return zza;
    }

    public final zzats zzb(zzavf zzavfVar, int i7) {
        return (zzats) this.zzc.get(new zzate(zzavfVar, i7));
    }

    zzatf(boolean z6) {
        this.zzc = Collections.emptyMap();
    }
}
