package com.google.android.libraries.navigation.internal.tz;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class e<T extends com.google.android.libraries.navigation.internal.sn.s> extends y<T> implements com.google.android.libraries.navigation.internal.ua.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ua.d.b f37137x;

    protected e(com.google.android.libraries.navigation.internal.sn.s sVar, Context context, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, Resources resources, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, long j7, com.google.android.libraries.navigation.internal.cq.a aVar) {
        super(sVar, context, eVar, dVar, dVar2, hVar, resources, bVar, nVar, hVar2, blVar, executor, j7, aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.a
    public com.google.android.libraries.navigation.internal.ua.d.b e() {
        return this.f37137x;
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.c f() {
        return com.google.android.libraries.navigation.internal.ua.d.c.PROMPT_WITH_CHOICE;
    }

    protected final void g(com.google.android.libraries.navigation.internal.ua.d.b bVar) {
        I(bVar);
        this.f37137x = bVar;
    }
}
