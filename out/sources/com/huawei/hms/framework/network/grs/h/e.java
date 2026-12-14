package com.huawei.hms.framework.network.grs.h;

import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43323a = "e";

    public static boolean a(Long l6) {
        if (l6 == null) {
            Logger.v(f43323a, "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l6.longValue() - System.currentTimeMillis() >= 0) {
                Logger.i(f43323a, "isSpExpire false.");
                return false;
            }
            Logger.i(f43323a, "isSpExpire true.");
            return true;
        } catch (NumberFormatException unused) {
            Logger.v(f43323a, "isSpExpire spValue NumberFormatException.");
        }
    }

    public static boolean a(Long l6, long j7) {
        if (l6 == null) {
            Logger.v(f43323a, "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l6.longValue() - (System.currentTimeMillis() + j7) >= 0) {
                Logger.v(f43323a, "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.v(f43323a, "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }
}
