package com.google.android.libraries.navigation.internal.xw;

import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ze.aq;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends aq {
    public a(bh bhVar) {
        super(bhVar);
    }

    public static a a(bh bhVar) {
        return bhVar instanceof a ? (a) bhVar : new a(bhVar);
    }

    public final a b(aa aaVar, Executor executor) {
        return new a(c.a(this.f42311a, aaVar, executor));
    }
}
