package com.google.android.libraries.navigation.internal.aap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8027a = true;

    @Override // com.google.android.libraries.navigation.internal.aao.b
    @Nullable
    public final StreetViewPanoramaCamera a(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, @NonNull com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        boolean z6 = ((e) obj).f8027a;
        return r.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.TRUE});
    }

    public final String toString() {
        return aj.f(this).e("isUserGesture", true).toString();
    }
}
