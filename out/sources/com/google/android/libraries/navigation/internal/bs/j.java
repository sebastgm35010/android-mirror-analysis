package com.google.android.libraries.navigation.internal.bs;

import com.mapbox.search.result.SearchAddress;
import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Duration f21115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Duration f21116b;

    public j(Duration duration, Duration duration2) {
        this.f21115a = duration;
        this.f21116b = duration2;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ab
    public final Duration a() {
        return this.f21116b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ab
    public final Duration b() {
        return this.f21115a;
    }

    public final boolean equals(Object obj) {
        Duration duration;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ab) {
            ab abVar = (ab) obj;
            if (this.f21115a.equals(abVar.b()) && ((duration = this.f21116b) != null ? duration.equals(abVar.a()) : abVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21115a.hashCode() ^ 1000003;
        Duration duration = this.f21116b;
        return (iHashCode * 1000003) ^ (duration == null ? 0 : duration.hashCode());
    }

    public final String toString() {
        Duration duration = this.f21116b;
        return "{" + String.valueOf(this.f21115a) + SearchAddress.SEPARATOR + String.valueOf(duration) + "}";
    }
}
