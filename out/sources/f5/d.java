package f5;

import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    int getInstallActionOrder();

    void onPackageAdd(AppInfo appInfo);

    void onPackageRemove(AppInfo appInfo);
}
