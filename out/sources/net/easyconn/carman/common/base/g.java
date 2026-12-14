package net.easyconn.carman.common.base;

import java.io.ByteArrayOutputStream;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class g extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Lock f54261b;

    public g(int i7) {
        super(i7);
        this.f54261b = new ReentrantLock();
    }

    public int d() {
        return ((ByteArrayOutputStream) this).buf.length;
    }

    public byte[] k() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public void l() {
        this.f54261b.lock();
    }

    public void m() {
        this.f54261b.unlock();
    }
}
