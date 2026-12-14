package com.google.android.libraries.navigation.internal.ku;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.libraries.navigation.internal.kz.an;
import com.google.android.libraries.navigation.internal.kz.ao;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
abstract class o extends an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27878a;

    protected o(byte[] bArr) {
        ba.a(bArr.length == 25);
        this.f27878a = Arrays.hashCode(bArr);
    }

    protected static byte[] d(String str) {
        try {
            return str.getBytes(C.ISO88591_NAME);
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ao
    public final int b() {
        return this.f27878a;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ao
    public final com.google.android.libraries.navigation.internal.lg.l c() {
        return new com.google.android.libraries.navigation.internal.lg.n(e());
    }

    public abstract byte[] e();

    public final boolean equals(@Nullable Object obj) {
        com.google.android.libraries.navigation.internal.lg.l lVarC;
        if (obj != null && (obj instanceof ao)) {
            try {
                ao aoVar = (ao) obj;
                if (aoVar.b() == this.f27878a && (lVarC = aoVar.c()) != null) {
                    return Arrays.equals(e(), (byte[]) com.google.android.libraries.navigation.internal.lg.n.a(lVarC));
                }
                return false;
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27878a;
    }
}
