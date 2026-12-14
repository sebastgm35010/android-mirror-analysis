package okio;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f59253b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f59254f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b0 f59255g0;

    public w(b0 sink) {
        Intrinsics.j(sink, "sink");
        this.f59255g0 = sink;
        this.f59253b = new f();
    }

    @Override // okio.g
    public f E() {
        return this.f59253b;
    }

    @Override // okio.g
    public f F() {
        return this.f59253b;
    }

    @Override // okio.g
    public g H(String string, int i7, int i8) {
        Intrinsics.j(string, "string");
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.H(string, i7, i8);
        return T();
    }

    @Override // okio.g
    public g I(long j7) {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.I(j7);
        return T();
    }

    @Override // okio.g
    public g J(long j7) {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.J(j7);
        return T();
    }

    @Override // okio.g
    public g K(i byteString) {
        Intrinsics.j(byteString, "byteString");
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.K(byteString);
        return T();
    }

    @Override // okio.g
    public g R() {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        long jG0 = this.f59253b.g0();
        if (jG0 > 0) {
            this.f59255g0.write(this.f59253b, jG0);
        }
        return this;
    }

    @Override // okio.g
    public g T() {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        long jM = this.f59253b.m();
        if (jM > 0) {
            this.f59255g0.write(this.f59253b, jM);
        }
        return this;
    }

    @Override // okio.g
    public g V(String string) {
        Intrinsics.j(string, "string");
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.V(string);
        return T();
    }

    @Override // okio.g
    public long W(d0 source) {
        Intrinsics.j(source, "source");
        long j7 = 0;
        while (true) {
            long j8 = source.read(this.f59253b, 8192);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
            T();
        }
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f59254f0) {
            return;
        }
        if (this.f59253b.g0() > 0) {
            b0 b0Var = this.f59255g0;
            f fVar = this.f59253b;
            b0Var.write(fVar, fVar.g0());
        }
        th = null;
        try {
            this.f59255g0.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f59254f0 = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.g, okio.b0, java.io.Flushable
    public void flush() {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        if (this.f59253b.g0() > 0) {
            b0 b0Var = this.f59255g0;
            f fVar = this.f59253b;
            b0Var.write(fVar, fVar.g0());
        }
        this.f59255g0.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f59254f0;
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f59255g0.timeout();
    }

    public String toString() {
        return "buffer(" + this.f59255g0 + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.j(source, "source");
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        int iWrite = this.f59253b.write(source);
        T();
        return iWrite;
    }

    @Override // okio.g
    public g writeByte(int i7) {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.writeByte(i7);
        return T();
    }

    @Override // okio.g
    public g writeInt(int i7) {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.writeInt(i7);
        return T();
    }

    @Override // okio.g
    public g writeShort(int i7) {
        if (!(!this.f59254f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        this.f59253b.writeShort(i7);
        return T();
    }

    @Override // okio.b0
    public void write(f source, long j7) {
        Intrinsics.j(source, "source");
        if (!this.f59254f0) {
            this.f59253b.write(source, j7);
            T();
            return;
        }
        throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
    }

    @Override // okio.g
    public g write(byte[] source) {
        Intrinsics.j(source, "source");
        if (!this.f59254f0) {
            this.f59253b.write(source);
            return T();
        }
        throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
    }

    @Override // okio.g
    public g write(byte[] source, int i7, int i8) {
        Intrinsics.j(source, "source");
        if (!this.f59254f0) {
            this.f59253b.write(source, i7, i8);
            return T();
        }
        throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
    }
}
