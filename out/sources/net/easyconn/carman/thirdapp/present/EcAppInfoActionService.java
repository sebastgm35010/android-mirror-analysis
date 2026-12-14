package net.easyconn.carman.thirdapp.present;

import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import f2.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.thirdapp.IAppAction;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class EcAppInfoActionService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f57554b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final IAppAction.Stub f57555f0;

    class a extends IAppAction.Stub {

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f57558g0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57556b = false;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private List f57557f0 = null;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final Comparator f57559h0 = new C0299a();

        /* JADX INFO: renamed from: net.easyconn.carman.thirdapp.present.EcAppInfoActionService$a$a, reason: collision with other inner class name */
        class C0299a implements Comparator {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Pattern f57560b = Pattern.compile("\\p{Punct}|\\s");

            C0299a() {
            }

            private String b(String str) {
                return this.f57560b.matcher(str).replaceAll("").trim();
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(AppInfo appInfo, AppInfo appInfo2) {
                if (appInfo == null && appInfo2 == null) {
                    return 0;
                }
                if (appInfo == null || appInfo.getName() == null) {
                    return -1;
                }
                if (appInfo2 == null || appInfo2.getName() == null) {
                    return 1;
                }
                char[] charArray = b(appInfo.getName()).toCharArray();
                char[] charArray2 = b(appInfo2.getName()).toCharArray();
                int iMin = Math.min(charArray.length, charArray2.length);
                for (int i7 = 0; i7 < iMin; i7++) {
                    char c7 = charArray[i7];
                    char c8 = charArray2[i7];
                    if (c7 != c8) {
                        if (c7 <= 127 || c8 <= 127) {
                            if (c7 > 127) {
                                return -1;
                            }
                            if (c8 > 127) {
                                return 1;
                            }
                            return c7 - c8;
                        }
                        String[] strArrC = g1.a.c(c7);
                        String[] strArrC2 = g1.a.c(c8);
                        if ((strArrC == null || strArrC.length == 0) && (strArrC2 == null || strArrC2.length == 0)) {
                            return c7 - c8;
                        }
                        if (strArrC == null || strArrC.length == 0) {
                            return -1;
                        }
                        if (strArrC2 == null || strArrC2.length == 0) {
                            return 1;
                        }
                        if (!strArrC[0].equalsIgnoreCase(strArrC2[0])) {
                            return strArrC[0].compareTo(strArrC2[0]);
                        }
                    }
                }
                if (charArray2.length == charArray.length) {
                    return 0;
                }
                return charArray2.length > charArray.length ? 1 : -1;
            }
        }

        a() {
        }

        private List a(List list, PackageManager packageManager) {
            if (list == null || list.isEmpty() || packageManager == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it.next();
                String str = resolveInfo.activityInfo.packageName;
                if (EcAppInfoActionService.f57554b.contains(str) || "net.easyconn.carman".equalsIgnoreCase(str) || "com.baidu.carlife".equalsIgnoreCase(str) || "net.easyconn.carman.neutral".equalsIgnoreCase(str) || "net.easyconn.carman.hzsc".equalsIgnoreCase(str) || "com.huawei.vassistant".equalsIgnoreCase(str) || "com.kugou.android".equalsIgnoreCase(str) || "net.easycon.carman.xiaoruipai".equalsIgnoreCase(str) || "com.carbit.android.edrivelight".equalsIgnoreCase(str) || x.a().getPackageName().equals(str)) {
                    L.d("EcAppInfoActionService", "skip add package = " + str);
                } else {
                    String string = resolveInfo.activityInfo.loadLabel(packageManager).toString();
                    AppInfo appInfo = new AppInfo();
                    appInfo.setName(string);
                    appInfo.setPackage_name(str);
                    appInfo.setIs_landscape_srceen(this.f57558g0);
                    appInfo.setType(1);
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                        appInfo.setVersionCode(packageInfo.versionCode);
                        appInfo.setVersionName(packageInfo.versionName);
                    } catch (PackageManager.NameNotFoundException e7) {
                        e7.printStackTrace();
                    }
                    if (arrayList.contains(appInfo)) {
                        L.d("EcAppInfoActionService", "has add package = " + str + ", name = " + string);
                    } else {
                        arrayList.add(appInfo);
                    }
                }
            }
            L.d("EcAppInfoActionService", "all appInfos = " + this);
            return arrayList;
        }

        @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
        public synchronized List getAllLauncherPackage() {
            try {
                if (this.f57557f0 == null || this.f57556b) {
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.LAUNCHER");
                    this.f57557f0 = x.a().getPackageManager().queryIntentActivities(intent, 0);
                    this.f57556b = false;
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f57557f0;
        }

        @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
        public List getInstalledApps() {
            PackageManager packageManager = x.a().getPackageManager();
            List allLauncherPackage = getAllLauncherPackage();
            this.f57557f0 = allLauncherPackage;
            List listA = a(allLauncherPackage, packageManager);
            listA.sort(this.f57559h0);
            return listA;
        }

        @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
        public void setDefaultOrientation(int i7) {
            this.f57558g0 = i7;
        }

        @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
        public void setNeedUpdate(boolean z6) {
            this.f57556b = z6;
        }

        @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
        public void sortList(List list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            list.sort(this.f57559h0);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f57554b = arrayList;
        arrayList.add("net.easyconn.carman");
        arrayList.add("com.baidu.carlife");
        arrayList.add("net.easyconn.carman.neutral");
        arrayList.add("net.easyconn.carman.hzsc");
        arrayList.add("com.huawei.vassistant");
        arrayList.add("com.kugou.android");
        arrayList.add("net.easyconn.motofun.wws");
        arrayList.add("net.easyconn.easyride.wws");
        arrayList.add("net.easyconn.carman.wws");
        f57555f0 = new a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return f57555f0;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        x.b(getApplication());
        L.init(this);
        L.setLogLevel(b.e().k());
    }
}
