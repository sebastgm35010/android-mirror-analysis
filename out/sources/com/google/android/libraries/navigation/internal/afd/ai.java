package com.google.android.libraries.navigation.internal.afd;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ai {
    @Deprecated
    public static Short a(aj ajVar) {
        return Short.valueOf(ajVar.d());
    }

    @Deprecated
    public static void c(aj ajVar, final Consumer consumer) {
        ag agVar;
        if (consumer instanceof ag) {
            agVar = (ag) consumer;
        } else {
            Objects.requireNonNull(consumer);
            agVar = new ag() { // from class: com.google.android.libraries.navigation.internal.afd.ah
                @Override // com.google.android.libraries.navigation.internal.afd.ag
                public final /* synthetic */ ag a(ag agVar2) {
                    return af.a(this, agVar2);
                }

                @Override // java.util.function.IntConsumer
                public final /* synthetic */ void accept(int i7) {
                    af.d(this, i7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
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
                    consumer.accept(Short.valueOf(s6));
                }

                @Override // java.util.function.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    c((Short) obj);
                }

                @Override // java.util.function.IntConsumer
                public final /* bridge */ /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                    return b(intConsumer);
                }
            };
        }
        ajVar.b(agVar);
    }
}
