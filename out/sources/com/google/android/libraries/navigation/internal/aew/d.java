package com.google.android.libraries.navigation.internal.aew;

import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface d extends Function {
    boolean containsKey(Object obj);

    Object get(Object obj);

    int size();
}
