package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cq f15183a;

    public cr(es esVar, Object obj, es esVar2, Object obj2) {
        this.f15183a = new cq(esVar, obj, esVar2, obj2);
    }

    static int a(cq cqVar, Object obj, Object obj2) {
        return av.a(cqVar.f15179a, 1, obj) + av.a(cqVar.f15181c, 2, obj2);
    }

    static void b(ai aiVar, cq cqVar, Object obj, Object obj2) throws IOException {
        av.g(aiVar, cqVar.f15179a, 1, obj);
        av.g(aiVar, cqVar.f15181c, 2, obj2);
    }
}
