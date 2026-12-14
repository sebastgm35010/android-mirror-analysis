package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends a {
    @Override // com.google.android.libraries.navigation.internal.mk.a, com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        boolean z6 = false;
        if (cwVar instanceof e) {
            View view = ckVar.f28817c;
            if (view instanceof bk) {
                if (((e) cwVar).ordinal() == 213 && (obj instanceof Boolean)) {
                    z6 = true;
                    if (!((Boolean) obj).booleanValue()) {
                        bk.c(ckVar);
                    }
                }
            }
        }
        return z6;
    }
}
