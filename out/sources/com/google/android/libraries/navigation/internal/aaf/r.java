package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Bitmap f7016a;

    public r(@NonNull Bitmap bitmap) {
        this.f7016a = bitmap;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmap = this.f7016a;
        if (bitmap != null) {
            return bitmap;
        }
        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f7016a, ((r) obj).f7016a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7016a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("bitmap", this.f7016a);
        return ajVarF.toString();
    }
}
