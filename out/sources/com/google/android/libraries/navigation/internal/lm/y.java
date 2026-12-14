package com.google.android.libraries.navigation.internal.lm;

import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f28382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f28387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f28389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public WorkSource f28393m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lj.a f28394n;

    public y(z zVar) {
        int i7 = zVar.f28395a;
        long j7 = zVar.f28396b;
        this.f28381a = 102;
        this.f28383c = -1L;
        this.f28384d = 0L;
        this.f28385e = Long.MAX_VALUE;
        this.f28386f = Integer.MAX_VALUE;
        this.f28387g = 0.0f;
        boolean z6 = true;
        this.f28388h = true;
        this.f28389i = -1L;
        this.f28390j = 0;
        this.f28391k = 0;
        this.f28392l = false;
        this.f28393m = null;
        this.f28394n = null;
        ba.b(j7 >= 0, "intervalMillis must be greater than or equal to 0");
        this.f28382b = j7;
        ag.b(i7);
        this.f28381a = i7;
        long j8 = zVar.f28397c;
        ba.b(j8 == -1 || j8 >= 0, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
        this.f28383c = j8;
        long j9 = zVar.f28398d;
        ba.b(j9 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
        this.f28384d = j9;
        long j10 = zVar.f28399e;
        ba.b(j10 > 0, "durationMillis must be greater than 0");
        this.f28385e = j10;
        int i8 = zVar.f28400f;
        ba.b(i8 > 0, "maxUpdates must be greater than 0");
        this.f28386f = i8;
        float f7 = zVar.f28401g;
        ba.b(f7 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
        this.f28387g = f7;
        this.f28388h = zVar.f28402h;
        b(zVar.f28403i);
        a(zVar.f28404j);
        c(zVar.f28405k);
        this.f28392l = zVar.f28406l;
        this.f28393m = zVar.f28407m;
        com.google.android.libraries.navigation.internal.lj.a aVar = zVar.f28408n;
        if (aVar != null && aVar.a()) {
            z6 = false;
        }
        ba.a(z6);
        this.f28394n = aVar;
    }

    public final void a(int i7) {
        int i8;
        boolean z6 = true;
        if (i7 == 0 || i7 == 1) {
            i8 = i7;
        } else {
            i8 = 2;
            if (i7 != 2) {
                z6 = false;
                i8 = i7;
            }
        }
        ba.c(z6, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i8));
        this.f28390j = i7;
    }

    public final void b(long j7) {
        boolean z6 = true;
        if (j7 != -1 && j7 < 0) {
            z6 = false;
        }
        ba.b(z6, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
        this.f28389i = j7;
    }

    public final void c(int i7) {
        int i8;
        boolean z6 = true;
        if (i7 == 0 || i7 == 1) {
            i8 = i7;
        } else {
            i8 = 2;
            if (i7 != 2) {
                z6 = false;
                i8 = i7;
            }
        }
        ba.c(z6, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i8));
        this.f28391k = i7;
    }
}
