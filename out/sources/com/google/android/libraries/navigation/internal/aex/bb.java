package com.google.android.libraries.navigation.internal.aex;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bb implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Consumer f18923a;

    @Override // com.google.android.libraries.navigation.internal.aex.ah
    public final /* synthetic */ ah a(ah ahVar) {
        return ag.a(this, ahVar);
    }

    @Override // java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i7) {
        ag.d(this, i7);
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        ag.g();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ah
    public final /* synthetic */ ah b(IntConsumer intConsumer) {
        return ag.b(this, intConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ah
    public final void c(byte b7) {
        this.f18923a.accept(Byte.valueOf(b7));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ah
    public final /* synthetic */ void d(Byte b7) {
        ag.e(this, b7);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        d((Byte) obj);
    }

    @Override // java.util.function.IntConsumer
    public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return b(intConsumer);
    }
}
