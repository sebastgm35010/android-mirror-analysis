package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicInteger f26653a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ap f26654b;

    public w(ap apVar) {
        this.f26654b = apVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ap apVar = this.f26654b;
        String strConcat = apVar.M;
        int andIncrement = this.f26653a.getAndIncrement();
        if (apVar.j()) {
            Locale locale = Locale.US;
            ar.k(apVar.j());
            strConcat = String.format(locale, "%s_%d", strConcat, Integer.valueOf(andIncrement));
            if (strConcat.length() > 15) {
                String string = Integer.toString(andIncrement, 10);
                strConcat = String.valueOf(strConcat.substring(0, 15 - string.length())).concat(string);
            }
        }
        x xVar = new x(runnable, this.f26654b, strConcat);
        xVar.setDaemon(false);
        return xVar;
    }
}
