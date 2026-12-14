package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzrv implements zzru {
    zzrv() {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f A[RETURN] */
    @Override // com.google.android.libraries.places.internal.zzru
    public final StackTraceElement zza(Class cls, int i7) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = cls.getName();
        int i8 = 3;
        boolean z6 = false;
        while (i8 < stackTrace.length) {
            if (stackTrace[i8].getClassName().equals(name)) {
                z6 = true;
            } else {
                if (z6) {
                    if (i8 != -1) {
                        return stackTrace[i8];
                    }
                    return null;
                }
                z6 = false;
            }
            i8++;
        }
        i8 = -1;
        if (i8 != -1) {
            return stackTrace[i8];
        }
        return null;
    }
}
