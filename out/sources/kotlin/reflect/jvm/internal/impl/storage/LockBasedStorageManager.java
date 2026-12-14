package kotlin.reflect.jvm.internal.impl.storage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class LockBasedStorageManager implements StorageManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f52149d = StringsKt__StringsKt.X0(LockBasedStorageManager.class.getCanonicalName(), FileUtils.FILE_EXTENSION_SEPARATOR, "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final StorageManager f52150e = new a("NO_LOCKS", ExceptionHandlingStrategy.f52154a, EmptySimpleLock.f52148b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SimpleLock f52151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExceptionHandlingStrategy f52152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f52153c;

    public interface ExceptionHandlingStrategy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ExceptionHandlingStrategy f52154a = new a();

        static class a implements ExceptionHandlingStrategy {
            a() {
            }

            private static /* synthetic */ void a(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.ExceptionHandlingStrategy
            public RuntimeException handleException(Throwable th) {
                if (th == null) {
                    a(0);
                }
                throw ExceptionUtilsKt.b(th);
            }
        }

        RuntimeException handleException(Throwable th);
    }

    static class a extends LockBasedStorageManager {
        a(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock) {
            super(str, exceptionHandlingStrategy, simpleLock, null);
        }

        private static /* synthetic */ void j(int i7) {
            String str = i7 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 1 ? 3 : 2];
            if (i7 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i7 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i7 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        protected n p(String str, Object obj) {
            if (str == null) {
                j(0);
            }
            n nVarA = n.a();
            if (nVarA == null) {
                j(1);
            }
            return nVarA;
        }
    }

    class b extends i {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ Object f52155h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LockBasedStorageManager lockBasedStorageManager, Function0 function0, Object obj) {
            super(lockBasedStorageManager, function0);
            this.f52155h0 = obj;
        }

        private static /* synthetic */ void a(int i7) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g
        protected n c(boolean z6) {
            n nVarD = n.d(this.f52155h0);
            if (nVarD == null) {
                a(0);
            }
            return nVarD;
        }
    }

    class c extends j {

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ Function1 f52157i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        final /* synthetic */ Function1 f52158j0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(LockBasedStorageManager lockBasedStorageManager, Function0 function0, Function1 function1, Function1 function2) {
            super(lockBasedStorageManager, function0);
            this.f52157i0 = function1;
            this.f52158j0 = function2;
        }

        private static /* synthetic */ void a(int i7) {
            String str = i7 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i7 != 2 ? 2 : 3];
            if (i7 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = EasyDriveProp.VALUE;
            }
            if (i7 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i7 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g
        protected n c(boolean z6) {
            Function1 function1 = this.f52157i0;
            if (function1 == null) {
                n nVarC = super.c(z6);
                if (nVarC == null) {
                    a(0);
                }
                return nVarC;
            }
            n nVarD = n.d(function1.invoke(Boolean.valueOf(z6)));
            if (nVarD == null) {
                a(1);
            }
            return nVarD;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.h
        protected void d(Object obj) {
            if (obj == null) {
                a(2);
            }
            this.f52158j0.invoke(obj);
        }
    }

    private static class d extends e implements CacheWithNotNullValues {
        /* synthetic */ d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        private static /* synthetic */ void b(int i7) {
            String str = i7 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 3 ? 3 : 2];
            if (i7 == 1) {
                objArr[0] = "map";
            } else if (i7 == 2) {
                objArr[0] = "computation";
            } else if (i7 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i7 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i7 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i7 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.e, kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues
        public Object a(Object obj, Function0 function0) {
            if (function0 == null) {
                b(2);
            }
            Object objA = super.a(obj, function0);
            if (objA == null) {
                b(3);
            }
            return objA;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, null);
            if (lockBasedStorageManager == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    private static class e extends k implements CacheWithNullableValues {

        class a implements Function1 {
            a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object invoke(f fVar) {
                return fVar.f52161b.invoke();
            }
        }

        /* synthetic */ e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        private static /* synthetic */ void b(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "map";
            } else if (i7 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i7 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public Object a(Object obj, Function0 function0) {
            if (function0 == null) {
                b(2);
            }
            return invoke(new f(obj, function0));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f52160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function0 f52161b;

        public f(Object obj, Function0 function0) {
            this.f52160a = obj;
            this.f52161b = function0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f52160a.equals(((f) obj).f52160a);
        }

        public int hashCode() {
            return this.f52160a.hashCode();
        }
    }

    private static class g implements NullableLazyValue {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LockBasedStorageManager f52162b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Function0 f52163f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private volatile Object f52164g0;

        public g(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            if (lockBasedStorageManager == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
            this.f52164g0 = m.NOT_COMPUTED;
            this.f52162b = lockBasedStorageManager;
            this.f52163f0 = function0;
        }

        private static /* synthetic */ void a(int i7) {
            String str = (i7 == 2 || i7 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i7 == 2 || i7 == 3) ? 2 : 3];
            if (i7 == 1) {
                objArr[0] = "computable";
            } else if (i7 == 2 || i7 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i7 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i7 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i7 != 2 && i7 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 != 2 && i7 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        protected void b(Object obj) {
        }

        protected n c(boolean z6) {
            n nVarP = this.f52162b.p("in a lazy value", null);
            if (nVarP == null) {
                a(2);
            }
            return nVarP;
        }

        public boolean h() {
            return (this.f52164g0 == m.NOT_COMPUTED || this.f52164g0 == m.COMPUTING) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke;
            n nVarC;
            Object obj = this.f52164g0;
            if (!(obj instanceof m)) {
                return WrappedValues.f(obj);
            }
            this.f52162b.f52151a.lock();
            try {
                Object obj2 = this.f52164g0;
                if (obj2 instanceof m) {
                    m mVar = m.COMPUTING;
                    if (obj2 == mVar) {
                        this.f52164g0 = m.RECURSION_WAS_DETECTED;
                        n nVarC2 = c(true);
                        if (!nVarC2.c()) {
                            objInvoke = nVarC2.b();
                        } else if (obj2 == m.RECURSION_WAS_DETECTED) {
                            nVarC = c(false);
                            if (nVarC.c()) {
                                this.f52164g0 = mVar;
                                try {
                                    objInvoke = this.f52163f0.invoke();
                                    b(objInvoke);
                                    this.f52164g0 = objInvoke;
                                } catch (Throwable th) {
                                    if (ExceptionUtilsKt.a(th)) {
                                        this.f52164g0 = m.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f52164g0 == m.COMPUTING) {
                                        this.f52164g0 = WrappedValues.c(th);
                                    }
                                    throw this.f52162b.f52152b.handleException(th);
                                }
                            } else {
                                objInvoke = nVarC.b();
                            }
                        } else {
                            this.f52164g0 = mVar;
                            objInvoke = this.f52163f0.invoke();
                            b(objInvoke);
                            this.f52164g0 = objInvoke;
                        }
                    } else if (obj2 == m.RECURSION_WAS_DETECTED) {
                        nVarC = c(false);
                        if (nVarC.c()) {
                            objInvoke = nVarC.b();
                        } else {
                            this.f52164g0 = mVar;
                            objInvoke = this.f52163f0.invoke();
                            b(objInvoke);
                            this.f52164g0 = objInvoke;
                        }
                    } else {
                        this.f52164g0 = mVar;
                        objInvoke = this.f52163f0.invoke();
                        b(objInvoke);
                        this.f52164g0 = objInvoke;
                    }
                } else {
                    objInvoke = WrappedValues.f(obj2);
                }
                this.f52162b.f52151a.unlock();
                return objInvoke;
            } catch (Throwable th2) {
                this.f52162b.f52151a.unlock();
                throw th2;
            }
        }
    }

    private static abstract class h extends g {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private volatile kotlin.reflect.jvm.internal.impl.storage.a f52165h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
            this.f52165h0 = null;
        }

        private static /* synthetic */ void a(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g
        protected final void b(Object obj) {
            this.f52165h0 = new kotlin.reflect.jvm.internal.impl.storage.a(obj);
            try {
                d(obj);
            } finally {
                this.f52165h0 = null;
            }
        }

        protected abstract void d(Object obj);

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g, kotlin.jvm.functions.Function0
        public Object invoke() {
            kotlin.reflect.jvm.internal.impl.storage.a aVar = this.f52165h0;
            return (aVar == null || !aVar.b()) ? super.invoke() : aVar.a();
        }
    }

    private static class i extends g implements NotNullLazyValue {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i7) {
            String str = i7 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 2 ? 3 : 2];
            if (i7 == 1) {
                objArr[0] = "computable";
            } else if (i7 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i7 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i7 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                a(2);
            }
            return objInvoke;
        }
    }

    private static abstract class j extends h implements NotNullLazyValue {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                a(0);
            }
            if (function0 == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i7) {
            String str = i7 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 2 ? 3 : 2];
            if (i7 == 1) {
                objArr[0] = "computable";
            } else if (i7 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i7 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i7 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.h, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                a(2);
            }
            return objInvoke;
        }
    }

    private static class k implements MemoizedFunctionToNullable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LockBasedStorageManager f52166b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ConcurrentMap f52167f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final Function1 f52168g0;

        public k(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, Function1 function1) {
            if (lockBasedStorageManager == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
            this.f52166b = lockBasedStorageManager;
            this.f52167f0 = concurrentMap;
            this.f52168g0 = function1;
        }

        private static /* synthetic */ void b(int i7) {
            String str = (i7 == 3 || i7 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i7 == 3 || i7 == 4) ? 2 : 3];
            if (i7 == 1) {
                objArr[0] = "map";
            } else if (i7 == 2) {
                objArr[0] = "compute";
            } else if (i7 == 3 || i7 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i7 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i7 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i7 != 3 && i7 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 != 3 && i7 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        private AssertionError c(Object obj, Object obj2) {
            return (AssertionError) LockBasedStorageManager.q(new AssertionError("Inconsistent key detected. " + m.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f52166b));
        }

        private AssertionError d(Object obj, Object obj2) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.q(new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f52166b));
            if (assertionError == null) {
                b(4);
            }
            return assertionError;
        }

        private AssertionError f(Object obj, Throwable th) {
            return (AssertionError) LockBasedStorageManager.q(new AssertionError("Unable to remove " + obj + " under " + this.f52166b, th));
        }

        protected n e(Object obj, boolean z6) {
            n nVarP = this.f52166b.p("", obj);
            if (nVarP == null) {
                b(3);
            }
            return nVarP;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
  0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v21 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:66:0x005a, outer: #1 }] */
        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            AssertionError assertionErrorD;
            Object objInvoke;
            Object objPut;
            Object objD;
            n nVarE;
            Object obj2 = this.f52167f0.get(obj);
            if (obj2 != null && obj2 != m.COMPUTING) {
                return WrappedValues.d(obj2);
            }
            this.f52166b.f52151a.lock();
            try {
                Object obj3 = this.f52167f0.get(obj);
                m mVar = m.COMPUTING;
                if (obj3 == mVar) {
                    obj3 = m.RECURSION_WAS_DETECTED;
                    n nVarE2 = e(obj, true);
                    if (!nVarE2.c()) {
                        objD = nVarE2.b();
                    } else if (obj3 == m.RECURSION_WAS_DETECTED) {
                        nVarE = e(obj, false);
                        if (!nVarE.c()) {
                            objD = nVarE.b();
                        } else {
                            if (obj3 != null) {
                                assertionErrorD = null;
                                try {
                                    this.f52167f0.put(obj, mVar);
                                    objInvoke = this.f52168g0.invoke(obj);
                                    objPut = this.f52167f0.put(obj, WrappedValues.b(objInvoke));
                                    if (objPut == mVar) {
                                        this.f52166b.f52151a.unlock();
                                        return objInvoke;
                                    }
                                    assertionErrorD = d(obj, objPut);
                                    throw assertionErrorD;
                                } catch (Throwable th) {
                                    if (ExceptionUtilsKt.a(th)) {
                                        try {
                                            Object objRemove = this.f52167f0.remove(obj);
                                            if (objRemove != m.COMPUTING) {
                                                throw c(obj, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw f(obj, th2);
                                        }
                                    }
                                    if (th != assertionErrorD) {
                                        Object objPut2 = this.f52167f0.put(obj, WrappedValues.c(th));
                                        if (objPut2 != m.COMPUTING) {
                                            throw d(obj, objPut2);
                                        }
                                        throw this.f52166b.f52152b.handleException(th);
                                    }
                                    try {
                                        this.f52167f0.remove(obj);
                                        throw this.f52166b.f52152b.handleException(th);
                                    } catch (Throwable th3) {
                                        throw f(obj, th3);
                                    }
                                }
                                this.f52166b.f52151a.unlock();
                                throw th;
                            }
                            objD = WrappedValues.d(obj3);
                        }
                    } else {
                        if (obj3 != null) {
                            assertionErrorD = null;
                            this.f52167f0.put(obj, mVar);
                            objInvoke = this.f52168g0.invoke(obj);
                            objPut = this.f52167f0.put(obj, WrappedValues.b(objInvoke));
                            if (objPut == mVar) {
                                this.f52166b.f52151a.unlock();
                                return objInvoke;
                            }
                            assertionErrorD = d(obj, objPut);
                            throw assertionErrorD;
                            this.f52166b.f52151a.unlock();
                            throw th;
                        }
                        objD = WrappedValues.d(obj3);
                    }
                } else if (obj3 == m.RECURSION_WAS_DETECTED) {
                    nVarE = e(obj, false);
                    if (!nVarE.c()) {
                        objD = nVarE.b();
                    } else {
                        if (obj3 != null) {
                            assertionErrorD = null;
                            this.f52167f0.put(obj, mVar);
                            objInvoke = this.f52168g0.invoke(obj);
                            objPut = this.f52167f0.put(obj, WrappedValues.b(objInvoke));
                            if (objPut == mVar) {
                                this.f52166b.f52151a.unlock();
                                return objInvoke;
                            }
                            assertionErrorD = d(obj, objPut);
                            throw assertionErrorD;
                            this.f52166b.f52151a.unlock();
                            throw th;
                        }
                        objD = WrappedValues.d(obj3);
                    }
                } else {
                    if (obj3 != null) {
                        assertionErrorD = null;
                        this.f52167f0.put(obj, mVar);
                        objInvoke = this.f52168g0.invoke(obj);
                        objPut = this.f52167f0.put(obj, WrappedValues.b(objInvoke));
                        if (objPut == mVar) {
                            this.f52166b.f52151a.unlock();
                            return objInvoke;
                        }
                        assertionErrorD = d(obj, objPut);
                        throw assertionErrorD;
                        this.f52166b.f52151a.unlock();
                        throw th;
                    }
                    objD = WrappedValues.d(obj3);
                }
                this.f52166b.f52151a.unlock();
                return objD;
            } catch (Throwable th4) {
                this.f52166b.f52151a.unlock();
                throw th4;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable
        public boolean j(Object obj) {
            Object obj2 = this.f52167f0.get(obj);
            return (obj2 == null || obj2 == m.COMPUTING) ? false : true;
        }
    }

    private static class l extends k implements MemoizedFunctionToNotNull {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, Function1 function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
        }

        private static /* synthetic */ void b(int i7) {
            String str = i7 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 3 ? 3 : 2];
            if (i7 == 1) {
                objArr[0] = "map";
            } else if (i7 == 2) {
                objArr[0] = "compute";
            } else if (i7 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i7 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i7 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.k, kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            Object objInvoke = super.invoke(obj);
            if (objInvoke == null) {
                b(3);
            }
            return objInvoke;
        }
    }

    private enum m {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    private static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f52169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f52170b;

        private n(Object obj, boolean z6) {
            this.f52169a = obj;
            this.f52170b = z6;
        }

        public static n a() {
            return new n(null, true);
        }

        public static n d(Object obj) {
            return new n(obj, false);
        }

        public Object b() {
            return this.f52169a;
        }

        public boolean c() {
            return this.f52170b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f52169a);
        }
    }

    /* synthetic */ LockBasedStorageManager(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock, a aVar) {
        this(str, exceptionHandlingStrategy, simpleLock);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private static /* synthetic */ void j(int i7) {
        String str = (i7 == 10 || i7 == 13 || i7 == 20 || i7 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 10 || i7 == 13 || i7 == 20 || i7 == 37) ? 2 : 3];
        if (i7 == 1 || i7 == 3 || i7 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i7 != 6) {
            switch (i7) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30:
                case 31:
                case 32:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i7 == 10 || i7 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i7 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i7 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 10 && i7 != 13 && i7 != 20 && i7 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private static ConcurrentMap m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Throwable q(Throwable th) {
        if (th == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i7 = 0;
        while (i7 < length) {
            if (!stackTrace[i7].getClassName().startsWith(f52149d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i7, length);
                th.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return th;
            }
            i7++;
        }
        i7 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i7, length);
        th.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return th;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public NotNullLazyValue a(Function0 function0, Object obj) {
        if (function0 == null) {
            j(26);
        }
        if (obj == null) {
            j(27);
        }
        return new b(this, function0, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public NotNullLazyValue b(Function0 function0, Function1 function1, Function1 function2) {
        if (function0 == null) {
            j(28);
        }
        if (function2 == null) {
            j(29);
        }
        return new c(this, function0, function1, function2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public MemoizedFunctionToNullable c(Function1 function1) {
        if (function1 == null) {
            j(19);
        }
        MemoizedFunctionToNullable memoizedFunctionToNullableO = o(function1, m());
        if (memoizedFunctionToNullableO == null) {
            j(20);
        }
        return memoizedFunctionToNullableO;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public CacheWithNotNullValues d() {
        return new d(this, m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public NotNullLazyValue e(Function0 function0) {
        if (function0 == null) {
            j(23);
        }
        return new i(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public Object f(Function0 function0) {
        if (function0 == null) {
            j(34);
        }
        this.f52151a.lock();
        try {
            Object objInvoke = function0.invoke();
            this.f52151a.unlock();
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw this.f52152b.handleException(th);
            } catch (Throwable th2) {
                this.f52151a.unlock();
                throw th2;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public NullableLazyValue g(Function0 function0) {
        if (function0 == null) {
            j(30);
        }
        return new g(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public CacheWithNullableValues h() {
        return new e(this, m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    public MemoizedFunctionToNotNull i(Function1 function1) {
        if (function1 == null) {
            j(9);
        }
        MemoizedFunctionToNotNull memoizedFunctionToNotNullN = n(function1, m());
        if (memoizedFunctionToNotNullN == null) {
            j(10);
        }
        return memoizedFunctionToNotNullN;
    }

    public MemoizedFunctionToNotNull n(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new l(this, concurrentMap, function1);
    }

    public MemoizedFunctionToNullable o(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new k(this, concurrentMap, function1);
    }

    protected n p(String str, Object obj) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Recursion detected ");
        sb.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        throw ((AssertionError) q(new AssertionError(sb.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f52153c + ")";
    }

    private LockBasedStorageManager(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock) {
        if (str == null) {
            j(4);
        }
        if (exceptionHandlingStrategy == null) {
            j(5);
        }
        if (simpleLock == null) {
            j(6);
        }
        this.f52151a = simpleLock;
        this.f52152b = exceptionHandlingStrategy;
        this.f52153c = str;
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1) null);
    }

    public LockBasedStorageManager(String str, Runnable runnable, Function1 function1) {
        this(str, ExceptionHandlingStrategy.f52154a, SimpleLock.f52171a.a(runnable, function1));
    }
}
