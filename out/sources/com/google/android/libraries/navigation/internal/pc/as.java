package com.google.android.libraries.navigation.internal.pc;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class as implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31098a;

    public as(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f31098a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final Context context = (Context) this.f31098a.a();
        br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pc.ak
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                float f7;
                Context context2 = context;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapSingletonsModule.shouldEnableCopyrights");
                try {
                    float f8 = context2.getResources().getDisplayMetrics().densityDpi;
                    DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                    if (Math.abs(displayMetrics.xdpi - f8) / f8 > 0.25d || Math.abs(displayMetrics.ydpi - f8) / f8 > 0.25d) {
                        f7 = f8;
                    } else {
                        f8 = displayMetrics.xdpi;
                        f7 = displayMetrics.ydpi;
                    }
                    float f9 = displayMetrics.widthPixels / f8;
                    float f10 = displayMetrics.heightPixels / f7;
                    boolean z6 = (f9 * f9) + (f10 * f10) >= 49.0f;
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    return Boolean.valueOf(z6);
                } catch (Throwable th) {
                    if (dVarB != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
        com.google.android.libraries.navigation.internal.ael.j.d(brVarA);
        return brVarA;
    }
}
