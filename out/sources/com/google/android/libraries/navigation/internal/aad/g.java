package com.google.android.libraries.navigation.internal.aad;

import android.content.Context;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f6102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f6103c;

    public g(Context context) {
        f fVar = f.f6100a;
        w wVar = w.f6123a;
        this.f6101a = context;
        this.f6102b = fVar;
        this.f6103c = wVar;
    }

    public final synchronized void a(String str, byte[] bArr) {
        if (bArr == null) {
            StrictMode.ThreadPolicy threadPolicyC = this.f6103c.c();
            try {
                this.f6101a.deleteFile(str);
                this.f6103c.d(threadPolicyC);
                return;
            } catch (Throwable th) {
                this.f6103c.d(threadPolicyC);
                throw th;
            }
        }
        StrictMode.ThreadPolicy threadPolicyC2 = this.f6103c.c();
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.f6101a.openFileOutput(str, 0);
                fileOutputStreamOpenFileOutput.write(bArr);
            } catch (Throwable th2) {
                this.f6103c.d(threadPolicyC2);
                com.google.android.libraries.navigation.internal.ld.h.a(fileOutputStreamOpenFileOutput);
                throw th2;
            }
        } catch (IOException unused) {
            this.f6101a.deleteFile(str);
        }
        this.f6103c.d(threadPolicyC2);
        com.google.android.libraries.navigation.internal.ld.h.a(fileOutputStreamOpenFileOutput);
        return;
        throw th;
    }

    @Nullable
    public final synchronized byte[] b(String str) {
        FileInputStream fileInputStreamOpenFileInput;
        byte[] bArrB;
        StrictMode.ThreadPolicy threadPolicyB = this.f6103c.b();
        FileInputStream fileInputStream = null;
        bArrB = null;
        bArrB = null;
        try {
            try {
                fileInputStreamOpenFileInput = this.f6101a.openFileInput(str);
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        bArrB = com.google.android.libraries.navigation.internal.ld.h.b(fileInputStreamOpenFileInput, false);
                    } catch (IOException unused) {
                        this.f6101a.deleteFile(str);
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStreamOpenFileInput;
                this.f6103c.d(threadPolicyB);
                com.google.android.libraries.navigation.internal.ld.h.a(fileInputStream);
                throw th;
            }
        } catch (IOException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th2) {
            th = th2;
            this.f6103c.d(threadPolicyB);
            com.google.android.libraries.navigation.internal.ld.h.a(fileInputStream);
            throw th;
        }
        this.f6103c.d(threadPolicyB);
        com.google.android.libraries.navigation.internal.ld.h.a(fileInputStreamOpenFileInput);
        return bArrB;
    }
}
