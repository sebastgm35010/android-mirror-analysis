package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes4.dex */
final class be extends j implements t {
    public be(@StringRes int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.t
    public final CharSequence b(Context context) {
        return context.getResources().getText(this.f29080g);
    }
}
