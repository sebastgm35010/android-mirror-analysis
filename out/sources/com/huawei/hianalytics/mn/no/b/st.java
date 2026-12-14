package com.huawei.hianalytics.mn.no.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: classes5.dex */
public class st {
    private static st mn = new st();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private boolean f42969no = false;
    private Context op = com.huawei.hianalytics.mn.mn.no.a();

    private st() {
    }

    public static st mn() {
        return mn;
    }

    @TargetApi(24)
    public boolean no() {
        if (!this.f42969no) {
            Context context = this.op;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null) {
                this.f42969no = userManager.isUserUnlocked();
            } else {
                this.f42969no = false;
            }
        }
        return this.f42969no;
    }
}
