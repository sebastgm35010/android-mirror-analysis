package com.google.android.libraries.navigation.internal.io;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public static Executor a(Executor executor) {
        return executor instanceof b ? ((b) executor).o("<sequential>") : new ag(executor);
    }
}
