package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23074e;

    public i(long j7, long j8, int i7, int i8, long j9) {
        this.f23070a = j7;
        this.f23071b = j8;
        this.f23072c = i7;
        this.f23073d = i8;
        this.f23074e = j9;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("ble-beacon").g("eidmsb", this.f23070a).g("eidlsb", this.f23071b).d("rssi", this.f23072c).d("power", this.f23073d).g("timeNs", this.f23074e);
    }

    public final String toString() {
        return String.format(Locale.US, "EID: %s %s, rssi: %d, power: %d, timeNS: %d", Long.toHexString(this.f23070a), Long.toHexString(this.f23071b), Integer.valueOf(this.f23072c), Integer.valueOf(this.f23073d), Long.valueOf(this.f23074e));
    }
}
