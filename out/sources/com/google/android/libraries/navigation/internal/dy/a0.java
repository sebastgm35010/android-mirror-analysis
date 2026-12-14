package com.google.android.libraries.navigation.internal.dy;

import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a0 {
    public static /* synthetic */ void a(Optional optional, Consumer consumer, Runnable runnable) {
        if (optional.isPresent()) {
            consumer.accept(optional.get());
        } else {
            runnable.run();
        }
    }
}
