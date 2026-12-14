package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yu.de;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f13174a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f13175j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13176b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public de f13183i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.b f13184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f13185l = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13177c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13178d = "";

    static {
        al alVar = new al();
        f13174a = alVar;
        bi.E(al.class, alVar);
    }

    private al() {
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13185l);
        }
        if (i8 == 2) {
            return new dk(f13174a, "\u0001\u0007\u0000\u0001\u0004\u001b\u0007\u0000\u0000\u0001\u0004ᐉ\u0004\u0007᠌\u0010\tဈ\u0001\u000fင\u0006\u0011ဈ\u0000\u0014ဇ\t\u001bဉ\u0016", new Object[]{"b", "k", com.umeng.analytics.pro.bc.aM, u.f13293a, "d", "e", com.umeng.analytics.pro.bc.aL, "f", com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f13174a;
        }
        if (i8 != 6) {
            this.f13185l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13175j;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f13175j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13174a);
                        f13175j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
