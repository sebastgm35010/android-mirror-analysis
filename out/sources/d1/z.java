package d1;

import kotlinx.coroutines.flow.i0;

/* JADX INFO: loaded from: classes7.dex */
final class z extends kotlinx.coroutines.flow.z implements i0 {
    public z(int i7) {
        super(1, Integer.MAX_VALUE, c1.e.DROP_OLDEST);
        g(Integer.valueOf(i7));
    }

    @Override // kotlinx.coroutines.flow.i0
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) L()).intValue());
        }
        return numValueOf;
    }

    public final boolean Z(int i7) {
        boolean zG;
        synchronized (this) {
            zG = g(Integer.valueOf(((Number) L()).intValue() + i7));
        }
        return zG;
    }
}
