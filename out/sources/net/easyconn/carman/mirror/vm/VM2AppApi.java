package net.easyconn.carman.mirror.vm;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.WhiteAppListV2Http;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class VM2AppApi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final VM2AppApi f56023d = new VM2AppApi();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f56024e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f56025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f56026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Comparator f56027c = new a();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(j5.a.C0227a c0227a, j5.a.C0227a c0227a2) {
            Integer num = c0227a.f48550e;
            if (num == null || c0227a2.f48550e == null) {
                return c0227a2.f48550e != null ? 1 : 0;
            }
            return num.intValue() - c0227a2.f48550e.intValue();
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f56031a;

        b(Runnable runnable) {
            this.f56031a = runnable;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WhiteAndBlackAppListResponse whiteAndBlackAppListResponse, String str) {
            List<WhiteAndBlackAppListResponse.AppListBean> appList = whiteAndBlackAppListResponse.getAppList();
            if (appList == null || appList.isEmpty()) {
                Runnable runnable = this.f56031a;
                if (runnable != null) {
                    net.easyconn.carman.j.p(runnable);
                    return;
                }
                return;
            }
            VM2AppApi.this.h(appList);
            Runnable runnable2 = this.f56031a;
            if (runnable2 != null) {
                net.easyconn.carman.j.p(runnable2);
            }
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_white_list", GsonUtils.toJson(appList));
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            if ((!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_added_list")) && !VM2AppApi.this.f56025a.isEmpty()) {
                VM2AppApi.this.h(new ArrayList(VM2AppApi.this.f56025a));
            }
            if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "SP_APP_IS_NOT_FULL", false)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new WhiteAndBlackAppListResponse.AppListBean());
                VM2AppApi.this.h(arrayList);
            }
            Runnable runnable = this.f56031a;
            if (runnable != null) {
                net.easyconn.carman.j.p(runnable);
            }
        }
    }

    class c implements AppIconLoadListener {
        c() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
        }
    }

    private VM2AppApi() {
        int i7;
        int i8;
        ArrayList arrayList = new ArrayList();
        this.f56025a = arrayList;
        String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_white_list", null);
        L.d("VM2AppApi", "init savedSp: " + string);
        if (!TextUtils.isEmpty(string) && !SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "SP_APP_IS_NOT_FULL", false)) {
            arrayList.addAll((List) GsonUtils.fromJson(string, new TypeToken<List<WhiteAndBlackAppListResponse.AppListBean>>() { // from class: net.easyconn.carman.mirror.vm.VM2AppApi.1
            }.getType()));
        } else if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "SP_APP_IS_NOT_FULL", false)) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(net.easyconn.carman.common.base.x.a());
            L.d("VM2AppApi", "app white list:" + Arrays.toString(canControlAndThrowing.toArray()));
            HashMap map = new HashMap();
            for (int i9 = 0; i9 < canControlAndThrowing.size(); i9++) {
                map.put((String) canControlAndThrowing.get(i9), Integer.valueOf(i9));
            }
            int size = map.size();
            ArrayList arrayList3 = new ArrayList();
            for (AppInfo appInfo : g5.f.D().y()) {
                if (appInfo != null && !"blank".equals(appInfo.getPackage_name())) {
                    Integer num = (Integer) map.get(appInfo.getPackage_name());
                    if (num != null) {
                        int iIntValue = num.intValue();
                        i8 = size;
                        size = iIntValue;
                    } else {
                        i8 = size + 1;
                    }
                    arrayList3.add(new j5.a.C0227a(appInfo, true, Integer.valueOf(size)));
                    size = i8;
                }
            }
            Collections.sort(arrayList3, this.f56027c);
            ArrayList arrayList4 = new ArrayList();
            for (AppInfo appInfo2 : g5.f.D().E()) {
                if (appInfo2 != null && !"blank".equals(appInfo2.getPackage_name())) {
                    Integer num2 = (Integer) map.get(appInfo2.getPackage_name());
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        i7 = size;
                        size = iIntValue2;
                    } else {
                        i7 = size + 1;
                    }
                    arrayList4.add(new j5.a.C0227a(appInfo2, false, Integer.valueOf(size)));
                    size = i7;
                }
            }
            Collections.sort(arrayList4, this.f56027c);
            ArrayList<j5.a.C0227a> arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList3);
            arrayList5.addAll(arrayList4);
            for (j5.a.C0227a c0227a : arrayList5) {
                WhiteAndBlackAppListResponse.AppListBean appListBean = new WhiteAndBlackAppListResponse.AppListBean();
                appListBean.setAppName(c0227a.f48547b.getName());
                appListBean.setPackageName(c0227a.f48547b.getPackage_name());
                arrayList2.add(appListBean);
            }
            this.f56025a.addAll(arrayList2);
            L.d("VM2AppApi", "init local app list: " + this.f56025a.size());
        }
        ArrayList arrayList6 = new ArrayList();
        this.f56026b = arrayList6;
        String string2 = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_added_list", null);
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        arrayList6.addAll((List) GsonUtils.fromJson(string2, new TypeToken<List<WhiteAndBlackAppListResponse.AppListBean>>() { // from class: net.easyconn.carman.mirror.vm.VM2AppApi.2
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(List list) {
        int i7;
        int i8;
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z6 = !SpUtil.contains(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_added_list");
        L.d("VM2AppApi", "handleListResult: " + list.size() + ", autoAddedFirst: " + z6);
        boolean z7 = false;
        if (!SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "SP_APP_IS_NOT_FULL", false)) {
            this.f56025a.clear();
            for (int i9 = 0; i9 < list.size(); i9++) {
                WhiteAndBlackAppListResponse.AppListBean appListBean = (WhiteAndBlackAppListResponse.AppListBean) list.get(i9);
                k(appListBean, i9);
                this.f56025a.add(appListBean);
                if (z6 && !appListBean.isBeta() && i(appListBean.getPackageName())) {
                    this.f56026b.add(appListBean);
                }
            }
            if (z6) {
                l();
                return;
            }
            Iterator it = this.f56026b.iterator();
            while (it.hasNext()) {
                WhiteAndBlackAppListResponse.AppListBean appListBean2 = (WhiteAndBlackAppListResponse.AppListBean) it.next();
                if (!this.f56025a.contains(appListBean2)) {
                    it.remove();
                    L.d("VM2AppApi", "remove app-> " + appListBean2.getAppName());
                    z7 = true;
                }
            }
            if (z7) {
                l();
                return;
            }
            return;
        }
        L.d("VM2AppApi", "app is not full, skip update");
        this.f56025a.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(net.easyconn.carman.common.base.x.a());
        L.d("VM2AppApi", "app white list:" + Arrays.toString(canControlAndThrowing.toArray()));
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < canControlAndThrowing.size(); i10++) {
            map.put((String) canControlAndThrowing.get(i10), Integer.valueOf(i10));
        }
        int size = map.size();
        ArrayList arrayList2 = new ArrayList();
        for (AppInfo appInfo : g5.f.D().y()) {
            if (appInfo != null && !"blank".equals(appInfo.getPackage_name())) {
                Integer num = (Integer) map.get(appInfo.getPackage_name());
                if (num != null) {
                    int iIntValue = num.intValue();
                    i8 = size;
                    size = iIntValue;
                } else {
                    i8 = size + 1;
                }
                arrayList2.add(new j5.a.C0227a(appInfo, true, Integer.valueOf(size)));
                size = i8;
            }
        }
        Collections.sort(arrayList2, this.f56027c);
        ArrayList arrayList3 = new ArrayList();
        for (AppInfo appInfo2 : g5.f.D().E()) {
            if (appInfo2 != null && !"blank".equals(appInfo2.getPackage_name())) {
                Integer num2 = (Integer) map.get(appInfo2.getPackage_name());
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    i7 = size;
                    size = iIntValue2;
                } else {
                    i7 = size + 1;
                }
                arrayList3.add(new j5.a.C0227a(appInfo2, false, Integer.valueOf(size)));
                size = i7;
            }
        }
        Collections.sort(arrayList3, this.f56027c);
        ArrayList<j5.a.C0227a> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (j5.a.C0227a c0227a : arrayList4) {
            WhiteAndBlackAppListResponse.AppListBean appListBean3 = new WhiteAndBlackAppListResponse.AppListBean();
            appListBean3.setAppName(c0227a.f48547b.getName());
            appListBean3.setPackageName(c0227a.f48547b.getPackage_name());
            arrayList.add(appListBean3);
        }
        this.f56025a.addAll(arrayList);
        L.d("VM2AppApi", "init local app list: " + this.f56025a.size());
    }

    public static boolean i(String str) {
        try {
            net.easyconn.carman.common.base.x.a().getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private void k(WhiteAndBlackAppListResponse.AppListBean appListBean, int i7) {
        if (i7 > 9) {
            return;
        }
        AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap((Context) net.easyconn.carman.common.base.x.a(), appListBean.getPackageName(), (AppIconLoadListener) new c(), true, appListBean.getIconPath());
    }

    public List c() {
        return this.f56026b;
    }

    public void d() {
        e(null);
    }

    public void e(Runnable runnable) {
        if (SystemClock.uptimeMillis() - f56024e >= 1000) {
            f56024e = SystemClock.uptimeMillis();
            WhiteAppListV2Http whiteAppListV2Http = new WhiteAppListV2Http();
            whiteAppListV2Http.setOnJsonHttpResponseListener(new b(runnable));
            whiteAppListV2Http.post();
            return;
        }
        L.w("VM2AppApi", "skip fast request");
        if (runnable != null) {
            L.d("VM2AppApi", "dismiss loading dialog: " + runnable);
            net.easyconn.carman.common.base.mirror.y.b();
        }
    }

    public List f() {
        return this.f56025a;
    }

    public List g() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = new ArrayList(this.f56025a);
        arrayList.sort(new net.easyconn.carman.mirror.vm.c(this.f56026b));
        L.d("VM2AppApi", "sort cost: " + (SystemClock.uptimeMillis() - jUptimeMillis));
        return arrayList;
    }

    public boolean j() {
        return this.f56025a.isEmpty();
    }

    public void l() {
        L.d("VM2AppApi", "saveAddedAppList: " + this.f56026b.size());
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "shared_vm2_app_added_list", GsonUtils.toJson(this.f56026b));
    }
}
