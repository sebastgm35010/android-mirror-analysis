package com.google.android.libraries.navigation.internal.aet;

import com.google.android.libraries.navigation.internal.aer.aa;
import com.google.android.libraries.navigation.internal.aer.bf;
import com.google.android.libraries.navigation.internal.aeu.av;
import com.google.android.libraries.navigation.internal.aeu.cu;
import com.google.android.libraries.navigation.internal.aeu.es;
import com.google.android.libraries.navigation.internal.aeu.et;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e6.b f18481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final es f18482b = et.f18837a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18483c = 4194304;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cu f18484d;

    public e(String str, int i7, e6.b bVar) {
        this.f18484d = new cu(InetSocketAddress.createUnresolved(str, i7), av.a(str, i7), new a(this));
        this.f18481a = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aa
    public final bf a() {
        return this.f18484d;
    }
}
