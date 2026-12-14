package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f7012a;

    public o(@NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.t.c(str, "assetName cannot be null");
        this.f7012a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        try {
            InputStream inputStreamOpen = beVar.f6308a.getAssets().open(this.f7012a);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                if (bitmapDecodeStream == null) {
                    throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
                }
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
                return bitmapDecodeStream;
            } catch (Throwable th) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException unused3) {
            throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f7012a, ((o) obj).f7012a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7012a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("assetName", this.f7012a);
        return ajVarF.toString();
    }
}
