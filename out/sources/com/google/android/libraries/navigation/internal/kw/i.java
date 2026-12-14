package com.google.android.libraries.navigation.internal.kw;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kv.k f28055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.kv.g f28057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f28058d;

    public i(com.google.android.libraries.navigation.internal.kv.k kVar, @Nullable com.google.android.libraries.navigation.internal.kv.g gVar, @Nullable String str) {
        this.f28055a = kVar;
        this.f28057c = gVar;
        this.f28058d = str;
        this.f28056b = Arrays.hashCode(new Object[]{kVar, gVar, str});
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return com.google.android.libraries.navigation.internal.kz.az.a(this.f28055a, iVar.f28055a) && com.google.android.libraries.navigation.internal.kz.az.a(this.f28057c, iVar.f28057c) && com.google.android.libraries.navigation.internal.kz.az.a(this.f28058d, iVar.f28058d);
    }

    public final int hashCode() {
        return this.f28056b;
    }
}
