package com.google.android.libraries.navigation.internal.kz;

import android.content.ComponentName;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f28095a = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f28096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f28097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final ComponentName f28100f;

    public ac(String str, String str2, int i7, boolean z6) {
        ba.h(str);
        this.f28096b = str;
        ba.h("com.google.android.gms");
        this.f28097c = "com.google.android.gms";
        this.f28100f = null;
        this.f28098d = ad.f28101a;
        this.f28099e = z6;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return az.a(this.f28096b, acVar.f28096b) && az.a(this.f28097c, acVar.f28097c) && az.a(null, null) && this.f28099e == acVar.f28099e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28096b, this.f28097c, null, Integer.valueOf(ad.f28101a), Boolean.valueOf(this.f28099e)});
    }

    public final String toString() {
        return this.f28096b;
    }
}
