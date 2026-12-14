package h6;

import j$.util.DesugarTimeZone;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends DateTimeZone {
    private static final long serialVersionUID = -3513011772763289092L;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f47888f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f47889g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f47890h0;

    public d(String str, String str2, int i7, int i8) {
        super(str);
        this.f47888f0 = str2;
        this.f47889g0 = i7;
        this.f47890h0 = i8;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return getID().equals(dVar.getID()) && this.f47890h0 == dVar.f47890h0 && this.f47889g0 == dVar.f47889g0;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j7) {
        return this.f47888f0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j7) {
        return this.f47889g0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffsetFromLocal(long j7) {
        return this.f47889g0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j7) {
        return this.f47890h0;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return getID().hashCode() + (this.f47890h0 * 37) + (this.f47889g0 * 31);
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return true;
    }

    @Override // org.joda.time.DateTimeZone
    public TimeZone toTimeZone() {
        String id = getID();
        if (id.length() != 6 || (!id.startsWith("+") && !id.startsWith("-"))) {
            return new SimpleTimeZone(this.f47889g0, getID());
        }
        return DesugarTimeZone.getTimeZone("GMT" + getID());
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j7) {
        return j7;
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j7) {
        return j7;
    }
}
