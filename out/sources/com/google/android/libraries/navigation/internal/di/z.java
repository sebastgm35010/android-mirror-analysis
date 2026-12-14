package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f22751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f22752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f22754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f22755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f22756g;

    public z(double d7, double d8, float f7, k kVar, long j7, boolean z6, long j8) {
        this.f22751b = d7;
        this.f22752c = d8;
        this.f22753d = f7;
        this.f22754e = kVar;
        this.f22750a = j7;
        this.f22755f = z6;
        this.f22756g = j8;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final boolean A() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double c() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long k() {
        return this.f22754e.k();
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long l() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final com.google.android.libraries.navigation.internal.ado.h r() {
        com.google.android.libraries.navigation.internal.ado.g gVarA = t.a(this.f22751b, this.f22752c, this.f22753d);
        int i7 = com.google.android.libraries.navigation.internal.ado.l.f15500b;
        if (!gVarA.f15117b.G()) {
            gVarA.x();
        }
        bi biVar = gVarA.f15117b;
        com.google.android.libraries.navigation.internal.ado.h hVar = (com.google.android.libraries.navigation.internal.ado.h) biVar;
        com.google.android.libraries.navigation.internal.ado.h hVar2 = com.google.android.libraries.navigation.internal.ado.h.f15459a;
        int i8 = i7 - 2;
        if (i7 == 0) {
            throw null;
        }
        hVar.f15462c = i8;
        hVar.f15461b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.ado.j.aj;
        if (!biVar.G()) {
            gVarA.x();
        }
        com.google.android.libraries.navigation.internal.ado.h hVar3 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
        int i10 = i9 - 2;
        if (i9 == 0) {
            throw null;
        }
        hVar3.f15463d = i10;
        hVar3.f15461b |= 2;
        if (this.f22755f) {
            long micros = TimeUnit.MILLISECONDS.toMicros(this.f22756g);
            if (!gVarA.f15117b.G()) {
                gVarA.x();
            }
            com.google.android.libraries.navigation.internal.ado.h hVar4 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
            hVar4.f15461b |= 4;
            hVar4.f15464e = micros;
        }
        return (com.google.android.libraries.navigation.internal.ado.h) gVarA.v();
    }
}
