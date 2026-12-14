package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.StrictMode;
import androidx.annotation.NonNull;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f7015a;

    public q(@NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.t.c(str, "fileName cannot be null");
        this.f7015a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    @NonNull
    public final Bitmap a(@NonNull be beVar) {
        StrictMode.ThreadPolicy threadPolicyA = com.google.android.libraries.navigation.internal.aad.w.f6123a.a();
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = beVar.f6308a.openFileInput(this.f7015a);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamOpenFileInput);
                    if (bitmapDecodeStream == null) {
                        throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
                    }
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                    com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
                    return bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                throw new ApiIllegalArgumentException("Failed to decode image. The provided image must be a Bitmap.");
            }
        } catch (Throwable th2) {
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f7015a, ((q) obj).f7015a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7015a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("fileName", this.f7015a);
        return ajVarF.toString();
    }
}
