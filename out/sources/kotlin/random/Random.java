package kotlin.random;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.umeng.analytics.pro.bc;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b'\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lkotlin/random/Random;", "", "", "bitCount", "g", "(I)I", bc.aM, "()I", TypedValues.TransitionType.S_FROM, "until", bc.aI, "(II)I", "<init>", "()V", "b", "Default", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/Random\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public abstract class Random {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Random f49172f0 = PlatformImplementationsKt.f48995a.b();

    /* JADX INFO: renamed from: kotlin.random.Random$Default, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "", "bitCount", "g", "(I)I", bc.aM, "()I", TypedValues.TransitionType.S_FROM, "until", bc.aI, "(II)I", "defaultRandom", "Lkotlin/random/Random;", "<init>", "()V", bc.aB, "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class Companion extends Random implements Serializable {

        /* JADX INFO: renamed from: kotlin.random.Random$Default$a */
        private static final class a implements Serializable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f49173b = new a();
            private static final long serialVersionUID = 0;

            private a() {
            }

            private final Object readResolve() {
                return Random.INSTANCE;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object writeReplace() {
            return a.f49173b;
        }

        @Override // kotlin.random.Random
        public int g(int bitCount) {
            return Random.f49172f0.g(bitCount);
        }

        @Override // kotlin.random.Random
        public int h() {
            return Random.f49172f0.h();
        }

        @Override // kotlin.random.Random
        public int i(int from, int until) {
            return Random.f49172f0.i(from, until);
        }

        private Companion() {
        }
    }

    public abstract int g(int bitCount);

    public int h() {
        return g(32);
    }

    public int i(int from, int until) {
        int iH;
        int i7;
        int iG;
        RandomKt.b(from, until);
        int i8 = until - from;
        if (i8 > 0 || i8 == Integer.MIN_VALUE) {
            if (((-i8) & i8) == i8) {
                iG = g(RandomKt.c(i8));
            } else {
                do {
                    iH = h() >>> 1;
                    i7 = iH % i8;
                } while ((iH - i7) + (i8 - 1) < 0);
                iG = i7;
            }
            return from + iG;
        }
        while (true) {
            int iH2 = h();
            if (from <= iH2 && iH2 < until) {
                return iH2;
            }
        }
    }
}
