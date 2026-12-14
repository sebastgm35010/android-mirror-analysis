package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
final class DelimitedRangesSequence implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f52703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f52704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f52705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f52706d;

    /* JADX INFO: renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"kotlin/text/DelimitedRangesSequence$iterator$1", "", "Lkotlin/ranges/IntRange;", "", "f", "()V", "g", "()Lkotlin/ranges/IntRange;", "", "hasNext", "()Z", "", "b", "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", "f0", "getCurrentStartIndex", "setCurrentStartIndex", "currentStartIndex", "g0", "getNextSearchIndex", "setNextSearchIndex", "nextSearchIndex", "h0", "Lkotlin/ranges/IntRange;", "getNextItem", "setNextItem", "(Lkotlin/ranges/IntRange;)V", "nextItem", "i0", "getCounter", "setCounter", "counter", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class AnonymousClass1 implements Iterator<IntRange>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int nextState = -1;

        /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
        private int currentStartIndex;

        /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
        private int nextSearchIndex;

        /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
        private IntRange nextItem;

        /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
        private int counter;

        AnonymousClass1() {
            int iN = kotlin.ranges.d.n(DelimitedRangesSequence.this.f52704b, 0, DelimitedRangesSequence.this.f52703a.length());
            this.currentStartIndex = iN;
            this.nextSearchIndex = iN;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x0098  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        private final void f() {
            Pair pair;
            if (this.nextSearchIndex < 0) {
                this.nextState = 0;
                this.nextItem = null;
                return;
            }
            if (DelimitedRangesSequence.this.f52705c > 0) {
                int i7 = this.counter + 1;
                this.counter = i7;
                if (i7 >= DelimitedRangesSequence.this.f52705c) {
                    this.nextItem = new IntRange(this.currentStartIndex, StringsKt__StringsKt.U(DelimitedRangesSequence.this.f52703a));
                    this.nextSearchIndex = -1;
                } else if (this.nextSearchIndex > DelimitedRangesSequence.this.f52703a.length() && (pair = (Pair) DelimitedRangesSequence.this.f52706d.invoke(DelimitedRangesSequence.this.f52703a, Integer.valueOf(this.nextSearchIndex))) != null) {
                    int iIntValue = ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    this.nextItem = kotlin.ranges.d.t(this.currentStartIndex, iIntValue);
                    int i8 = iIntValue + iIntValue2;
                    this.currentStartIndex = i8;
                    this.nextSearchIndex = i8 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.nextItem = new IntRange(this.currentStartIndex, StringsKt__StringsKt.U(DelimitedRangesSequence.this.f52703a));
                    this.nextSearchIndex = -1;
                }
            } else if (this.nextSearchIndex > DelimitedRangesSequence.this.f52703a.length()) {
                this.nextItem = new IntRange(this.currentStartIndex, StringsKt__StringsKt.U(DelimitedRangesSequence.this.f52703a));
                this.nextSearchIndex = -1;
            } else {
                int iIntValue3 = ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
                int iIntValue4 = ((Number) pair.getSecond()).intValue();
                this.nextItem = kotlin.ranges.d.t(this.currentStartIndex, iIntValue3);
                int i9 = iIntValue3 + iIntValue4;
                this.currentStartIndex = i9;
                this.nextSearchIndex = i9 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.nextState = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public IntRange next() {
            if (this.nextState == -1) {
                f();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.nextItem;
            Intrinsics.h(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.nextItem = null;
            this.nextState = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState == -1) {
                f();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public DelimitedRangesSequence(CharSequence input, int i7, int i8, Function2 getNextMatch) {
        Intrinsics.j(input, "input");
        Intrinsics.j(getNextMatch, "getNextMatch");
        this.f52703a = input;
        this.f52704b = i7;
        this.f52705c = i8;
        this.f52706d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    /* JADX INFO: renamed from: iterator */
    public Iterator getF52632a() {
        return new AnonymousClass1();
    }
}
