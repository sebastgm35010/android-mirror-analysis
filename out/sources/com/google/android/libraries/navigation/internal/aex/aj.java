package com.google.android.libraries.navigation.internal.aex;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aj {
    @Deprecated
    public static Byte a(ak akVar) {
        return Byte.valueOf(akVar.c());
    }

    @Deprecated
    public static void d(ak akVar, final Consumer consumer) {
        ah ahVar;
        if (consumer instanceof ah) {
            ahVar = (ah) consumer;
        } else {
            Objects.requireNonNull(consumer);
            ahVar = new ah() { // from class: com.google.android.libraries.navigation.internal.aex.ai
                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final /* synthetic */ ah a(ah ahVar2) {
                    return ag.a(this, ahVar2);
                }

                @Override // java.util.function.IntConsumer
                public final /* synthetic */ void accept(int i7) {
                    ag.d(this, i7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    ag.g();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final /* synthetic */ ah b(IntConsumer intConsumer) {
                    return ag.b(this, intConsumer);
                }

                @Override // com.google.android.libraries.navigation.internal.aex.ah
                public final void c(byte b7) {
                    consumer.accept(Byte.valueOf(b7));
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
            };
        }
        akVar.b(ahVar);
    }
}
