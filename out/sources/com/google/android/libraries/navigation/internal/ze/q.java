package com.google.android.libraries.navigation.internal.ze;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class q extends o {
    @Override // com.google.android.libraries.navigation.internal.ze.o
    public final int a(r rVar) {
        int i7;
        synchronized (rVar) {
            i7 = rVar.remaining - 1;
            rVar.remaining = i7;
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.o
    public final void b(r rVar, Set set) {
        synchronized (rVar) {
            try {
                if (rVar.seenExceptions == null) {
                    rVar.seenExceptions = set;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
