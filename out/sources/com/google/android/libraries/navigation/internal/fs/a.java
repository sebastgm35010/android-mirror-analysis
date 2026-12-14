package com.google.android.libraries.navigation.internal.fs;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static Object a(Callable callable) throws Exception {
        int i7 = 0;
        do {
            try {
                return callable.call();
            } catch (Exception e7) {
                i7++;
            }
        } while (i7 < 2);
        throw e7;
    }
}
