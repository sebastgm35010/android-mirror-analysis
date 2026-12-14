package com.google.android.libraries.navigation.internal.rr;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.logging.type.LogSeverity;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f34738a = j.e("com.google.android.libraries.navigation.internal.rr.e");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f34739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hw.c f34740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f34741d = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f34744g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f34745h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f34746i = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f34742e = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f34747j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f34748k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f34749l = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f34743f = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c f34750m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c f34751n = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f34752o = new c();

    public e(Application application, com.google.android.libraries.navigation.internal.hw.c cVar) {
        this.f34739b = application;
        this.f34740c = cVar;
    }

    public final void a() {
        int i7;
        c[] cVarArr = {this.f34741d, this.f34744g, this.f34745h, this.f34746i};
        int[] iArr = {com.google.android.libraries.navigation.internal.ef.f.f23811m, com.google.android.libraries.navigation.internal.ef.f.f23801c, com.google.android.libraries.navigation.internal.ef.f.f23806h, com.google.android.libraries.navigation.internal.ef.f.f23816r};
        int[] iArr2 = {com.google.android.libraries.navigation.internal.ef.f.f23810l, com.google.android.libraries.navigation.internal.ef.f.f23800b, com.google.android.libraries.navigation.internal.ef.f.f23805g, com.google.android.libraries.navigation.internal.ef.f.f23815q};
        int[] iArr3 = {com.google.android.libraries.navigation.internal.ef.h.A, com.google.android.libraries.navigation.internal.ef.h.f23862q, com.google.android.libraries.navigation.internal.ef.h.f23867v, com.google.android.libraries.navigation.internal.ef.h.M};
        int i8 = 0;
        while (true) {
            if (i8 >= 4) {
                break;
            }
            cVarArr[i8].add(new a(this, 95, iArr[i8], (Integer) 50));
            cVarArr[i8].add(new a(this, 145, iArr[i8], (Integer) 100));
            cVarArr[i8].add(new a(this, 190, iArr[i8], (Integer) 150));
            cVarArr[i8].add(new a(this, 280, iArr[i8], (Integer) 200));
            cVarArr[i8].add(new a(this, 370, iArr[i8], (Integer) 300));
            cVarArr[i8].add(new a(this, 460, iArr[i8], (Integer) 400));
            cVarArr[i8].add(new a(this, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, iArr[i8], (Integer) 500));
            cVarArr[i8].add(new a(this, 750, iArr[i8], (Integer) 600));
            cVarArr[i8].add(new a(this, 950, iArr[i8], Integer.valueOf(LogSeverity.EMERGENCY_VALUE)));
            cVarArr[i8].add(new d(this, 1300, iArr2[i8], 1000.0f));
            cVarArr[i8].add(new a(this, 1850, iArr3[i8], (Integer) null));
            cVarArr[i8].add(new d(this, Integer.MAX_VALUE, iArr2[i8], 1000.0f));
            i8++;
        }
        c[] cVarArr2 = {this.f34742e, this.f34747j, this.f34748k, this.f34749l};
        int[] iArr4 = {com.google.android.libraries.navigation.internal.ef.f.f23809k, com.google.android.libraries.navigation.internal.ef.f.f23799a, com.google.android.libraries.navigation.internal.ef.f.f23804f, com.google.android.libraries.navigation.internal.ef.f.f23814p};
        int[] iArr5 = {com.google.android.libraries.navigation.internal.ef.f.f23812n, com.google.android.libraries.navigation.internal.ef.f.f23802d, com.google.android.libraries.navigation.internal.ef.f.f23807i, com.google.android.libraries.navigation.internal.ef.f.f23817s};
        int[] iArr6 = {com.google.android.libraries.navigation.internal.ef.h.f23871z, com.google.android.libraries.navigation.internal.ef.h.f23861p, com.google.android.libraries.navigation.internal.ef.h.f23866u, com.google.android.libraries.navigation.internal.ef.h.L};
        int[] iArr7 = {com.google.android.libraries.navigation.internal.ef.h.f23870y, com.google.android.libraries.navigation.internal.ef.h.f23860o, com.google.android.libraries.navigation.internal.ef.h.f23865t, com.google.android.libraries.navigation.internal.ef.h.K};
        int[] iArr8 = {com.google.android.libraries.navigation.internal.ef.h.C, com.google.android.libraries.navigation.internal.ef.h.f23864s, com.google.android.libraries.navigation.internal.ef.h.f23869x, com.google.android.libraries.navigation.internal.ef.h.O};
        int[] iArr9 = {com.google.android.libraries.navigation.internal.ef.h.B, com.google.android.libraries.navigation.internal.ef.h.f23863r, com.google.android.libraries.navigation.internal.ef.h.f23868w, com.google.android.libraries.navigation.internal.ef.h.N};
        int i9 = 0;
        for (i7 = 4; i9 < i7; i7 = 4) {
            cVarArr2[i9].add(new a(this, 28.956001f, iArr4[i9], (Integer) 50));
            cVarArr2[i9].add(new a(this, 44.196f, iArr4[i9], (Integer) 100));
            cVarArr2[i9].add(new a(this, 57.912003f, iArr4[i9], (Integer) 150));
            cVarArr2[i9].add(new a(this, 85.344f, iArr4[i9], (Integer) 200));
            cVarArr2[i9].add(new a(this, 112.776f, iArr4[i9], (Integer) 300));
            cVarArr2[i9].add(new a(this, 140.20801f, iArr4[i9], (Integer) 400));
            cVarArr2[i9].add(new a(this, 167.64f, iArr4[i9], (Integer) 500));
            cVarArr2[i9].add(new a(this, 225.552f, iArr4[i9], (Integer) 600));
            cVarArr2[i9].add(new a(this, 289.56f, iArr4[i9], Integer.valueOf(LogSeverity.EMERGENCY_VALUE)));
            cVarArr2[i9].add(new a(this, 396.24f, iArr4[i9], (Integer) 1000));
            cVarArr2[i9].add(new a(this, 724.2048f, iArr6[i9], (Integer) null));
            cVarArr2[i9].add(new a(this, 1126.5408f, iArr7[i9], (Integer) null));
            cVarArr2[i9].add(new a(this, 1528.8768f, iArr8[i9], (Integer) null));
            cVarArr2[i9].add(new d(this, iArr5[i9]));
            cVarArr2[i9].add(new a(this, 2896.819f, iArr9[i9], (Integer) null));
            cVarArr2[i9].add(new d(this, Integer.MAX_VALUE, iArr5[i9], 1609.344f));
            i9++;
        }
        c[] cVarArr3 = {this.f34743f, this.f34750m, this.f34751n, this.f34752o};
        int[] iArr10 = {com.google.android.libraries.navigation.internal.ef.f.f23813o, com.google.android.libraries.navigation.internal.ef.f.f23803e, com.google.android.libraries.navigation.internal.ef.f.f23808j, com.google.android.libraries.navigation.internal.ef.f.f23818t};
        for (int i10 = 0; i10 < 4; i10++) {
            cVarArr3[i10].add(new a(this, 86.868004f, iArr10[i10], (Integer) 50));
            cVarArr3[i10].add(new a(this, 132.58801f, iArr10[i10], (Integer) 100));
            cVarArr3[i10].add(new a(this, 173.73601f, iArr10[i10], (Integer) 150));
            cVarArr3[i10].add(new a(this, 256.032f, iArr10[i10], (Integer) 200));
            cVarArr3[i10].add(new a(this, 338.328f, iArr10[i10], (Integer) 300));
            cVarArr3[i10].add(new a(this, 724.2048f, iArr6[i10], (Integer) null));
            cVarArr3[i10].add(new a(this, 1126.5408f, iArr7[i10], (Integer) null));
            cVarArr3[i10].add(new a(this, 1528.8768f, iArr8[i10], (Integer) null));
            cVarArr3[i10].add(new d(this, iArr5[i10]));
            cVarArr3[i10].add(new a(this, 2896.819f, iArr9[i10], (Integer) null));
            cVarArr3[i10].add(new d(this, Integer.MAX_VALUE, iArr5[i10], 1609.344f));
        }
    }
}
