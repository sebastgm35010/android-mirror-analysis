package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class UrlRequestBase extends e6.g {

    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusValues {
    }

    protected abstract void e(String str, String str2);

    protected abstract void f(String str);

    protected abstract void g(e6.o oVar, Executor executor);
}
