package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class gg implements gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6798a = "gg";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.ya.br f6799b;

    public gg(@NonNull com.google.android.libraries.navigation.internal.ya.br brVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "drd");
        this.f6799b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gh
    public final void e(boolean z6, boolean z7, @Nullable String str, @Nullable String str2) {
        com.google.android.libraries.navigation.internal.aad.p.f(f6798a, 4);
        if (z6 || z7) {
            if (str2 != null) {
                com.google.android.libraries.navigation.internal.aad.p.c(str2);
            } else if (z7) {
                com.google.android.libraries.navigation.internal.aad.p.c("This application has been blocked by the Google Maps SDK for Android. This might be because of an incorrectly registered key.");
            } else {
                com.google.android.libraries.navigation.internal.aad.p.c("This application has exceeded its quota for the Google Maps SDK for Android.");
            }
            ((com.google.android.libraries.navigation.internal.aae.q) this.f6799b.a()).v();
        }
    }
}
