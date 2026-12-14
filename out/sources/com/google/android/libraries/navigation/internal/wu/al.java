package com.google.android.libraries.navigation.internal.wu;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class al {
    static void a(final com.google.android.libraries.navigation.internal.ze.bh bhVar) {
        bhVar.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.ak
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.google.android.libraries.navigation.internal.ze.ax.l(bhVar);
                } catch (ExecutionException e7) {
                    com.google.android.libraries.navigation.internal.wy.c.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.aj
                        @Override // java.lang.Runnable
                        public final void run() {
                            throw new RuntimeException(e7.getCause());
                        }
                    });
                }
            }
        }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
    }
}
