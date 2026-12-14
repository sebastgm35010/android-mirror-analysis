package com.huawei.hms.mlkit.common.ha;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends TimerTask {
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            c.a();
        } catch (Exception unused) {
            b.c("HaLogOnReport", "Failed to report hianalytics data");
        }
    }
}
