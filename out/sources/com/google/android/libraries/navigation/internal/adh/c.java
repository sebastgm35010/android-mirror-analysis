package com.google.android.libraries.navigation.internal.adh;

import com.google.android.libraries.navigation.internal.adh.b;
import com.google.android.libraries.navigation.internal.adh.c;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> implements cy {
    public int ak = 0;

    public int j(dr drVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final x k() {
        try {
            t tVar = new t(p());
            aI(tVar.f15335a);
            return tVar.a();
        } catch (IOException e7) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final void l(OutputStream outputStream) throws IOException {
        ah ahVar = new ah(outputStream, ai.N(p()));
        aI(ahVar);
        ahVar.aw();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final byte[] m() {
        try {
            byte[] bArr = new byte[p()];
            ai aiVarAb = ai.ab(bArr);
            aI(aiVarAb);
            aiVarAb.ac();
            return bArr;
        } catch (IOException e7) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e7);
        }
    }
}
