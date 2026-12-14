package com.google.android.libraries.navigation.internal.aer;

import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bp f18373a;

    public bp() {
        new HashSet();
    }

    public static synchronized void a() {
        if (f18373a == null) {
            f18373a = new bp();
        }
    }
}
