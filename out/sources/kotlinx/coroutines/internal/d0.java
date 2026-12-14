package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.y2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f53067a = new z("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f53068b = a.f53071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function2 f53069c = b.f53072b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function2 f53070d = c.f53073b;

    static final class a extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f53071b = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, CoroutineContext.Element element) {
            if (!(element instanceof y2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
        }
    }

    static final class b extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f53072b = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y2 invoke(y2 y2Var, CoroutineContext.Element element) {
            if (y2Var != null) {
                return y2Var;
            }
            if (element instanceof y2) {
                return (y2) element;
            }
            return null;
        }
    }

    static final class c extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f53073b = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i0 invoke(i0 i0Var, CoroutineContext.Element element) {
            if (element instanceof y2) {
                y2 y2Var = (y2) element;
                i0Var.a(y2Var, y2Var.G(i0Var.f53092a));
            }
            return i0Var;
        }
    }

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f53067a) {
            return;
        }
        if (obj instanceof i0) {
            ((i0) obj).b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f53069c);
        if (objFold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((y2) objFold).i(coroutineContext, obj);
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f53068b);
        Intrinsics.g(objFold);
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f53067a;
        }
        return obj instanceof Integer ? coroutineContext.fold(new i0(coroutineContext, ((Number) obj).intValue()), f53070d) : ((y2) obj).G(coroutineContext);
    }
}
