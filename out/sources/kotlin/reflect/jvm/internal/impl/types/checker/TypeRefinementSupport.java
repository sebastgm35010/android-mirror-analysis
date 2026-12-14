package kotlin.reflect.jvm.internal.impl.types.checker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeRefinementSupport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f52334a;

    public static final class Enabled extends TypeRefinementSupport {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KotlinTypeRefiner f52335b;

        public final KotlinTypeRefiner b() {
            return this.f52335b;
        }
    }

    public final boolean a() {
        return this.f52334a;
    }
}
