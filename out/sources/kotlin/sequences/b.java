package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.EmptyIterator;

/* JADX INFO: loaded from: classes7.dex */
final class b implements Sequence, DropTakeSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f52684a = new b();

    private b() {
    }

    @Override // kotlin.sequences.DropTakeSequence
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(int i7) {
        return f52684a;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return EmptyIterator.f48833b;
    }
}
