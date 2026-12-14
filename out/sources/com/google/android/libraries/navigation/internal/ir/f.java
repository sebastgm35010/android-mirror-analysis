package com.google.android.libraries.navigation.internal.ir;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes4.dex */
final class f extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        return new ArrayDeque();
    }
}
