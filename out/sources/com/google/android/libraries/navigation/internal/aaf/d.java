package com.google.android.libraries.navigation.internal.aaf;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f6491b = new HashSet(Arrays.asList("anthias", "carp", "smelt", "sparrow", "sprat", "tetra", "wren"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6492a;

    @VisibleForTesting
    public d(c cVar) {
        if (cVar.f6388a.contains("IsLowBitDisplay")) {
            this.f6492a = cVar.f6388a.getBoolean("IsLowBitDisplay", false);
        } else {
            this.f6492a = f6491b.contains(Build.DEVICE);
        }
    }
}
