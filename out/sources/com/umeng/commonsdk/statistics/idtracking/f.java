package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47018a = "imei";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f47019b;

    public f(Context context) {
        super("imei");
        this.f47019b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getImeiNew(this.f47019b);
    }
}
