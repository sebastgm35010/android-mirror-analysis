package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7017a;

    public s(int i7) {
        com.google.android.libraries.navigation.internal.aad.t.a(i7 >= 0, String.format("invalid resource id: %s", Integer.valueOf(i7)));
        this.f7017a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmapK = beVar.k(this.f7017a);
        if (bitmapK != null) {
            return bitmapK;
        }
        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f7017a == ((s) obj).f7017a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7017a)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).c("resourceId ", this.f7017a).toString();
    }
}
