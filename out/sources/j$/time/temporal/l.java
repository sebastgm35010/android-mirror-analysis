package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public interface l extends m {
    default l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    l i(j$.time.i iVar);

    l l(long j7, p pVar);

    l m(long j7, TemporalUnit temporalUnit);
}
