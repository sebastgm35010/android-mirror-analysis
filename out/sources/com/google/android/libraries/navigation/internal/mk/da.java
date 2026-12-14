package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class da {
    @JvmStatic
    public static dd a(Object obj) {
        return new ar(obj);
    }

    @JvmStatic
    public static dd b(final by contextFunction) {
        Intrinsics.j(contextFunction, "contextFunction");
        return new dd() { // from class: com.google.android.libraries.navigation.internal.mk.db
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs viewModel) {
                by contextFunction2 = contextFunction;
                Intrinsics.j(contextFunction2, "$contextFunction");
                Intrinsics.j(viewModel, "viewModel");
                Context context = (Context) al.f28730a.get();
                if (context != null) {
                    return contextFunction2.a(viewModel, context);
                }
                throw new IllegalStateException("VmFunction.invoke() may not be called from here. VmFunctions must only be invoked by Curvular internals or from within other VmFunctions, because correct execution depends on private state managed by Curvular.");
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
    }
}
