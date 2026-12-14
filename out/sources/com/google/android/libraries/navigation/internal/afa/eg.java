package com.google.android.libraries.navigation.internal.afa;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class eg {
    @Deprecated
    public static Integer a(eh ehVar) {
        return Integer.valueOf(ehVar.nextInt());
    }

    @Deprecated
    public static void c(eh ehVar, final Consumer consumer) {
        IntConsumer intConsumer;
        if (consumer instanceof IntConsumer) {
            intConsumer = (IntConsumer) consumer;
        } else {
            Objects.requireNonNull(consumer);
            intConsumer = new IntConsumer() { // from class: com.google.android.libraries.navigation.internal.afa.ef
                @Override // java.util.function.IntConsumer
                public final void accept(int i7) {
                    consumer.accept(Integer.valueOf(i7));
                }
            };
        }
        ehVar.forEachRemaining(intConsumer);
    }
}
