package com.google.android.libraries.navigation.internal.bk;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.ef.i;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.e;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.k;
import com.google.android.libraries.navigation.internal.mp.m;

/* JADX INFO: loaded from: classes4.dex */
public class c extends bt<com.google.android.libraries.navigation.internal.cg.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20526a;

    public c() {
        this(false);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    public final g a() {
        m[] mVarArr = new m[6];
        mVarArr[0] = ah.S(-2);
        mVarArr[1] = ah.ae(-2);
        mVarArr[2] = ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8));
        mVarArr[3] = ah.H(16);
        mVarArr[4] = new e(ImageView.class, ah.e(com.google.android.libraries.navigation.internal.mu.a.g(14)), ah.V(com.google.android.libraries.navigation.internal.mu.a.g(4)), ah.aF(new dd() { // from class: com.google.android.libraries.navigation.internal.bk.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.cg.c) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        m[] mVarArr2 = new m[5];
        mVarArr2[0] = ah.S(-2);
        mVarArr2[1] = ah.ae(-2);
        mVarArr2[2] = new k(new m[]{ah.aM(Integer.valueOf(i.f23873b)), ah.aO(com.google.android.libraries.navigation.internal.y.b.e())});
        mVarArr2[3] = this.f20526a ? com.google.android.libraries.navigation.internal.y.e.f() : m.f28975e;
        mVarArr2[4] = ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.bk.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.cg.c) csVar).c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr[5] = new e(TextView.class, mVarArr2);
        return new e(LinearLayout.class, mVarArr);
    }

    public c(boolean z6) {
        super(Boolean.valueOf(z6));
        this.f20526a = z6;
    }
}
