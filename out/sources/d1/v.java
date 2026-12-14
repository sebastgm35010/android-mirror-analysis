package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function3 f47323a = (Function3) TypeIntrinsics.f(a.f47324b, 3);

    /* synthetic */ class a extends FunctionReferenceImpl implements Function3, SuspendFunction {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f47324b = new a();

        a() {
            super(3, kotlinx.coroutines.flow.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, Object obj, Continuation continuation) {
            return fVar.emit(obj, continuation);
        }
    }
}
