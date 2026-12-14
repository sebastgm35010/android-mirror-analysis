package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes4.dex */
final class h extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        return new Matrix();
    }
}
