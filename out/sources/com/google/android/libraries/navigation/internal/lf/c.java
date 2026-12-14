package com.google.android.libraries.navigation.internal.lf;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28277a;

    public c(Context context) {
        this.f28277a = context;
    }

    public final ApplicationInfo a(String str, int i7) throws PackageManager.NameNotFoundException {
        return this.f28277a.getPackageManager().getApplicationInfo(str, i7);
    }

    public final PackageInfo b(String str, int i7) throws PackageManager.NameNotFoundException {
        return this.f28277a.getPackageManager().getPackageInfo(str, i7);
    }
}
