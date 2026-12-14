package com.google.android.libraries.navigation.internal.adh;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ar f15258a;

    static {
        ar arVar = ar.f15069a;
        di diVar = di.f15213a;
        f15258a = ar.f15069a;
    }

    private static final void l(cy cyVar) throws cc {
        if (cyVar != null && !cyVar.al()) {
            throw new ee().a();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.libraries.navigation.internal.adh.cy, java.lang.Object] */
    @Override // com.google.android.libraries.navigation.internal.adh.dg
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cy h(InputStream inputStream, ar arVar) throws cc {
        ac acVarJ = ac.J(inputStream);
        ?? K = k(acVarJ, arVar);
        acVarJ.z(0);
        l(K);
        return K;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dg
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cy i(byte[] bArr, ar arVar) throws cc {
        return j(bArr, 0, bArr.length, arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dg
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final cy j(byte[] bArr, int i7, int i8, ar arVar) throws cc {
        cy cyVarD = d(bArr, i7, i8, arVar);
        l(cyVarD);
        return cyVarD;
    }

    public cy d(byte[] bArr, int i7, int i8, ar arVar) throws cc {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dg
    public final /* bridge */ /* synthetic */ Object e(InputStream inputStream) throws cc {
        return h(inputStream, f15258a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.libraries.navigation.internal.adh.cy, java.lang.Object] */
    @Override // com.google.android.libraries.navigation.internal.adh.dg
    public final /* bridge */ /* synthetic */ Object f(ByteBuffer byteBuffer) throws cc {
        ac acVarM;
        ar arVar = f15258a;
        int i7 = ac.f15036e;
        if (byteBuffer.hasArray()) {
            acVarM = ac.M(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && em.f15272a) {
            acVarM = new ab(byteBuffer);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            acVarM = ac.M(bArr, 0, iRemaining, true);
        }
        ?? K = k(acVarM, arVar);
        acVarM.z(0);
        l(K);
        return K;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dg
    public final /* bridge */ /* synthetic */ Object g(byte[] bArr) throws cc {
        return i(bArr, f15258a);
    }
}
