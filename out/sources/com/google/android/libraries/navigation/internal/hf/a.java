package com.google.android.libraries.navigation.internal.hf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25843a = new ArrayList();

    public final ByteBuffer a() {
        int iRemaining = 0;
        if (this.f25843a.isEmpty()) {
            return ByteBuffer.allocateDirect(0);
        }
        if (this.f25843a.size() == 1) {
            ByteBuffer byteBuffer = (ByteBuffer) this.f25843a.get(0);
            if (byteBuffer.hasRemaining()) {
                byteBuffer.flip();
            }
            this.f25843a.clear();
            byteBuffer.position(0);
            return byteBuffer;
        }
        for (ByteBuffer byteBuffer2 : this.f25843a) {
            byteBuffer2.flip();
            iRemaining += byteBuffer2.remaining();
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iRemaining);
        Iterator it = this.f25843a.iterator();
        while (it.hasNext()) {
            byteBufferAllocateDirect.put((ByteBuffer) it.next());
        }
        this.f25843a.clear();
        byteBufferAllocateDirect.flip();
        return byteBufferAllocateDirect;
    }

    public final void b(ByteBuffer byteBuffer) {
        this.f25843a.add(byteBuffer);
    }
}
