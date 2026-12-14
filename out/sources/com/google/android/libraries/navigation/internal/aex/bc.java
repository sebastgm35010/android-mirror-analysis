package com.google.android.libraries.navigation.internal.aex;

import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bc {
    @Deprecated
    public static void b(bd bdVar, Consumer consumer) {
        ah bbVar;
        if (consumer instanceof ah) {
            bbVar = (ah) consumer;
        } else {
            Objects.requireNonNull(consumer);
            bbVar = new bb(consumer);
        }
        bdVar.forEachRemaining(bbVar);
    }

    @Deprecated
    public static boolean c(bd bdVar, Consumer consumer) {
        ah bbVar;
        if (consumer instanceof ah) {
            bbVar = (ah) consumer;
        } else {
            Objects.requireNonNull(consumer);
            bbVar = new bb(consumer);
        }
        return bdVar.tryAdvance(bbVar);
    }

    public static y d() {
        throw new IllegalStateException();
    }
}
