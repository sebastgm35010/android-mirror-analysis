package net.easyconn.carman.sdk_communication;

import android.content.Context;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f57077a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Lock f57078b = new ReentrantLock(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected i f57079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected i f57080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Context f57081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Throwable f57082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected q f57083g;

    public t0(q qVar) {
        this.f57083g = qVar;
    }

    public abstract int a();

    public final Throwable b() {
        return this.f57082f;
    }

    protected ByteBuffer c(byte[] bArr, int i7) {
        return ByteBuffer.wrap(bArr, 0, i7);
    }

    public final int d() {
        try {
            int iG = g();
            if (iG != 0) {
                return iG;
            }
            if (!f()) {
                return 0;
            }
            this.f57080d.o();
            this.f57080d.a();
            return 0;
        } catch (IOException e7) {
            L.e(this.f57077a, e7);
            return 0;
        }
    }

    public void e(Context context, i iVar, OutputStream outputStream) {
        this.f57079c = iVar;
        i iVar2 = new i();
        this.f57080d = iVar2;
        iVar2.n(outputStream);
        this.f57080d.k(a() + 1);
        this.f57081e = context;
    }

    protected final boolean f() {
        int iA = a();
        return (iA == 262160 || iA == 196656 || iA == 196640 || iA == 196672 || iA == 66224 || (iA & ViewCompat.MEASURED_STATE_MASK) == 1610612736) ? false : true;
    }

    protected abstract int g();

    public String toString() {
        return String.format("0x%08X:%s", Integer.valueOf(a()), getClass().getSimpleName());
    }
}
