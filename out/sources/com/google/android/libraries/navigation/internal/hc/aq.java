package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.aef.le;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class aq implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25771b;

    public aq(ap apVar) {
        this.f25771b = apVar.f25767a;
        this.f25770a = new com.google.android.libraries.navigation.internal.gt.e(apVar.f25768b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25771b.a()).a((le) obj, this.f25770a, eVar, executor);
    }
}
