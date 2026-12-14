package com.google.android.libraries.navigation.internal.kq;

import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public class aa implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f27696a;

    public aa(int i7) {
        ba.c(i7 > 0, "bad alias: %s", Integer.valueOf(i7));
        this.f27696a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.x
    public long a(long j7) {
        long j8 = this.f27696a;
        return j8 * (j7 / j8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aa) && this.f27696a == ((aa) obj).f27696a;
    }
}
