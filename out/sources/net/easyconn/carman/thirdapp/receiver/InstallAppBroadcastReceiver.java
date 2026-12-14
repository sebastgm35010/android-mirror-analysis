package net.easyconn.carman.thirdapp.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import f5.d;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import k5.f;
import net.easyconn.carman.thirdapp.entity.AppBaseEntity;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class InstallAppBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f57562b = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57563a = getClass().getSimpleName();

    private void c(Context context, String str) {
        AppInfo appInfoF;
        try {
            if ((context.getPackageManager().getApplicationInfo(str, 0).flags & 1) != 0 || (appInfoF = f.f(context, str)) == null) {
                return;
            }
            appInfoF.setType(1);
            f(appInfoF);
        } catch (PackageManager.NameNotFoundException e7) {
            L.e(this.f57563a, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(d dVar, d dVar2) {
        if (dVar == null) {
            return dVar2 == null ? 0 : -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        return dVar.getInstallActionOrder() - dVar2.getInstallActionOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int e(d dVar, d dVar2) {
        if (dVar == null) {
            return dVar2 == null ? 0 : -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        return dVar.getInstallActionOrder() - dVar2.getInstallActionOrder();
    }

    private void f(AppInfo appInfo) {
        List<d> list = f57562b;
        synchronized (list) {
            try {
                list.sort(new Comparator() { // from class: h5.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return InstallAppBroadcastReceiver.d((d) obj, (d) obj2);
                    }
                });
                for (d dVar : list) {
                    if (dVar != null) {
                        dVar.onPackageAdd(appInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g(AppInfo appInfo) {
        List<d> list = f57562b;
        synchronized (list) {
            try {
                list.sort(new Comparator() { // from class: h5.b
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return InstallAppBroadcastReceiver.e((d) obj, (d) obj2);
                    }
                });
                for (d dVar : list) {
                    if (dVar != null) {
                        dVar.onPackageRemove(appInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(d dVar) {
        List list = f57562b;
        synchronized (list) {
            try {
                if (!list.contains(dVar)) {
                    list.add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(AppBaseEntity appBaseEntity) {
        AppInfo appInfo = new AppInfo();
        appInfo.setType(appBaseEntity.getType());
        appInfo.setPackage_name(appBaseEntity.getPackage_name());
        g(appInfo);
    }

    public static void j(d dVar) {
        List list = f57562b;
        synchronized (list) {
            list.remove(dVar);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        L.v(this.f57563a, "InstallAppBroadcastReceiver onReceive");
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : "";
        if (TextUtils.isEmpty(schemeSpecificPart) || !schemeSpecificPart.equalsIgnoreCase(context.getPackageName())) {
            if (TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                L.d(this.f57563a, schemeSpecificPart + " add");
                g5.f.D().j0();
                c(context, schemeSpecificPart);
                return;
            }
            if (TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_REMOVED")) {
                L.d(this.f57563a, schemeSpecificPart + " remove");
                g5.f.D().j0();
                AppBaseEntity appBaseEntity = new AppBaseEntity();
                appBaseEntity.setPackage_name(schemeSpecificPart);
                i(appBaseEntity);
            }
        }
    }
}
