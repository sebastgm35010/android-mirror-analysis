package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes7.dex */
public class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47020a = "mac";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f47021b;

    public g(Context context) {
        super("mac");
        this.f47021b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            return DeviceConfig.getMac(this.f47021b);
        } catch (Exception e7) {
            if (AnalyticsConstants.UM_DEBUG) {
                e7.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f47021b, e7);
            return null;
        }
    }
}
