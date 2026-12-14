package f6;

import java.io.Serializable;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.p;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e extends a implements p, Serializable {
    private static final long serialVersionUID = -6728882245981L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f47519b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private volatile org.joda.time.a f47520f0;

    public e() {
        this(org.joda.time.e.b(), ISOChronology.V());
    }

    private void k() {
        if (this.f47519b == Long.MIN_VALUE || this.f47519b == Long.MAX_VALUE) {
            this.f47520f0 = this.f47520f0.L();
        }
    }

    @Override // org.joda.time.p
    public long G() {
        return this.f47519b;
    }

    @Override // org.joda.time.p
    public org.joda.time.a O() {
        return this.f47520f0;
    }

    protected org.joda.time.a l(org.joda.time.a aVar) {
        return org.joda.time.e.c(aVar);
    }

    protected void n(long j7) {
        this.f47519b = m(j7, this.f47520f0);
    }

    public e(long j7) {
        this(j7, ISOChronology.V());
    }

    public e(long j7, DateTimeZone dateTimeZone) {
        this(j7, ISOChronology.W(dateTimeZone));
    }

    public e(long j7, org.joda.time.a aVar) {
        this.f47520f0 = l(aVar);
        this.f47519b = m(j7, this.f47520f0);
        k();
    }

    protected long m(long j7, org.joda.time.a aVar) {
        return j7;
    }
}
