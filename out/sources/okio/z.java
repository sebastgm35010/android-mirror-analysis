package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f59270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReference[] f59271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f59272e = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f59268a = 65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f59269b = new y(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f59270c = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i7 = 0; i7 < iHighestOneBit; i7++) {
            atomicReferenceArr[i7] = new AtomicReference();
        }
        f59271d = atomicReferenceArr;
    }

    private z() {
    }

    private final AtomicReference a() {
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.i(threadCurrentThread, "Thread.currentThread()");
        return f59271d[(int) (threadCurrentThread.getId() & (((long) f59270c) - 1))];
    }

    public static final void b(y segment) {
        Intrinsics.j(segment, "segment");
        if (!(segment.f59266f == null && segment.f59267g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.f59264d) {
            return;
        }
        AtomicReference atomicReferenceA = f59272e.a();
        y yVar = (y) atomicReferenceA.get();
        if (yVar == f59269b) {
            return;
        }
        int i7 = yVar != null ? yVar.f59263c : 0;
        if (i7 >= f59268a) {
            return;
        }
        segment.f59266f = yVar;
        segment.f59262b = 0;
        segment.f59263c = i7 + 8192;
        if (androidx.lifecycle.e.a(atomicReferenceA, yVar, segment)) {
            return;
        }
        segment.f59266f = null;
    }

    public static final y c() {
        AtomicReference atomicReferenceA = f59272e.a();
        y yVar = f59269b;
        y yVar2 = (y) atomicReferenceA.getAndSet(yVar);
        if (yVar2 == yVar) {
            return new y();
        }
        if (yVar2 == null) {
            atomicReferenceA.set(null);
            return new y();
        }
        atomicReferenceA.set(yVar2.f59266f);
        yVar2.f59266f = null;
        yVar2.f59263c = 0;
        return yVar2;
    }
}
