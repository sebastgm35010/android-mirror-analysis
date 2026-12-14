package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45918a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45922e = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45921d = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45920c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45919b = -1;

    public al(String str) {
        this.f45918a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f45918a.contains("-")) {
                this.f45921d = Integer.valueOf(this.f45918a).intValue();
                this.f45922e = false;
                return;
            }
            String[] strArrSplit = this.f45918a.split("-");
            if (strArrSplit.length == 2) {
                this.f45919b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.f45920c = iIntValue;
                if (this.f45919b < 1) {
                    this.f45919b = 1;
                }
                if (iIntValue > 24) {
                    this.f45920c = 24;
                }
            }
            this.f45922e = true;
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i7) {
        int i8;
        if (this.f45922e) {
            int i9 = this.f45919b;
            if (i9 != -1 && (i8 = this.f45920c) != -1 && i7 >= i9 && i7 <= i8) {
                return true;
            }
        } else {
            int i10 = this.f45921d;
            if (i10 != -1 && i7 == i10) {
                return true;
            }
        }
        return false;
    }
}
