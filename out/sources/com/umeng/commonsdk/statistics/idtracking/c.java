package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.config.FieldManager;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47000a = ay.b().b(ay.f45995l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f47001b = "key_umeng_sp_honor_oaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47002c = "honor_oaid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f47003d;

    public c(Context context) {
        super(f47002c);
        this.f47003d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f47003d.getSharedPreferences(f47000a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f47001b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
