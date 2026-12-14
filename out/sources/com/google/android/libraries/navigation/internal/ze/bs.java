package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class bs {
    static void a(Throwable th) {
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
