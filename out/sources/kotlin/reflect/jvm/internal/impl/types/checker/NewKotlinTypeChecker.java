package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: loaded from: classes7.dex */
public interface NewKotlinTypeChecker extends KotlinTypeChecker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f52323b = Companion.f52324a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f52324a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final NewKotlinTypeCheckerImpl f52325b = new NewKotlinTypeCheckerImpl(KotlinTypeRefiner.Default.f52310a, null, 2, 0 == true ? 1 : 0);

        private Companion() {
        }

        public final NewKotlinTypeCheckerImpl a() {
            return f52325b;
        }
    }

    OverridingUtil b();

    KotlinTypeRefiner c();
}
