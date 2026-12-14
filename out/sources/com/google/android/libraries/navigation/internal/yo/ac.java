package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends b implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f40542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f40543d;

    static {
        new ac(506097522914230528L, 1084818905618843912L);
    }

    public ac(long j7, long j8) {
        ar.d(true, "The number of SipRound iterations (c=%s) during Compression must be positive.", 2);
        ar.d(true, "The number of SipRound iterations (d=%s) during Finalization must be positive.", 4);
        this.f40540a = 2;
        this.f40541b = 4;
        this.f40542c = j7;
        this.f40543d = j8;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public final n e() {
        return new ab(this.f40542c, this.f40543d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ac) {
            ac acVar = (ac) obj;
            int i7 = acVar.f40540a;
            if (this.f40542c == acVar.f40542c && this.f40543d == acVar.f40543d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (int) ((((long) (ac.class.hashCode() ^ 6)) ^ this.f40542c) ^ this.f40543d);
    }

    public final String toString() {
        return "Hashing.sipHash24(" + this.f40542c + SearchAddress.SEPARATOR + this.f40543d + ")";
    }
}
