package f6;

import java.io.Serializable;
import org.joda.time.o;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f extends b implements o, Serializable {
    private static final long serialVersionUID = 2581698638990L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f47521b;

    protected f(long j7) {
        this.f47521b = j7;
    }

    @Override // org.joda.time.o
    public long G() {
        return this.f47521b;
    }
}
