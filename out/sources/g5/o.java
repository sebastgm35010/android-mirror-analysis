package g5;

import android.os.RemoteException;
import java.util.List;
import net.easyconn.carman.thirdapp.IAppAction;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class o extends IAppAction.Stub {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IAppAction f47733b;

    public o(IAppAction iAppAction) {
        this.f47733b = iAppAction;
    }

    @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
    public List getAllLauncherPackage() {
        IAppAction iAppAction = this.f47733b;
        if (iAppAction == null) {
            return null;
        }
        try {
            return iAppAction.getAllLauncherPackage();
        } catch (RemoteException e7) {
            L.e("SafeIAppAction", e7.getMessage());
            return null;
        }
    }

    @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
    public List getInstalledApps() {
        IAppAction iAppAction = this.f47733b;
        if (iAppAction == null) {
            return null;
        }
        try {
            return iAppAction.getInstalledApps();
        } catch (RemoteException e7) {
            L.e("SafeIAppAction", e7.getMessage());
            return null;
        }
    }

    @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
    public void setDefaultOrientation(int i7) {
        IAppAction iAppAction = this.f47733b;
        if (iAppAction != null) {
            try {
                iAppAction.setDefaultOrientation(i7);
            } catch (RemoteException e7) {
                L.e("SafeIAppAction", e7.getMessage());
            }
        }
    }

    @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
    public void setNeedUpdate(boolean z6) {
        IAppAction iAppAction = this.f47733b;
        if (iAppAction != null) {
            try {
                iAppAction.setNeedUpdate(z6);
            } catch (RemoteException e7) {
                L.e("SafeIAppAction", e7.getMessage());
            }
        }
    }

    @Override // net.easyconn.carman.thirdapp.IAppAction.Stub, net.easyconn.carman.thirdapp.IAppAction
    public void sortList(List list) {
        IAppAction iAppAction = this.f47733b;
        if (iAppAction != null) {
            try {
                iAppAction.sortList(list);
            } catch (RemoteException e7) {
                L.e("SafeIAppAction", e7.getMessage());
            }
        }
    }
}
