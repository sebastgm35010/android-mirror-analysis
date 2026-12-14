package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class a extends AbstractIterator {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Iterator f52681g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Function1 f52682h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final HashSet f52683i0;

    public a(Iterator source, Function1 keySelector) {
        Intrinsics.j(source, "source");
        Intrinsics.j(keySelector, "keySelector");
        this.f52681g0 = source;
        this.f52682h0 = keySelector;
        this.f52683i0 = new HashSet();
    }

    @Override // kotlin.collections.AbstractIterator
    protected void f() {
        while (this.f52681g0.hasNext()) {
            Object next = this.f52681g0.next();
            if (this.f52683i0.add(this.f52682h0.invoke(next))) {
                h(next);
                return;
            }
        }
        g();
    }
}
