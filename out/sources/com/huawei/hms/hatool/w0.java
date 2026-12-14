package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.UserManager;

/* JADX INFO: loaded from: classes5.dex */
public class w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static w0 f43497c = new w0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43498a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f43499b = b.i();

    public static w0 b() {
        return f43497c;
    }

    @TargetApi(24)
    public boolean a() {
        if (!this.f43498a) {
            Context context = this.f43499b;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null) {
                this.f43498a = userManager.isUserUnlocked();
            } else {
                this.f43498a = false;
            }
        }
        return this.f43498a;
    }
}
