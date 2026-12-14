package org.joda.time;

import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
final class q extends DateTimeZone {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final DateTimeZone f59733f0 = new q();
    private static final long serialVersionUID = -3513011772763289092L;

    public q() {
        super("UTC");
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j7) {
        return "UTC";
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j7) {
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffsetFromLocal(long j7) {
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j7) {
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return getID().hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return true;
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j7) {
        return j7;
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j7) {
        return j7;
    }

    @Override // org.joda.time.DateTimeZone
    public TimeZone toTimeZone() {
        return new SimpleTimeZone(0, getID());
    }
}
