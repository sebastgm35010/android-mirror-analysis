package com.google.android.libraries.navigation.internal.lm;

import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: classes4.dex */
public interface m {
    void a(x xVar);

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    void b(z zVar, x xVar, @Nullable Looper looper);
}
