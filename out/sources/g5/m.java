package g5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PageSetting;

/* JADX INFO: loaded from: classes8.dex */
public class m implements f5.d, f5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j5.a f47725b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Context f47726f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f47727g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private List f47728h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Comparator f47729i0 = new a();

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

    public m(j5.a aVar, Context context) {
        this.f47725b = aVar;
        this.f47726f0 = context;
        InstallAppBroadcastReceiver.h(this);
        f.D().t(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(f fVar) {
        L.d("MirrorManageAppNewPresenter", "onDeleteAction() current AppInfosize: " + fVar.x());
        PageSetting.getInstance().notifyReset(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(f fVar) {
        L.d("MirrorManageAppNewPresenter", "onInsertAction() current AppInfosize: " + fVar.x());
        PageSetting.getInstance().notifyReset(0);
    }

    public int c(List list, List list2) {
        int size = list.size();
        int size2 = list2.size();
        int size3 = f.D().y().size();
        int i7 = (size + size3) - size2;
        L.d("MirrorManageAppNewPresenter", String.format("getTotalSize() addSize:%s removeSize:%s currentSize:%s totalSize:%s", Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(size3), Integer.valueOf(i7)));
        return i7 - 1;
    }

    public void f() {
        int i7;
        int i8;
        ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(this.f47726f0);
        L.d("MirrorManageAppNewPresenter", "app white list:" + Arrays.toString(canControlAndThrowing.toArray()));
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < canControlAndThrowing.size(); i9++) {
            map.put((String) canControlAndThrowing.get(i9), Integer.valueOf(i9));
        }
        int size = map.size();
        ArrayList arrayList = new ArrayList();
        for (AppInfo appInfo : f.D().y()) {
            if (appInfo != null && !"blank".equals(appInfo.getPackage_name())) {
                Integer num = (Integer) map.get(appInfo.getPackage_name());
                if (num != null) {
                    int iIntValue = num.intValue();
                    i8 = size;
                    size = iIntValue;
                } else {
                    i8 = size + 1;
                }
                arrayList.add(new j5.a.C0227a(appInfo, true, Integer.valueOf(size)));
                size = i8;
            }
        }
        Collections.sort(arrayList, this.f47729i0);
        ArrayList arrayList2 = new ArrayList();
        for (AppInfo appInfo2 : f.D().E()) {
            if (appInfo2 != null && !"blank".equals(appInfo2.getPackage_name())) {
                Integer num2 = (Integer) map.get(appInfo2.getPackage_name());
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    i7 = size;
                    size = iIntValue2;
                } else {
                    i7 = size + 1;
                }
                arrayList2.add(new j5.a.C0227a(appInfo2, false, Integer.valueOf(size)));
                size = i7;
            }
        }
        Collections.sort(arrayList2, this.f47729i0);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        j5.a aVar = this.f47725b;
        if (aVar != null) {
            aVar.i(arrayList3);
        }
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 2;
    }

    public void h() {
        InstallAppBroadcastReceiver.j(this);
        f.D().h0(this);
    }

    public void i(List list, List list2) {
        List list3;
        if (list.isEmpty() && list2.isEmpty()) {
            return;
        }
        final f fVarD = f.D();
        if (list2.size() > 0) {
            fVarD.a0(fVarD.F("blank"), list2, new f.e() { // from class: g5.k
                @Override // g5.f.e
                public final void a() {
                    m.d(fVarD);
                }
            });
        }
        if (list.size() > 0) {
            L.d("MirrorManageAppNewPresenter", "update() thirdPartyLandSpace: " + this.f47727g0 + " portraitPackageNameList: " + this.f47728h0);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                int i7 = 1;
                if (this.f47727g0 && ((list3 = this.f47728h0) == null || !list3.contains(appInfo.getPackage_name()))) {
                    i7 = 2;
                }
                appInfo.setIs_landscape_srceen(i7);
                L.d("MirrorManageAppNewPresenter", String.format("pre onInsertAction() %s orientation: %s", appInfo.getPackage_name(), Integer.valueOf(i7)));
            }
            fVarD.c0(fVarD.F("blank"), list, new f.h() { // from class: g5.l
                @Override // g5.f.h
                public final void a() {
                    m.e(fVarD);
                }
            });
        }
    }

    @Override // f5.b
    public void onDeleteAction(int i7, String str) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, String str) {
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
        j5.a aVar = this.f47725b;
        if (aVar != null) {
            aVar.onPackageAdd(appInfo);
        }
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
        j5.a aVar = this.f47725b;
        if (aVar != null) {
            aVar.onPackageRemove(appInfo);
        }
    }

    @Override // f5.b
    public void onDeleteAction(int i7, List list) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, List list) {
    }

    public void g() {
    }

    @Override // f5.b
    public void onMoveAction(int i7, int i8) {
    }
}
