package com.google.android.libraries.navigation.internal.cj;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ye.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d {
    @JvmStatic
    public static dd a(final h callback) {
        Intrinsics.j(callback, "callback");
        return new dd() { // from class: com.google.android.libraries.navigation.internal.cj.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(final cs vm) {
                final h callback2 = callback;
                Intrinsics.j(callback2, "$callback");
                Intrinsics.j(vm, "vm");
                return new View.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.cj.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        h callback3 = callback2;
                        Intrinsics.j(callback3, "$callback");
                        cs vm2 = vm;
                        Intrinsics.j(vm2, "$vm");
                        Intrinsics.g(view);
                        j jVar = i.f21597a;
                        ar.q(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK);
                        com.google.android.libraries.navigation.internal.jp.e eVar = (com.google.android.libraries.navigation.internal.jp.e) view.getTag(com.google.android.libraries.navigation.internal.jn.d.f26914d);
                        if (eVar == null) {
                            eVar = com.google.android.libraries.navigation.internal.jp.e.f26927a;
                            com.google.android.libraries.navigation.internal.nb.a aVar = com.google.android.libraries.navigation.internal.nb.a.f29224a;
                            com.google.android.libraries.navigation.internal.ye.h hVarD = i.f21597a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a);
                            Intrinsics.i(hVarD, "at(...)");
                            ((com.google.android.libraries.navigation.internal.ye.h) hVarD.F(116)).p("Attempting to invoke a LoggedInteraction callback on a View with no LoggedInteraction. Defaulting to LoggedInteraction.NONE.");
                            Intrinsics.i(eVar, "also(...)");
                        }
                        callback3.a(vm2, eVar);
                    }
                };
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
    }
}
