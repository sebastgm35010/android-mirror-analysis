package kotlin.reflect.jvm.internal.impl.resolve.scopes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DescriptorKindExclude {

    public static final class NonExtensions extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NonExtensions f51784a = new NonExtensions();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f51785b;

        static {
            DescriptorKindFilter.Companion companion = DescriptorKindFilter.f51787c;
            f51785b = (~(companion.i() | companion.d())) & companion.b();
        }

        private NonExtensions() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        public int a() {
            return f51785b;
        }
    }

    public static final class TopLevelPackages extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TopLevelPackages f51786a = new TopLevelPackages();

        private TopLevelPackages() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
