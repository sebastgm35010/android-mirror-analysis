package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static x f7029a;

    @NonNull
    public static x b() {
        if (f7029a == null) {
            f7029a = new s(com.google.android.gms.maps.al.f3355n);
        }
        return f7029a;
    }

    @NonNull
    public abstract Bitmap a(@NonNull be beVar);
}
