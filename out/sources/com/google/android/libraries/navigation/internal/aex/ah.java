package com.google.android.libraries.navigation.internal.aex;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface ah extends Consumer, IntConsumer {
    ah a(ah ahVar);

    ah b(IntConsumer intConsumer);

    void c(byte b7);

    @Deprecated
    void d(Byte b7);
}
