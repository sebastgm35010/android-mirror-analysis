package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.util.Log;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;

/* JADX INFO: loaded from: classes5.dex */
class c extends IOnErrorCallback.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OnErrorCallback f43539a;

    c(OnErrorCallback onErrorCallback) {
        this.f43539a = onErrorCallback;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnErrorCallback
    public void onError(int i7) throws RemoteException {
        if (this.f43539a != null) {
            Log.i("OnErrorCallbackDelegate", "onError: ErrorCode：" + i7);
            this.f43539a.onError(i7);
        }
    }
}
