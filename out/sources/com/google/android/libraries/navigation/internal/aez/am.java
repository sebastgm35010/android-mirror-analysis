package com.google.android.libraries.navigation.internal.aez;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class am implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Consumer f18987a;

    @Override // com.google.android.libraries.navigation.internal.aez.s
    public final /* synthetic */ s a(s sVar) {
        return r.a(this, sVar);
    }

    @Override // java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d7) {
        r.d(this, d7);
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        r.g();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.s
    public final /* synthetic */ s b(DoubleConsumer doubleConsumer) {
        return r.b(this, doubleConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.s
    public final void c(float f7) {
        this.f18987a.accept(Float.valueOf(f7));
    }

    @Override // com.google.android.libraries.navigation.internal.aez.s
    public final /* synthetic */ void d(Float f7) {
        r.e(this, f7);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        d((Float) obj);
    }

    @Override // java.util.function.DoubleConsumer
    public final /* bridge */ /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return b(doubleConsumer);
    }
}
