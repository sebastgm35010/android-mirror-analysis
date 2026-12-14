package com.huawei.hianalytics.mn.no.qr;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    private boolean mn = false;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private int f43004no = 4;

    private static String mn() {
        return "HiAnalyticsSDK_2.2.0.304" + com.huawei.hianalytics.mn.st.mn.mn();
    }

    public void no(int i7, String str, String str2) {
        if (i7 == 3) {
            Log.d(str, str2);
            return;
        }
        if (i7 == 4) {
            Log.i(str, str2);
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

    public void mn(int i7) {
        Log.i("HiAnalyticsSDK", "\n=======================================\n " + mn() + "\n=======================================");
        this.f43004no = i7;
        this.mn = true;
    }

    public boolean no(int i7) {
        return this.mn && i7 >= this.f43004no;
    }

    public void mn(int i7, String str, String str2) {
        no(i7, "HiAnalyticsSDK", str + "=> " + str2);
    }
}
