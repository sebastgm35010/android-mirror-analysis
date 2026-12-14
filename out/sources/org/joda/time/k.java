package org.joda.time;

import java.io.Serializable;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends f6.c implements p, Serializable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final k f59727f0 = new k(0);
    private static final long serialVersionUID = 3299096530934209741L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f59728b;

    public k() {
        this.f59728b = e.b();
    }

    public static k f() {
        return new k();
    }

    @Override // org.joda.time.p
    public long G() {
        return this.f59728b;
    }

    @Override // org.joda.time.p
    public a O() {
        return ISOChronology.X();
    }

    public k(long j7) {
        this.f59728b = j7;
    }
}
