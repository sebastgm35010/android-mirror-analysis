package com.google.android.libraries.navigation.internal.yh;

import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ye.o;
import com.google.android.libraries.navigation.internal.yg.ae;
import com.google.android.libraries.navigation.internal.yg.ah;
import com.google.android.libraries.navigation.internal.yg.aj;
import com.google.android.libraries.navigation.internal.yg.u;
import com.google.android.libraries.navigation.internal.yg.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f40413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f40414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f40415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f40416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yg.h f40417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Level f40418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f40419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f40420h;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(o.f40275a, com.google.android.libraries.navigation.internal.yf.a.f40303a, com.google.android.libraries.navigation.internal.yf.b.f40304a)));
        f40413a = setUnmodifiableSet;
        u uVarA = x.a(setUnmodifiableSet);
        f40414b = uVarA;
        f40415c = new k(com.google.android.libraries.navigation.internal.yg.i.NO_OP, Level.ALL, setUnmodifiableSet, uVarA);
    }

    public m(String str, com.google.android.libraries.navigation.internal.yg.h hVar, Level level, Set set, u uVar) {
        super(str);
        this.f40416d = f.b(str);
        this.f40417e = hVar;
        this.f40418f = level;
        this.f40419g = set;
        this.f40420h = uVar;
    }

    public static void e(com.google.android.libraries.navigation.internal.yg.f fVar, com.google.android.libraries.navigation.internal.yg.h hVar, Level level, Set set, u uVar) {
        Boolean bool = (Boolean) fVar.i().d(com.google.android.libraries.navigation.internal.yf.b.f40304a);
        if (bool == null || !bool.booleanValue()) {
            ae aeVarG = ae.g(ah.f(), fVar.i());
            boolean z6 = fVar.m().intValue() < level.intValue();
            if (!hVar.equals(com.google.android.libraries.navigation.internal.yg.i.NO_OP) || z6 || aj.b(fVar, aeVarG, set)) {
                StringBuilder sb = new StringBuilder();
                if (hVar.a(fVar.f(), sb)) {
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                if (!z6 || fVar.j() == null) {
                    com.google.android.libraries.navigation.internal.yg.a.e(fVar, sb);
                    aj.c(aeVarG, uVar, sb);
                } else {
                    sb.append("(REDACTED) ");
                    sb.append(fVar.j().f40329b);
                }
            } else {
                aj.a(fVar);
            }
            f.a(fVar.m());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final void c(com.google.android.libraries.navigation.internal.yg.f fVar) {
        e(fVar, this.f40417e, this.f40418f, this.f40419g, this.f40420h);
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final boolean d(Level level) {
        String str = this.f40416d;
        int iA = f.a(level);
        return Log.isLoggable(str, iA) || Log.isLoggable("all", iA);
    }
}
