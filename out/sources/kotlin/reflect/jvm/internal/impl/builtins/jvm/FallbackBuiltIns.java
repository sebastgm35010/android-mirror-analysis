package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: classes7.dex */
final class FallbackBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f49641h = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final KotlinBuiltIns f49642i = new FallbackBuiltIns();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KotlinBuiltIns a() {
            return FallbackBuiltIns.f49642i;
        }

        private Companion() {
        }
    }

    private FallbackBuiltIns() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        f(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PlatformDependentDeclarationFilter.All M() {
        return PlatformDependentDeclarationFilter.All.f49817a;
    }
}
