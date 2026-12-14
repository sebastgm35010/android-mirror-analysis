package com.google.android.libraries.navigation.internal.gt;

import android.accounts.Account;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.aj;
import com.google.android.libraries.navigation.internal.go.i;
import com.google.android.libraries.navigation.internal.go.k;
import com.google.android.libraries.navigation.internal.go.o;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25245i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f25237a = i.f25076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f25238b = k.f25088a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f25239c = o.f25103a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.go.e f25240d = com.google.android.libraries.navigation.internal.go.e.f25065a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Account f25241e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public aj f25242f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dg f25243g = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.hb.b f25246j = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.go.a f25244h = com.google.android.libraries.navigation.internal.go.a.GMM_API;

    public c() {
        int i7 = e.f25248k;
    }

    public final void a(k kVar) {
        int i7 = kVar.f25091c;
        ar.d(i7 >= 0, "negative retryDelayMs: %s", i7);
        int i8 = kVar.f25092d;
        ar.d(i8 > 0, "maxAttempts < 1: %s", i8);
        long j7 = kVar.f25093e;
        ar.e(j7 >= 0, "negative singleAttemptTimeoutMs: %s", j7);
        this.f25238b = kVar;
    }

    public final void b(o oVar) {
        int i7 = oVar.f25105b;
        ar.d(i7 >= 0, "negative maxDelayMs: %s", i7);
        this.f25239c = oVar;
    }
}
