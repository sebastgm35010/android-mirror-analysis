package com.google.android.libraries.navigation.internal.aaf;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Context f6909a;

    public hl(@NonNull Context context) {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "context");
        this.f6909a = context;
    }

    public final void a(@NonNull String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            this.f6909a.startActivity(intent);
        } catch (ActivityNotFoundException e7) {
            com.google.android.libraries.navigation.internal.aad.p.d("Could not start activty.", e7);
        }
    }
}
