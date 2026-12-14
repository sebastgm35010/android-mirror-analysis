package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class id extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final id f17193a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17194k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hn f17196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f17197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f17198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ado.h f17199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public hx f17202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17203j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private nx f17204l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f17205m = 2;

    static {
        id idVar = new id();
        f17193a = idVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(id.class, idVar);
    }

    private id() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f17197d = bjVar;
        this.f17198e = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17205m);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17193a, "\u0001\t\u0000\u0001\u0001\f\t\u0000\u0002\u0001\u0001ᐉ\u0000\u0002ࠞ\u0004ࠞ\u0006ဉ\u0001\u0007ဇ\u0002\bဇ\u0003\nဉ\u0004\u000bဉ\u0005\fဇ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", gx.f17032a, "e", ib.f17187a, "f", "g", com.umeng.analytics.pro.bc.aM, "l", com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new id();
        }
        if (i8 == 4) {
            return new ia();
        }
        if (i8 == 5) {
            return f17193a;
        }
        if (i8 != 6) {
            this.f17205m = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17194k;
        if (bcVar == null) {
            synchronized (id.class) {
                try {
                    bcVar = f17194k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17193a);
                        f17194k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
