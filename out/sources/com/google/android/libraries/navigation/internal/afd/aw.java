package com.google.android.libraries.navigation.internal.afd;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aw implements ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Consumer f20123a;

    @Override // com.google.android.libraries.navigation.internal.afd.ag
    public final /* synthetic */ ag a(ag agVar) {
        return af.a(this, agVar);
    }

    @Override // java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i7) {
        af.d(this, i7);
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        af.g();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ag
    public final /* synthetic */ ag b(IntConsumer intConsumer) {
        return af.b(this, intConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ag
    public final /* synthetic */ void c(Short sh) {
        af.f(this, sh);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ag
    public final void d(short s6) {
        this.f20123a.accept(Short.valueOf(s6));
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        c((Short) obj);
    }

    @Override // java.util.function.IntConsumer
    public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return b(intConsumer);
    }
}
