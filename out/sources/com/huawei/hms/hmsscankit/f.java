package com.huawei.hms.hmsscankit;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes5.dex */
class f extends SimpleDateFormat {
    f(String str) {
        super(str);
        setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
    }
}
