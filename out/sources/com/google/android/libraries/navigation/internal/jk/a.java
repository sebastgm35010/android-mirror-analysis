package com.google.android.libraries.navigation.internal.jk;

import com.google.android.apps.gmm.ui.components.terra.divider.resources.R;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mo.b;
import com.google.android.libraries.navigation.internal.mp.f;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mp.w;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.am;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f26866a = com.google.android.libraries.navigation.internal.mu.a.g(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ap f26867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f26868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ap f26869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ap f26870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final x f26871f;

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.jk.a$a, reason: collision with other inner class name */
    public final class C0113a<T extends cs> extends bt<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ap f26872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ap f26873b;

        public C0113a(ap apVar, ap apVar2) {
            super(apVar, apVar2);
            this.f26872a = apVar;
            this.f26873b = apVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final g a() {
            f fVar = new f(R.layout.terra_divider_internal, new m[0]);
            w wVarZ = ah.Z(this.f26872a);
            w wVarU = ah.U(this.f26873b);
            ap apVar = a.f26867b;
            com.google.android.libraries.navigation.internal.mo.a aVar = com.google.android.libraries.navigation.internal.mo.a.DIVIDER_THICKNESS;
            cx cxVar = b.f28949a;
            fVar.e(wVarZ, wVarU, ch.f(aVar, apVar, cxVar), ch.f(com.google.android.libraries.navigation.internal.mo.a.DIVIDER_COLOR, a.f26868c, cxVar));
            return fVar;
        }
    }

    static {
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(1);
        f26867b = aVarG;
        com.google.android.libraries.navigation.internal.mu.a aVarG2 = com.google.android.libraries.navigation.internal.mu.a.g(8);
        f26869d = aVarG2;
        com.google.android.libraries.navigation.internal.mu.a aVarG3 = com.google.android.libraries.navigation.internal.mu.a.g(20);
        f26870e = aVarG3;
        x xVarC = com.google.android.libraries.navigation.internal.y.b.c();
        f26868c = xVarC;
        com.google.android.libraries.navigation.internal.aj.a aVar = new com.google.android.libraries.navigation.internal.aj.a(j.f(com.google.android.libraries.navigation.internal.w.a.f38140j), com.google.android.libraries.navigation.internal.y.a.a());
        f26871f = aVar;
        com.google.android.libraries.navigation.internal.mu.ah ahVarB = ai.b(xVarC, aVarG);
        com.google.android.libraries.navigation.internal.mu.a aVarG4 = com.google.android.libraries.navigation.internal.mu.a.g(0);
        com.google.android.libraries.navigation.internal.mu.a aVarG5 = com.google.android.libraries.navigation.internal.mu.a.g(0);
        new am(new Object[]{ahVarB, aVarG3, aVarG4, aVarG3, aVarG5}, ahVarB, aVarG3, aVarG4, aVarG3, aVarG5);
        ai.b(xVarC, aVarG);
        ai.b(aVar, aVarG2);
    }
}
