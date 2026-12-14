package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public final class Wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f44263a;

    Wa(boolean z6) {
        this.f44263a = z6;
    }

    public void a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        if (!this.f44263a || zVarArr == null || zVarArr.length < 3) {
            return;
        }
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
        zVarArr[0] = zVarArr[2];
        zVarArr[2] = zVar;
    }
}
