package com.google.android.libraries.navigation.internal.nw;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.adh.x;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static com.google.android.libraries.navigation.internal.ace.f a(z zVar) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        IntBuffer intBufferAsIntBuffer = byteBufferAllocate.asIntBuffer();
        intBufferAsIntBuffer.put(zVar.p());
        intBufferAsIntBuffer.put(zVar.r());
        com.google.android.libraries.navigation.internal.ace.e eVar = (com.google.android.libraries.navigation.internal.ace.e) com.google.android.libraries.navigation.internal.ace.f.f11996a.q();
        x xVarT = x.t(byteBufferAllocate.array());
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.f fVar = (com.google.android.libraries.navigation.internal.ace.f) eVar.f15117b;
        fVar.f11998b |= 1;
        fVar.f11999c = xVarT;
        return (com.google.android.libraries.navigation.internal.ace.f) eVar.v();
    }

    public static x b(double[] dArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(dArr.length * 8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.asDoubleBuffer().put(dArr);
        return x.s(byteBufferAllocate);
    }
}
