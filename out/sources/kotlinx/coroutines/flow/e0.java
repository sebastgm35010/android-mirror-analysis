package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes7.dex */
public interface e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52868a = a.f52869a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f52869a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final e0 f52870b = new f0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final e0 f52871c = new g0();

        private a() {
        }

        public static /* synthetic */ e0 b(a aVar, long j7, long j8, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 0;
            }
            if ((i7 & 2) != 0) {
                j8 = Long.MAX_VALUE;
            }
            return aVar.a(j7, j8);
        }

        public final e0 a(long j7, long j8) {
            return new h0(j7, j8);
        }

        public final e0 c() {
            return f52870b;
        }

        public final e0 d() {
            return f52871c;
        }
    }

    e a(i0 i0Var);
}
