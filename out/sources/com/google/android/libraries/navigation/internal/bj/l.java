package com.google.android.libraries.navigation.internal.bj;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.uh.b;

/* JADX INFO: loaded from: classes4.dex */
public class l<T extends com.google.android.libraries.navigation.internal.uh.b> extends bt<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f20525a = 0;

    protected static final com.google.android.libraries.navigation.internal.mp.g b(boolean z6) {
        dd ddVar = new dd() { // from class: com.google.android.libraries.navigation.internal.bj.j
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uh.b) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        dd ddVar2 = new dd() { // from class: com.google.android.libraries.navigation.internal.bj.k
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uh.b) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        m[] mVarArr = new m[7];
        mVarArr[0] = ah.ae(-1);
        mVarArr[1] = ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.bj.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                ((com.google.android.libraries.navigation.internal.uh.b) csVar).m();
                return -2;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr[2] = ah.an(0);
        mVarArr[3] = ah.av(z6 ? com.google.android.libraries.navigation.internal.y.c.d() : com.google.android.libraries.navigation.internal.y.c.g());
        mVarArr[4] = ah.p(new dd() { // from class: com.google.android.libraries.navigation.internal.bj.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = l.f20525a;
                ((com.google.android.libraries.navigation.internal.uh.b) csVar).n();
                return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.q(), com.google.android.libraries.navigation.internal.y.a.q());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr[5] = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, ah.H(16), ah.L(Boolean.FALSE), ah.at(com.google.android.libraries.navigation.internal.y.c.f()), ah.ah(1), com.google.android.libraries.navigation.internal.y.e.c(), ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.bj.i
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = l.f20525a;
                ((com.google.android.libraries.navigation.internal.uh.b) csVar).n();
                return com.google.android.libraries.navigation.internal.y.b.e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.F(new cg(ddVar)), ah.aJ(ddVar), ah.x(ddVar2));
        m[] mVarArr2 = {ah.P(16)};
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(View.class, ah.q(com.google.android.libraries.navigation.internal.y.b.c()), ah.R(com.google.android.libraries.navigation.internal.mu.a.g(1)), ah.ae(-1), ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(0)), ah.U(com.google.android.libraries.navigation.internal.mu.a.g(0)));
        eVar.e(mVarArr2);
        mVarArr[6] = eVar;
        return new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, mVarArr);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected com.google.android.libraries.navigation.internal.mp.g a() {
        return b(false);
    }
}
