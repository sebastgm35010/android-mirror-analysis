package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends Exception {
    public x(Throwable th, an anVar, StackTraceElement[] stackTraceElementArr) {
        super(anVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
