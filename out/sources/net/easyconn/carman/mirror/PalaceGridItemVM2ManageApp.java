package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.utils.L;
import net.easyconn.custom.home.R;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemVM2ManageApp extends PalaceGridItemVM2App {
    private static final String TAG = "PalaceGridItemVM2ManageApp";

    public PalaceGridItemVM2ManageApp(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemVM2App, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        List listC = VM2AppApi.f56023d.c();
        WhiteAndBlackAppListResponse.AppListBean appListBean = this.appInfo;
        if (appListBean != null) {
            if (listC.contains(appListBean)) {
                setTopRightResource(R.drawable.theme_ivi_third_ic_delete);
            } else if (VM2AppApi.i(this.appInfo.getPackageName())) {
                setTopRightResource(R.drawable.theme_ivi_third_ic_install);
            } else {
                setTopRightResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_third_ic_download);
            }
        }
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemVM2App
    protected void openApp() {
        int iIndexOf;
        int iMax;
        if (this.appInfo == null) {
            return;
        }
        L.d(TAG, "openApp: " + this.appInfo.getAppName());
        VM2AppApi vM2AppApi = VM2AppApi.f56023d;
        List listC = vM2AppApi.c();
        boolean zContains = listC.contains(this.appInfo);
        if (!VM2AppApi.i(this.appInfo.getPackageName()) && !zContains) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.install_app_on_phone);
            setTopRightResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_third_ic_download);
            return;
        }
        List listF = vM2AppApi.f();
        List listG = vM2AppApi.g();
        if (zContains) {
            iIndexOf = listC.indexOf(this.appInfo);
            listC.remove(this.appInfo);
            iMax = Math.max(listF.indexOf(this.appInfo), listC.size());
            int i7 = 0;
            while (true) {
                if (iMax >= listF.size()) {
                    iMax = i7;
                    break;
                }
                int i8 = iMax + 1;
                if (i8 >= listF.size()) {
                    break;
                }
                WhiteAndBlackAppListResponse.AppListBean appListBean = (WhiteAndBlackAppListResponse.AppListBean) listG.get(i8);
                int iIndexOf2 = listF.indexOf(this.appInfo);
                int iIndexOf3 = listF.indexOf(appListBean);
                L.d(TAG, "index1: " + iIndexOf2 + ", index2: " + iIndexOf3 + "->" + appListBean.getAppName());
                if (iIndexOf2 < iIndexOf3) {
                    break;
                }
                i7 = iMax;
                iMax = i8;
            }
            if (VM2AppApi.i(this.appInfo.getPackageName())) {
                setTopRightResource(R.drawable.theme_ivi_third_ic_install);
            } else {
                setTopRightResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_third_ic_download);
            }
        } else {
            iIndexOf = listG.indexOf(this.appInfo);
            int size = listC.size();
            listC.add(this.appInfo);
            setTopRightResource(R.drawable.theme_ivi_third_ic_delete);
            iMax = size;
        }
        L.d(TAG, "move item from: " + iIndexOf + ", to: " + iMax);
        getHolder().movePalaceGrid(iIndexOf, iMax);
        net.easyconn.carman.mirror.vm.j.a().b(this.appInfo.getPackageName(), false);
        EventBus.getDefault().post("event_vm2_manage_app");
    }
}
