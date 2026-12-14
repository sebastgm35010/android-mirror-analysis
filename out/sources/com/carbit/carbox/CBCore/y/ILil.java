package com.carbit.carbox.CBCore.y;

import android.app.Activity;
import android.content.Intent;
import android.os.IBinder;
import com.carbit.carbox.CBCore.b0.Lil;
import com.carbit.carbox.CBCore.b0.LlLI1;
import com.carbit.carbox.CBCore.b0.llL1ii;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class ILil {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m750O8oO888(IBinder iBinder, int i7, Intent intent) {
        LlLLL.m693O8oO888("ActivityManagerCompat", "finishActivity: token=" + iBinder + " code=" + i7 + " data=" + intent);
        if (IL.m758O()) {
            llL1ii.f169Ooo.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), iBinder, Integer.valueOf(i7), intent, 0);
        } else if (IL.m761o0o0()) {
            LlLI1.f81Ooo.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), iBinder, Integer.valueOf(i7), intent, Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m749O8oO888(Activity activity, int i7) {
        try {
            activity.setRequestedOrientation(i7);
        } catch (Throwable th) {
            th.printStackTrace();
            Activity activityM125O8oO888 = com.carbit.carbox.CBCore.b0.IL1Iii.f55o0o0.m125O8oO888(activity);
            while (true) {
                Activity activityM125O8oO889 = com.carbit.carbox.CBCore.b0.IL1Iii.f55o0o0.m125O8oO888(activityM125O8oO888);
                if (activityM125O8oO889 == null) {
                    try {
                        Lil.f74O8.m121O8oO888(com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]), com.carbit.carbox.CBCore.b0.IL1Iii.f52O.m125O8oO888(activityM125O8oO888), Integer.valueOf(i7));
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return;
                    }
                }
                activityM125O8oO888 = activityM125O8oO889;
            }
        }
    }
}
