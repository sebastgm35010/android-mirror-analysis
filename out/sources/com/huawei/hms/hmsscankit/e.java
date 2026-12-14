package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.ml.scan.HmsScan;

/* JADX INFO: loaded from: classes5.dex */
class e extends IOnResultCallback.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OnResultCallback f43541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43543c;

    e(OnResultCallback onResultCallback, boolean z6) {
        this.f43541a = onResultCallback;
        this.f43543c = z6;
    }

    @Override // com.huawei.hms.hmsscankit.api.IOnResultCallback
    public void onResult(HmsScan[] hmsScanArr) throws RemoteException {
        HmsScan hmsScan;
        com.huawei.hms.scankit.util.a.c("OnResultCallbackDelegat", "result callback sdk continueScan" + this.f43543c);
        if (this.f43543c) {
            this.f43541a.onResult(hmsScanArr);
            return;
        }
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.equals(this.f43542b, hmsScan.getOriginalValue())) {
            return;
        }
        this.f43542b = hmsScanArr[0].getOriginalValue();
        com.huawei.hms.scankit.util.a.c("OnResultCallbackDelegat", "result callback sdk continueScan" + this.f43543c);
        this.f43541a.onResult(hmsScanArr);
    }
}
