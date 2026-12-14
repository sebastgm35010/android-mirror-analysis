package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class la implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40117a;

    public la(Map map) {
        this.f40117a = map;
    }

    Object readResolve() {
        return new lb(this.f40117a);
    }
}
