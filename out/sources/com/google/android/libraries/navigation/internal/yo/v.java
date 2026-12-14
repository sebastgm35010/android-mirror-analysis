package com.google.android.libraries.navigation.internal.yo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class v implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40568c = "Hashing.sha256()";

    public v(String str, int i7, String str2) {
        this.f40566a = str;
        this.f40567b = i7;
    }

    private Object readResolve() {
        return new w(this.f40566a, this.f40567b, this.f40568c);
    }
}
