package k5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.entity.AutoApp;
import net.easyconn.carman.utils.SPConstant;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f48717b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f48718a;

    public interface a {
        void a(List list);
    }

    private h() {
    }

    public static synchronized h a() {
        try {
            if (f48717b == null) {
                synchronized (h.class) {
                    try {
                        if (f48717b == null) {
                            f48717b = new h();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48717b;
    }

    public List b(Context context, a aVar) {
        List list = this.f48718a;
        if (list != null && list.size() != 0) {
            if (aVar != null) {
                aVar.a(this.f48718a);
            }
            return this.f48718a;
        }
        PackageManager packageManager = context.getPackageManager();
        ResolveInfo resolveInfo = null;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null) {
            return null;
        }
        List<ResolveInfo> listA = new g(packageManager).a(listQueryIntentActivities);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo2 : listA) {
            String str = resolveInfo2.activityInfo.packageName;
            if (str.equalsIgnoreCase(SPConstant.AUTO_PACKAGENAME)) {
                resolveInfo = resolveInfo2;
            } else {
                AutoApp autoApp = new AutoApp();
                autoApp.setAppName(resolveInfo2.loadLabel(packageManager).toString());
                autoApp.setAppPackage(str);
                arrayList.add(autoApp);
            }
        }
        this.f48718a = arrayList;
        if (resolveInfo != null) {
            AutoApp autoApp2 = new AutoApp();
            autoApp2.setAppName(resolveInfo.loadLabel(packageManager).toString());
            autoApp2.setAppPackage(SPConstant.AUTO_PACKAGENAME);
            arrayList.add(0, autoApp2);
        }
        if (aVar != null) {
            aVar.a(this.f48718a);
        }
        return arrayList;
    }
}
