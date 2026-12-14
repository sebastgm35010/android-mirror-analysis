package com.google.android.libraries.navigation.internal.fa;

import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.ya.aq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gf.a f24356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jp.n f24357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f24358c;

    public s(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.gf.a aVar2, com.google.android.libraries.navigation.internal.jp.n nVar) {
        this.f24358c = aVar;
        this.f24356a = aVar2;
        this.f24357b = nVar;
    }

    public static com.google.android.libraries.navigation.internal.abn.b a(com.google.android.libraries.navigation.internal.gf.a aVar, com.google.android.libraries.navigation.internal.di.k kVar, String str) {
        com.google.android.libraries.navigation.internal.ado.h hVarR = kVar != null ? kVar.r() : null;
        com.google.android.libraries.navigation.internal.abn.a aVar2 = (com.google.android.libraries.navigation.internal.abn.a) com.google.android.libraries.navigation.internal.abn.b.f10801a.q();
        String string = Locale.getDefault().toString();
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        com.google.android.libraries.navigation.internal.abn.b bVar = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
        string.getClass();
        bVar.f10803b |= 1;
        bVar.f10804c = string;
        String strA = aVar.a();
        if (!aq.c(strA)) {
            if (!aVar2.f15117b.G()) {
                aVar2.x();
            }
            com.google.android.libraries.navigation.internal.abn.b bVar2 = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
            strA.getClass();
            bVar2.f10803b |= 2;
            bVar2.f10805d = strA;
        }
        if (aVar.d() && hVarR != null) {
            if (!aVar2.f15117b.G()) {
                aVar2.x();
            }
            com.google.android.libraries.navigation.internal.abn.b bVar3 = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
            bVar3.f10806e = hVarR;
            bVar3.f10803b |= 4;
        }
        if (str != null) {
            if (!aVar2.f15117b.G()) {
                aVar2.x();
            }
            com.google.android.libraries.navigation.internal.abn.b bVar4 = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
            bVar4.f10803b |= 64;
            bVar4.f10809h = str;
        }
        x xVar = x.f15339b;
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        com.google.android.libraries.navigation.internal.abn.b bVar5 = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
        xVar.getClass();
        bVar5.f10803b |= 16;
        bVar5.f10808g = xVar;
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        com.google.android.libraries.navigation.internal.abn.b bVar6 = (com.google.android.libraries.navigation.internal.abn.b) aVar2.f15117b;
        bVar6.f10803b |= 128;
        bVar6.f10810i = true;
        return (com.google.android.libraries.navigation.internal.abn.b) aVar2.v();
    }
}
