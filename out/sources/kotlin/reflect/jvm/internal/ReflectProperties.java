package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectProperties {

    public static class LazySoftVal<T> extends Val<T> implements Function0<T> {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Function0 f49385f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private volatile SoftReference f49386g0;

        public LazySoftVal(Object obj, Function0 function0) {
            if (function0 == null) {
                d(0);
            }
            this.f49386g0 = null;
            this.f49385f0 = function0;
            if (obj != null) {
                this.f49386g0 = new SoftReference(a(obj));
            }
        }

        private static /* synthetic */ void d(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj;
            SoftReference softReference = this.f49386g0;
            if (softReference != null && (obj = softReference.get()) != null) {
                return c(obj);
            }
            Object objInvoke = this.f49385f0.invoke();
            this.f49386g0 = new SoftReference(a(objInvoke));
            return objInvoke;
        }
    }

    public static abstract class Val<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Object f49387b = new a();

        static class a {
            a() {
            }
        }

        protected Object a(Object obj) {
            return obj == null ? f49387b : obj;
        }

        public final Object b(Object obj, Object obj2) {
            return invoke();
        }

        protected Object c(Object obj) {
            if (obj == f49387b) {
                return null;
            }
            return obj;
        }

        public abstract Object invoke();
    }

    private static /* synthetic */ void a(int i7) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    public static LazySoftVal b(Object obj, Function0 function0) {
        if (function0 == null) {
            a(0);
        }
        return new LazySoftVal(obj, function0);
    }

    public static LazySoftVal c(Function0 function0) {
        if (function0 == null) {
            a(1);
        }
        return b(null, function0);
    }
}
