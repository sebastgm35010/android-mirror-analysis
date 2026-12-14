package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
final class ek implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final EnumSet f39858a;

    public ek(EnumSet enumSet) {
        this.f39858a = enumSet;
    }

    Object readResolve() {
        return new el(this.f39858a.clone());
    }
}
