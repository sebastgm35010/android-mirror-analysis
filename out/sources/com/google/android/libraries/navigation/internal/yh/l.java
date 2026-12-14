package com.google.android.libraries.navigation.internal.yh;

import com.google.android.libraries.navigation.internal.yg.u;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yg.h f40408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Level f40409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f40410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f40411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f40412f;

    public l(String str, com.google.android.libraries.navigation.internal.yg.h hVar, Level level, boolean z6, Set set, u uVar) {
        super(str);
        this.f40407a = "";
        this.f40408b = hVar;
        this.f40409c = level;
        this.f40410d = true;
        this.f40411e = set;
        this.f40412f = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final void c(com.google.android.libraries.navigation.internal.yg.f fVar) {
        String strA = (String) fVar.i().d(com.google.android.libraries.navigation.internal.yf.a.f40303a);
        if (strA == null) {
            strA = a();
        }
        if (strA == null) {
            fVar.f().b();
        }
        m.e(fVar, this.f40408b, this.f40409c, this.f40411e, this.f40412f);
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final boolean d(Level level) {
        return true;
    }
}
