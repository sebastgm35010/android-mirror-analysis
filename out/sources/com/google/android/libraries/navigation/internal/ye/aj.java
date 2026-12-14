package com.google.android.libraries.navigation.internal.ye;

import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
final class aj extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        return new Random();
    }
}
