package com.google.android.libraries.navigation.internal.uc;

import android.widget.FrameLayout;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends bt<com.google.android.libraries.navigation.internal.ue.d> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37386a = com.google.android.libraries.navigation.internal.wo.b.d("SpeedLimitContainerLayout");

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.t(Boolean.FALSE), com.google.android.libraries.navigation.internal.mk.ah.c(new am(), new dd() { // from class: com.google.android.libraries.navigation.internal.uc.an
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.d) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37386a;
    }
}
