package org.apache.mina.util;

import i6.a;
import i6.b;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultExceptionMonitor extends ExceptionMonitor {
    private static final a LOGGER = b.i(DefaultExceptionMonitor.class);

    @Override // org.apache.mina.util.ExceptionMonitor
    public void exceptionCaught(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        LOGGER.f("Unexpected exception.", th);
    }
}
