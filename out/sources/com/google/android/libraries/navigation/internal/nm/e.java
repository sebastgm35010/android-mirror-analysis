package com.google.android.libraries.navigation.internal.nm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kq.ad;
import com.google.android.libraries.navigation.internal.kq.aj;
import com.google.android.libraries.navigation.internal.kq.ak;
import com.google.android.libraries.navigation.internal.kq.al;
import com.google.android.libraries.navigation.internal.kq.i;
import com.google.android.libraries.navigation.internal.kq.j;
import com.google.android.libraries.navigation.internal.kq.k;
import com.google.android.libraries.navigation.internal.kq.x;
import com.google.android.libraries.navigation.internal.yw.o;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final x f29336i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final al f29337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aj f29338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final aj f29339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f29340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f29341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f29342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public SharedPreferences f29343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f29344h;

    @SuppressLint({"RestrictedApi"})
    public e(Context context, com.google.android.libraries.navigation.internal.mb.b bVar, ExecutorService executorService, k kVar) {
        al alVar = new al(kVar, "GMM_REALTIME_COUNTERS", com.google.android.libraries.navigation.internal.ld.d.f28261a);
        this.f29337a = alVar;
        ak akVarD = alVar.d("SdkStartupTimeToMapLoaded", al.f27705a);
        this.f29338b = new aj(akVarD, akVarD);
        ak akVarD2 = alVar.d("FrameTime", f29336i);
        this.f29339c = new aj(akVarD2, akVarD2);
        this.f29340d = executorService;
        this.f29341e = bVar;
        this.f29342f = context;
        kVar.f(new i() { // from class: com.google.android.libraries.navigation.internal.nm.c
            @Override // com.google.android.libraries.navigation.internal.kq.i
            public final j a(j jVar) {
                if (jVar.f27775h.equals("GMM_REALTIME_COUNTERS")) {
                    jVar.f27779l = com.google.android.libraries.navigation.internal.aee.c.f16084d;
                }
                return jVar;
            }
        });
    }

    public static void e(o oVar) {
        if (Log.isLoggable("SdkMonitoringLogger", 3)) {
            Base64.encodeToString(oVar.m(), 2);
        }
    }

    public void a() {
        this.f29337a.e();
        Log.isLoggable("SdkMonitoringLogger", 3);
    }

    public final void b(o oVar) {
        this.f29337a.c("ApplicationProcessStarted").a(0L, 1L, ad.a(oVar));
        a();
        e(oVar);
    }

    public final void c(o oVar) {
        this.f29337a.c("RecoveryAttempt").a(0L, 1L, ad.a(oVar));
        a();
        e(oVar);
    }

    public final void d(o oVar) {
        this.f29337a.c("SdkCrashed").a(0L, 1L, ad.a(oVar));
        a();
        e(oVar);
    }
}
