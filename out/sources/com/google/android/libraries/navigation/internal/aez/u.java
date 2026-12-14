package com.google.android.libraries.navigation.internal.aez;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u {
    @Deprecated
    public static Float a(v vVar) {
        return Float.valueOf(vVar.a());
    }

    public static void c(v vVar, s sVar) {
        Objects.requireNonNull(sVar);
        while (vVar.hasNext()) {
            sVar.c(vVar.a());
        }
    }

    @Deprecated
    public static void e(v vVar, final Consumer consumer) {
        s sVar;
        if (consumer instanceof s) {
            sVar = (s) consumer;
        } else {
            Objects.requireNonNull(consumer);
            sVar = new s() { // from class: com.google.android.libraries.navigation.internal.aez.t
                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final /* synthetic */ s a(s sVar2) {
                    return r.a(this, sVar2);
                }

                @Override // java.util.function.DoubleConsumer
                public final /* synthetic */ void accept(double d7) {
                    r.d(this, d7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    r.g();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final /* synthetic */ s b(DoubleConsumer doubleConsumer) {
                    return r.b(this, doubleConsumer);
                }

                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final void c(float f7) {
                    consumer.accept(Float.valueOf(f7));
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
            };
        }
        vVar.c(sVar);
    }
}
