package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7026a;

    public v(int i7) {
        com.google.android.libraries.navigation.internal.aad.t.a(i7 >= 0, String.format("invalid resource id: %s", Integer.valueOf(i7)));
        this.f7026a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(beVar.h().getResources(), this.f7026a);
        if (bitmapDecodeResource != null) {
            return bitmapDecodeResource;
        }
        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f7026a == ((v) obj).f7026a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7026a)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).c("resourceId ", this.f7026a).toString();
    }
}
