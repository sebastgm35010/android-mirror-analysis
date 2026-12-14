package com.google.api.client.util;

/* JADX INFO: loaded from: classes5.dex */
public final class Joiner {
    private final com.google.api.client.repackaged.com.google.common.base.Joiner wrapped;

    private Joiner(com.google.api.client.repackaged.com.google.common.base.Joiner joiner) {
        this.wrapped = joiner;
    }

    public static Joiner on(char c7) {
        return new Joiner(com.google.api.client.repackaged.com.google.common.base.Joiner.on(c7));
    }

    public final String join(Iterable<?> iterable) {
        return this.wrapped.join(iterable);
    }
}
