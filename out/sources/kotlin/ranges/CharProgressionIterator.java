package kotlin.ranges;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0018"}, d2 = {"Lkotlin/ranges/CharProgressionIterator;", "Lkotlin/collections/CharIterator;", "", "hasNext", "()Z", "", "f", "()C", "", "b", "I", "getStep", "()I", "step", "f0", "finalElement", "g0", "Z", "h0", "next", DirectionsCriteria.SOURCE_FIRST, DirectionsCriteria.DESTINATION_LAST, "<init>", "(CCI)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final class CharProgressionIterator extends CharIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int step;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final int finalElement;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private boolean hasNext;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private int next;

    public CharProgressionIterator(char c7, char c8, int i7) {
        this.step = i7;
        this.finalElement = c8;
        boolean z6 = true;
        if (i7 <= 0 ? Intrinsics.l(c7, c8) < 0 : Intrinsics.l(c7, c8) > 0) {
            z6 = false;
        }
        this.hasNext = z6;
        this.next = z6 ? c7 : c8;
    }

    @Override // kotlin.collections.CharIterator
    public char f() {
        int i7 = this.next;
        if (i7 != this.finalElement) {
            this.next = this.step + i7;
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return (char) i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }
}
