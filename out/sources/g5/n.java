package g5;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class n implements f5.d, f5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j5.b f47731b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Context f47732f0;

    public n(j5.b bVar, Context context) {
        this.f47731b = bVar;
        this.f47732f0 = context;
        InstallAppBroadcastReceiver.h(this);
        f.D().t(this);
    }

    public void a(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        ArrayList<AppInfo> parcelableArrayList = bundle.getParcelableArrayList("addedApp");
        if (parcelableArrayList != null) {
            for (AppInfo appInfo : parcelableArrayList) {
                if (appInfo != null && !"blank".equals(appInfo.getPackage_name())) {
                    arrayList.add(new j5.a.C0227a(appInfo));
                }
            }
            j5.b bVar = this.f47731b;
            if (bVar != null) {
                bVar.o(arrayList);
            }
        }
    }

    public void b() {
        InstallAppBroadcastReceiver.j(this);
        f.D().h0(this);
    }

    public void c(List list) {
        int size = list.size();
        L.d("MirrorSetAppOrientationPresenter", "update() changedList.size: " + size);
        if (size > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                i.a().d(appInfo, appInfo.getIs_landscape_srceen(), false);
            }
        }
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 2;
    }

    @Override // f5.b
    public void onDeleteAction(int i7, String str) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, String str) {
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
        j5.b bVar = this.f47731b;
        if (bVar != null) {
            bVar.onPackageAdd(appInfo);
        }
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
        j5.b bVar = this.f47731b;
        if (bVar != null) {
            bVar.onPackageRemove(appInfo);
        }
    }

    @Override // f5.b
    public void onDeleteAction(int i7, List list) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, List list) {
    }

    @Override // f5.b
    public void onMoveAction(int i7, int i8) {
    }
}
