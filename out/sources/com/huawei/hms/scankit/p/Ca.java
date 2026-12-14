package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
enum Ca extends Ka {
    Ca(String str, int i7) {
        super(str, i7, null);
    }

    @Override // com.huawei.hms.scankit.p.Ka
    boolean a(int i7, int i8) {
        return ((i7 + i8) & 1) == 0;
    }
}
