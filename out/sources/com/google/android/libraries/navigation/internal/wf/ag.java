package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.SpeedAlertSeverity;
import com.google.android.libraries.navigation.SpeedingListener;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements com.google.android.libraries.navigation.internal.ub.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aco.bm.a f38255c = com.google.android.libraries.navigation.internal.aco.bm.a.KILOMETERS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final Map f38253a = new EnumMap(SpeedAlertSeverity.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.ya.an f38254b = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38256d = -1;

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void b(float f7) {
        float fB;
        float fC;
        if (this.f38254b.g()) {
            float f8 = f7 * (this.f38255c == com.google.android.libraries.navigation.internal.aco.bm.a.KILOMETERS ? 3.6f : 2.2369363f);
            Map map = this.f38253a;
            SpeedAlertSeverity speedAlertSeverity = SpeedAlertSeverity.MAJOR;
            Float f9 = (Float) map.get(speedAlertSeverity);
            Map map2 = this.f38253a;
            SpeedAlertSeverity speedAlertSeverity2 = SpeedAlertSeverity.MINOR;
            Float f10 = (Float) map2.get(speedAlertSeverity2);
            int i7 = this.f38256d;
            if (i7 == -1 || i7 == 0) {
                ((SpeedingListener) this.f38254b.c()).onSpeedingUpdated(-1.0f, SpeedAlertSeverity.NONE);
                return;
            }
            if (f8 <= i7) {
                ((SpeedingListener) this.f38254b.c()).onSpeedingUpdated(0.0f, SpeedAlertSeverity.NONE);
                return;
            }
            SpeedAlertSeverity speedAlertSeverity3 = SpeedAlertSeverity.NONE;
            if (f9 == null || f10 == null) {
                fB = com.google.android.libraries.navigation.internal.wg.n.b(i7, this.f38255c);
                fC = com.google.android.libraries.navigation.internal.wg.n.c(this.f38256d, this.f38255c);
            } else {
                fB = com.google.android.libraries.navigation.internal.wg.n.a(f9.floatValue(), i7);
                fC = com.google.android.libraries.navigation.internal.wg.n.a(f10.floatValue(), i7);
            }
            if (f8 < fB) {
                speedAlertSeverity = f8 >= fC ? speedAlertSeverity2 : speedAlertSeverity3;
            }
            float f11 = this.f38256d;
            ((SpeedingListener) this.f38254b.c()).onSpeedingUpdated(((f8 - f11) * 100.0f) / f11, speedAlertSeverity);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void c() {
        if (this.f38254b.g()) {
            ((SpeedingListener) this.f38254b.c()).onSpeedingUpdated(-1.0f, SpeedAlertSeverity.NONE);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void d(com.google.android.libraries.navigation.internal.acv.al alVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void e(int i7) {
    }

    @Override // com.google.android.libraries.navigation.internal.ub.k
    public final void f(int i7, @Nullable com.google.android.libraries.navigation.internal.aco.bm.a aVar) {
        if (aVar != null && !this.f38255c.equals(aVar)) {
            this.f38255c = aVar;
        }
        this.f38256d = i7;
    }
}
