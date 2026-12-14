package okio;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f59247b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private y f59248f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f59249g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f59250h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f59251i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final h f59252j0;

    public v(h upstream) {
        Intrinsics.j(upstream, "upstream");
        this.f59252j0 = upstream;
        f fVarF = upstream.F();
        this.f59247b = fVarF;
        y yVar = fVarF.f59210b;
        this.f59248f0 = yVar;
        this.f59249g0 = yVar != null ? yVar.f59262b : -1;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f59250h0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    @Override // okio.d0
    public long read(f sink, long j7) {
        y yVar;
        Intrinsics.j(sink, "sink");
        boolean z6 = false;
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!this.f59250h0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        y yVar2 = this.f59248f0;
        if (yVar2 == null) {
            z6 = true;
        } else {
            y yVar3 = this.f59247b.f59210b;
            if (yVar2 == yVar3) {
                int i7 = this.f59249g0;
                Intrinsics.g(yVar3);
                if (i7 == yVar3.f59262b) {
                    z6 = true;
                }
            }
        }
        if (!z6) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used".toString());
        }
        if (j7 == 0) {
            return 0L;
        }
        if (!this.f59252j0.request(this.f59251i0 + 1)) {
            return -1L;
        }
        if (this.f59248f0 == null && (yVar = this.f59247b.f59210b) != null) {
            this.f59248f0 = yVar;
            Intrinsics.g(yVar);
            this.f59249g0 = yVar.f59262b;
        }
        long jMin = Math.min(j7, this.f59247b.g0() - this.f59251i0);
        this.f59247b.p(sink, this.f59251i0, jMin);
        this.f59251i0 += jMin;
        return jMin;
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f59252j0.timeout();
    }
}
