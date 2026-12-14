package com.google.android.libraries.geo.mapcore.renderer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class af implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f4511a = new af(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4515e;

    public af(long j7, long j8, long j9, long j10) {
        this.f4512b = j7;
        this.f4513c = j8;
        this.f4514d = j9;
        this.f4515e = j10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(af afVar) {
        if (afVar == null) {
            return 1;
        }
        long j7 = this.f4512b;
        long j8 = afVar.f4512b;
        if (j7 < j8) {
            return -1;
        }
        if (j7 != j8) {
            return 1;
        }
        long j9 = this.f4513c;
        long j10 = afVar.f4513c;
        if (j9 < j10) {
            return -1;
        }
        if (j9 != j10) {
            return 1;
        }
        long j11 = this.f4514d;
        long j12 = afVar.f4514d;
        if (j11 < j12) {
            return -1;
        }
        return j11 == j12 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof af)) {
            return false;
        }
        af afVar = (af) obj;
        return this.f4512b == afVar.f4512b && this.f4513c == afVar.f4513c && this.f4514d == afVar.f4514d && this.f4515e == afVar.f4515e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4512b), Long.valueOf(this.f4513c), Long.valueOf(this.f4514d), Long.valueOf(this.f4515e)});
    }

    public final String toString() {
        return "[plane: " + this.f4512b + ", grade: " + this.f4513c + ", within grade: " + this.f4514d + ", id: " + this.f4515e + "]";
    }
}
