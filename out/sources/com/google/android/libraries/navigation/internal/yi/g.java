package com.google.android.libraries.navigation.internal.yi;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40430a = new g();

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.yi.d
    public final com.google.android.libraries.navigation.internal.yg.j a(String str) {
        return new i(Logger.getLogger(str.replace('$', '.')));
    }

    public final String toString() {
        return "Default logger backend factory";
    }
}
