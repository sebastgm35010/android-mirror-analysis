package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.afa.ex;
import com.google.android.libraries.navigation.internal.afa.ey;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class eh {
    public static ey a(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        ex exVar = new ex();
        for (int i7 = 0; i7 < edVar.f11882p.size(); i7++) {
            exVar.c(edVar.f11882p.d(i7));
        }
        return exVar;
    }

    public static boolean b(ej ejVar, ej ejVar2) {
        if (c(ejVar) && c(ejVar2)) {
            return (Objects.equals(ejVar.m(), ejVar2.m()) || (ejVar.e() != 0 && ejVar.e() == ejVar2.e())) && !Objects.equals(ejVar.h(), ejVar2.h());
        }
        return false;
    }

    public static boolean c(ej ejVar) {
        return (ejVar.h() == null || ejVar.m() == null) ? false : true;
    }
}
