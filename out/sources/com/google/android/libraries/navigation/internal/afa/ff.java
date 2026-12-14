package com.google.android.libraries.navigation.internal.afa;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ff {
    @Deprecated
    public static void a(fg fgVar, Consumer consumer) {
        IntConsumer feVar;
        if (consumer instanceof IntConsumer) {
            feVar = (IntConsumer) consumer;
        } else {
            Objects.requireNonNull(consumer);
            feVar = new fe(consumer);
        }
        fgVar.forEachRemaining(feVar);
    }

    @Deprecated
    public static boolean b(fg fgVar, Consumer consumer) {
        IntConsumer feVar;
        if (consumer instanceof IntConsumer) {
            feVar = (IntConsumer) consumer;
        } else {
            Objects.requireNonNull(consumer);
            feVar = new fe(consumer);
        }
        return fgVar.tryAdvance(feVar);
    }

    public static dt c() {
        throw new IllegalStateException();
    }
}
