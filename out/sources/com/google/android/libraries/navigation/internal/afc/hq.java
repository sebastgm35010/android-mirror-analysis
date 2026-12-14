package com.google.android.libraries.navigation.internal.afc;

import java.util.Arrays;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class hq implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f19950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gi f19951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19953d = 1024;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private hj f19954e = null;

    public hq(gi giVar, long j7, int i7) {
        this.f19951b = giVar;
        this.f19952c = j7;
        if ((i7 & 4096) != 0) {
            this.f19950a = i7;
        } else {
            this.f19950a = i7 | 16448;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19950a;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        hj hjVar = this.f19954e;
        if (hjVar != null) {
            return hjVar.estimateSize();
        }
        if (!this.f19951b.hasNext()) {
            return 0L;
        }
        long j7 = this.f19952c;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        hj hjVar = this.f19954e;
        if (hjVar != null) {
            hjVar.forEachRemaining(consumer);
            this.f19954e = null;
        }
        this.f19951b.forEachRemaining(consumer);
        this.f19952c = 0L;
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        hj hjVar = this.f19954e;
        if (hjVar != null) {
            boolean zTryAdvance = hjVar.tryAdvance(consumer);
            if (!zTryAdvance) {
                this.f19954e = null;
            }
            return zTryAdvance;
        }
        if (!this.f19951b.hasNext()) {
            return false;
        }
        this.f19952c--;
        consumer.accept(this.f19951b.next());
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        if (!this.f19951b.hasNext()) {
            return null;
        }
        long j7 = this.f19952c;
        int iMin = j7 > 0 ? (int) Math.min(this.f19953d, j7) : this.f19953d;
        Object[] objArrCopyOf = new Object[iMin];
        int i7 = 0;
        while (i7 < iMin && this.f19951b.hasNext()) {
            objArrCopyOf[i7] = this.f19951b.next();
            this.f19952c--;
            i7++;
        }
        if (iMin < this.f19953d && this.f19951b.hasNext()) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, this.f19953d);
            while (this.f19951b.hasNext() && i7 < this.f19953d) {
                objArrCopyOf[i7] = this.f19951b.next();
                this.f19952c--;
                i7++;
            }
        }
        this.f19953d = Math.min(NTLMConstants.FLAG_UNIDENTIFIED_8, this.f19953d + 1024);
        int i8 = this.f19950a;
        gd.a(objArrCopyOf, 0, i7);
        hl hlVar = new hl(objArrCopyOf, 0, i7, i8);
        if (this.f19951b.hasNext()) {
            return hlVar;
        }
        this.f19954e = hlVar;
        return hlVar.trySplit();
    }
}
