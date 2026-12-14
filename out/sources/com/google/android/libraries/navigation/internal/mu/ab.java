package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends ac {
    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return context.getResources().getConfiguration().screenWidthDp * context.getResources().getDisplayMetrics().density;
    }
}
