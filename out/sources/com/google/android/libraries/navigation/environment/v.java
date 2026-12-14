package com.google.android.libraries.navigation.environment;

import android.app.Application;
import android.content.Context;
import com.google.android.material.timepicker.TimeModel;
import java.util.Iterator;
import java.util.Locale;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f6008a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.environment.v");

    public static synchronized void a(Context context) {
        com.google.android.libraries.navigation.internal.ze.bh bhVarE;
        try {
            Application applicationA = com.google.android.libraries.navigation.internal.aad.b.a(context);
            StringBuilder sb = new StringBuilder();
            Iterator it = com.google.android.libraries.navigation.internal.ya.bj.d(FileUtils.FILE_EXTENSION_SEPARATOR).g("6.0.2").iterator();
            while (it.hasNext()) {
                sb.append(String.format(Locale.US, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Integer.parseInt((String) it.next()))));
            }
            int i7 = Integer.parseInt(sb.toString());
            com.google.android.libraries.navigation.internal.wp.x xVarA = com.google.android.libraries.navigation.internal.wp.x.a(applicationA);
            if (xVarA == null) {
                bhVarE = com.google.android.libraries.navigation.internal.ze.bc.f42320a;
            } else {
                com.google.android.libraries.navigation.internal.wq.f fVarB = xVarA.b();
                int i8 = com.google.android.libraries.navigation.internal.aep.a.f18289a;
                bhVarE = fVarB.e(com.google.android.libraries.navigation.internal.wp.o.b(applicationA, "nav_android_sdk"), i7, new String[]{"MAPS_API", "GMM_REALTIME_COUNTERS", "NAVIGATION_SDK_COUNTERS"});
            }
            com.google.android.libraries.navigation.internal.ze.ax.m(bhVarE, new u(), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        } catch (Throwable th) {
            throw th;
        }
    }
}
