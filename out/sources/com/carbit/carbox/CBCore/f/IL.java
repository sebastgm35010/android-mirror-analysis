package com.carbit.carbox.CBCore.f;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.pm.InstallOption;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.f.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final AtomicBoolean f317O8oO888 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final Map<String, IBinder> f318Ooo = new HashMap();

    private IL() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IBinder m234O8oO888(String str) {
        Object objM236Ooo = m236Ooo(str);
        if (objM236Ooo != null) {
            return (IBinder) objM236Ooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Object m236Ooo(String str) {
        return f318Ooo.get(str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m235O8oO888(Context context) {
        if (f317O8oO888.getAndSet(true)) {
            return;
        }
        LlLLL.m693O8oO888("ServiceManager", "startup() context:" + context);
        com.carbit.carbox.CBCore.e.ILil.m188();
        Map<String, IBinder> map = f318Ooo;
        map.put("package_manager", com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo());
        map.put("activity_manager", com.carbit.carboxcore.core.system.am.IL1Iii.m915Ooo());
        map.put("job_manager", com.carbit.carboxcore.core.system.am.ILil.m917Ooo());
        map.put("storage_manager", com.carbit.carboxcore.core.system.os.IL1Iii.m961Ooo());
        map.put("user_manager", com.carbit.carboxcore.core.system.user.IL1Iii.m1199Ooo());
        map.put("account_manager", com.carbit.carboxcore.core.system.accounts.IL1Iii.m865Ooo());
        map.put("location_manager", com.carbit.carboxcore.core.system.location.IL1Iii.m928Ooo());
        map.put("notification_manager", com.carbit.carboxcore.core.system.notification.IL1Iii.m946Ooo());
        map.put("central_management", com.carbit.carboxcore.core.system.pm.IL.m1121O8());
        for (IBinder iBinder : map.values()) {
            if (iBinder instanceof ILil) {
                ((ILil) iBinder).mo220O8oO888();
            }
        }
        for (String str : com.carbit.carbox.CBCore.e.IL1Iii.m166O8oO888()) {
            try {
                if (!com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().isInstalled(str, -1)) {
                    com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().installPackageAsUser(com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.m1234Ooo(), -1);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }
}
