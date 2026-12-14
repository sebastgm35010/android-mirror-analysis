package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CronetEngineBase extends e6.e {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Idempotency {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestPriority {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamPriority {
    }

    protected abstract UrlRequestBase g(String str, e6.q.b bVar, Executor executor, int i7, Collection collection, boolean z6, boolean z7, boolean z8, boolean z9, int i8, boolean z10, int i9, e6.m.a aVar, int i10, long j7);

    public e6.g.a h(String str, e6.q.b bVar, Executor executor) {
        return new p(str, bVar, executor, this);
    }
}
