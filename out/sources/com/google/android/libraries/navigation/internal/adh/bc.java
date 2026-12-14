package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bc extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bi f15118a;

    public bc(bi biVar) {
        this.f15118a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.e
    public final /* bridge */ /* synthetic */ cy d(byte[] bArr, int i7, int i8, ar arVar) throws cc {
        return bi.v(this.f15118a, bArr, i7, i8, arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dg
    public final /* bridge */ /* synthetic */ Object k(ac acVar, ar arVar) throws cc {
        Map map = bi.al;
        bi biVarU = this.f15118a.u();
        try {
            dr drVarB = di.f15213a.b(biVarU);
            drVarB.h(biVarU, ad.p(acVar), arVar);
            drVarB.f(biVarU);
            return biVarU;
        } catch (cc e7) {
            if (e7.f15145a) {
                throw new cc(e7);
            }
            throw e7;
        } catch (ee e8) {
            throw e8.a();
        } catch (IOException e9) {
            if (e9.getCause() instanceof cc) {
                throw ((cc) e9.getCause());
            }
            throw new cc(e9);
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof cc) {
                throw ((cc) e10.getCause());
            }
            throw e10;
        }
    }
}
