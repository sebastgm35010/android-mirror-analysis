package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
final class ei implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final EnumMap f39856a;

    public ei(EnumMap enumMap) {
        this.f39856a = enumMap;
    }

    Object readResolve() {
        return new ej(this.f39856a);
    }
}
