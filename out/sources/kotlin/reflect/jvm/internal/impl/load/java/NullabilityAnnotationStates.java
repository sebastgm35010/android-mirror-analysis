package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.t;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f50246a = Companion.f50247a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f50247a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final NullabilityAnnotationStates f50248b = new NullabilityAnnotationStatesImpl(t.i());

        private Companion() {
        }

        public final NullabilityAnnotationStates a() {
            return f50248b;
        }
    }

    Object a(FqName fqName);
}
