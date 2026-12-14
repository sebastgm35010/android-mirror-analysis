package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cl f17921a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f17922k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17923b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bd f17925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ce f17926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ck f17927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public cg f17928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cc f17929h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17931j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f17932l = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17924c = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17930i = "";

    static {
        cl clVar = new cl();
        f17921a = clVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cl.class, clVar);
    }

    private cl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17932l);
        }
        if (i8 == 2) {
            return new dk(f17921a, "\u0004\b\u0000\u0001\u0002D\b\u0000\u0000\u0005\u0002ဈ\u0000\u0003ᐉ\u0001\u0011ᐑ\u0003\u001bᐑ\u0002!ဈ\u0006\"ဇ\u0007#ᐑ\u0004Dᐑ\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", "e", com.umeng.analytics.pro.bc.aI, "j", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new cl();
        }
        if (i8 == 4) {
            return new by();
        }
        if (i8 == 5) {
            return f17921a;
        }
        if (i8 != 6) {
            this.f17932l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17922k;
        if (bcVar == null) {
            synchronized (cl.class) {
                try {
                    bcVar = f17922k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17921a);
                        f17922k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
