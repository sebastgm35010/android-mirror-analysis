package com.huawei.hms.hatool;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43514a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43515b = 4;

    public static String a() {
        return "FormalHASDK_2.2.0.313" + k1.a();
    }

    public void b(int i7, String str, String str2) {
        a(i7, "FormalHASDK", str + "=> " + str2);
    }

    public void a(int i7) {
        Log.i("FormalHASDK", System.lineSeparator() + "======================================= " + System.lineSeparator() + a() + "" + System.lineSeparator() + "=======================================");
        this.f43515b = i7;
        this.f43514a = true;
    }

    public boolean b(int i7) {
        return this.f43514a && i7 >= this.f43515b;
    }

    public void a(int i7, String str, String str2) {
        if (i7 == 3) {
            Log.d(str, str2);
            return;
        }
        if (i7 == 5) {
            Log.w(str, str2);
        } else if (i7 != 6) {
            Log.i(str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
