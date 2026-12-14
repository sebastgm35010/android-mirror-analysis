package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f7018a;

    public t(@NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.t.c(str, "absolutePath cannot be null");
        this.f7018a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.f7018a);
        if (bitmapDecodeFile != null) {
            return bitmapDecodeFile;
        }
        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f7018a, ((t) obj).f7018a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7018a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("absolutePath", this.f7018a);
        return ajVarF.toString();
    }
}
