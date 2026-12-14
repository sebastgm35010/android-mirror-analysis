package com.google.android.apps.gmm.location.navigation;

import com.google.android.apps.gmm.jni.util.NativeToJavaExecutor;

/* JADX INFO: loaded from: classes3.dex */
final class aa extends LocationIntegratorJni {
    public aa(long j7, long j8, NativeToJavaExecutor nativeToJavaExecutor, byte[] bArr, boolean z6, String str, String str2, long j9, byte[] bArr2, byte[] bArr3) {
        LocationIntegratorJni.e();
        LocationIntegratorJni.nativeCreateSnaptileLocationIntegrator(this.f2432b, j7, j8, nativeToJavaExecutor, bArr, false, true, str, str2, j9, "", bArr2, bArr3);
    }

    public final void a(boolean z6) {
        if (f()) {
            nativeEnableAcausalResolver(this.f2432b, z6);
        }
    }
}
