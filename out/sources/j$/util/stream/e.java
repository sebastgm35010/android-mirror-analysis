package j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes2.dex */
final class e implements Collector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Supplier f48396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiConsumer f48397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BinaryOperator f48398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function f48399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f48400e;

    e(a aVar, b bVar, c cVar, d dVar, Set set) {
        this.f48396a = aVar;
        this.f48397b = bVar;
        this.f48398c = cVar;
        this.f48399d = dVar;
        this.f48400e = set;
    }

    @Override // java.util.stream.Collector
    public final BiConsumer accumulator() {
        return this.f48397b;
    }

    @Override // java.util.stream.Collector
    public final Set characteristics() {
        return this.f48400e;
    }

    @Override // java.util.stream.Collector
    public final BinaryOperator combiner() {
        return this.f48398c;
    }

    @Override // java.util.stream.Collector
    public final Function finisher() {
        return this.f48399d;
    }

    @Override // java.util.stream.Collector
    public final Supplier supplier() {
        return this.f48396a;
    }
}
