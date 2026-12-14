package com.google.android.libraries.navigation.internal.ye;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.ye.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40274b = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final class a extends k<h> implements h {
    }

    public j(com.google.android.libraries.navigation.internal.yg.j jVar) {
        super(jVar);
    }

    @Deprecated
    public static j e(String str) {
        com.google.android.libraries.navigation.internal.ym.b.a(!str.isEmpty(), "injected class name is empty");
        return new j(com.google.android.libraries.navigation.internal.yg.ah.d(str.replace('/', '.')));
    }

    public final h d(Level level) {
        boolean zC = c(level);
        com.google.android.libraries.navigation.internal.yg.ah.n(a(), level, zC);
        return !zC ? f40274b : new i(this, level);
    }
}
