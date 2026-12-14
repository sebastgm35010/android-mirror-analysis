package com.google.android.libraries.navigation.internal.yi;

import com.google.android.libraries.navigation.internal.ye.o;
import com.google.android.libraries.navigation.internal.yg.n;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {
    public h(com.google.android.libraries.navigation.internal.yg.f fVar, n nVar) {
        super(fVar, nVar);
        setThrown((Throwable) this.f40424a.b(o.f40275a));
        getMessage();
    }

    public h(RuntimeException runtimeException, com.google.android.libraries.navigation.internal.yg.f fVar, n nVar) {
        super(fVar, nVar);
        int iIntValue = fVar.m().intValue();
        Level level = Level.WARNING;
        setLevel(iIntValue >= level.intValue() ? fVar.m() : level);
        setThrown(runtimeException);
        StringBuilder sb = new StringBuilder("LOGGING ERROR: ");
        sb.append(runtimeException.getMessage());
        sb.append('\n');
        c.a(fVar, sb);
        setMessage(sb.toString());
    }
}
