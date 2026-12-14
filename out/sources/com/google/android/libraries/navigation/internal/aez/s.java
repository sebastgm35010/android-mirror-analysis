package com.google.android.libraries.navigation.internal.aez;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface s extends Consumer, DoubleConsumer {
    s a(s sVar);

    s b(DoubleConsumer doubleConsumer);

    void c(float f7);

    @Deprecated
    void d(Float f7);
}
