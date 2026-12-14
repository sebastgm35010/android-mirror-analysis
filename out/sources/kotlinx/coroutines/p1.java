package kotlinx.coroutines;

import java.io.Closeable;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p1 extends j0 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f53146b = new a(null);

    public static final class a extends AbstractCoroutineContextKey {

        /* JADX INFO: renamed from: kotlinx.coroutines.p1$a$a, reason: collision with other inner class name */
        static final class C0253a extends Lambda implements Function1 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0253a f53147b = new C0253a();

            C0253a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p1 invoke(CoroutineContext.Element element) {
                if (element instanceof p1) {
                    return (p1) element;
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(j0.Key, C0253a.f53147b);
        }
    }
}
