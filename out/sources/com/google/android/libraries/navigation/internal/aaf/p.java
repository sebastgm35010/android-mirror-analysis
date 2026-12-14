package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final x f7013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f7014b;

    public p(@NonNull x xVar, float f7) {
        boolean z6 = false;
        if (f7 >= 0.0f && f7 < 360.0f) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.t.a(z6, String.format("Invalid hue [%s] outside range [0.0,360.0)", Float.valueOf(f7)));
        com.google.android.libraries.navigation.internal.aad.s.k(xVar, "baseBitmapDescriptorImpl");
        this.f7013a = xVar;
        this.f7014b = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        Bitmap bitmapA = this.f7013a.a(beVar);
        com.google.android.libraries.navigation.internal.aad.s.k(bitmapA, Registry.BUCKET_BITMAP);
        int height = bitmapA.getHeight();
        int width = bitmapA.getWidth();
        int i7 = height * width;
        int[] iArr = new int[i7];
        bitmapA.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i7];
        float[] fArr = new float[3];
        for (int i8 = 0; i8 < i7; i8++) {
            float f7 = this.f7014b;
            Color.colorToHSV(iArr[i8], fArr);
            fArr[0] = f7;
            iArr2[i8] = Color.HSVToColor(Color.alpha(iArr[i8]), fArr);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, 0, width, width, height, Bitmap.Config.ARGB_8888);
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7013a, pVar.f7013a) && Float.floatToIntBits(this.f7014b) == Float.floatToIntBits(pVar.f7014b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7013a, Float.valueOf(this.f7014b)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("baseBitmapDescriptorImpl", this.f7013a);
        return ajVarF.b("hue", this.f7014b).toString();
    }
}
