package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class cc extends TimeoutException {
    public cc(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
