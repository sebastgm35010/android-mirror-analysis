package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;

/* JADX INFO: loaded from: classes5.dex */
class d extends IOnLightCallback.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OnLightVisibleCallBack f43540a;

    d(OnLightVisibleCallBack onLightVisibleCallBack) {
        this.f43540a = onLightVisibleCallBack;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnLightCallback
    public void onVisibleChanged(boolean z6) throws RemoteException {
        this.f43540a.onVisibleChanged(z6);
    }
}
