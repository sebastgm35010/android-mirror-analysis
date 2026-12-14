package com.google.android.libraries.navigation.internal.ij;

import android.app.ActivityManager;
import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.an;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static an f26361a = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    public static int a(Context context) {
        if (f26361a.g()) {
            return ((Integer) f26361a.c()).intValue();
        }
        an anVarI = an.i(Integer.valueOf(((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getDeviceConfigurationInfo().reqGlEsVersion));
        f26361a = anVarI;
        return ((Integer) anVarI.c()).intValue();
    }
}
