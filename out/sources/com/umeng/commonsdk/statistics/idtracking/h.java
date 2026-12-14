package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.config.FieldManager;

/* JADX INFO: loaded from: classes7.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47022a = ay.b().b(ay.f45995l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f47023b = "key_umeng_sp_oaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f47024c = "key_umeng_sp_oaid_required_time";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f47025d = "oaid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f47026e;

    public h(Context context) {
        super(f47025d);
        this.f47026e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f47026e.getSharedPreferences(f47022a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f47023b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
