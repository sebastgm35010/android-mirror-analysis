package com.google.android.libraries.navigation.internal.mk;

import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bc f28735a;

    final class a {
        static {
            TimeUnit.MILLISECONDS.toNanos(5L);
        }

        public a() {
            new LinkedHashSet();
        }
    }

    static {
        new a();
        f28735a = new bc(new Function1() { // from class: com.google.android.libraries.navigation.internal.mk.as
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(cy.a((cs) obj));
            }
        });
    }

    public final void a(cs viewModel) {
        bc bcVar = f28735a;
        Intrinsics.j(viewModel, "viewModel");
        bcVar.f28770a.invoke(viewModel);
    }
}
