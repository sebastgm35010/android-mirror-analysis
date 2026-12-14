package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class k {
    public static final e a(e eVar, int i7, c1.e eVar2) {
        if (i7 < 0 && i7 != -2 && i7 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i7).toString());
        }
        if (i7 == -1 && eVar2 != c1.e.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i7 == -1) {
            eVar2 = c1.e.DROP_OLDEST;
            i7 = 0;
        }
        int i8 = i7;
        c1.e eVar3 = eVar2;
        return eVar instanceof d1.q ? d1.q.a.a((d1.q) eVar, null, i8, eVar3, 1, null) : new d1.h(eVar, null, i8, eVar3, 2, null);
    }

    public static /* synthetic */ e b(e eVar, int i7, c1.e eVar2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = -2;
        }
        if ((i8 & 2) != 0) {
            eVar2 = c1.e.SUSPEND;
        }
        return g.b(eVar, i7, eVar2);
    }
}
