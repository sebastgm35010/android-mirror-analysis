package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmBuiltIns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,103:1\n1#2:104\n19#3:105\n*S KotlinDebug\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n*L\n80#1:105\n*E\n"})
public final class JvmBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49672k = {Reflection.j(new PropertyReference1Impl(Reflection.b(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Kind f49673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Function0 f49674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final NotNullLazyValue f49675j;

    public enum Kind {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
    }

    public static final class Settings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ModuleDescriptor f49676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f49677b;

        public Settings(ModuleDescriptor ownerModuleDescriptor, boolean z6) {
            Intrinsics.j(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f49676a = ownerModuleDescriptor;
            this.f49677b = z6;
        }

        public final ModuleDescriptor a() {
            return this.f49676a;
        }

        public final boolean b() {
            return this.f49677b;
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49678a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49678a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(StorageManager storageManager, Kind kind) {
        super(storageManager);
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(kind, "kind");
        this.f49673h = kind;
        this.f49675j = storageManager.e(new c(this, storageManager));
        int i7 = WhenMappings.f49678a[kind.ordinal()];
        if (i7 != 1) {
            if (i7 == 2) {
                f(false);
            } else {
                if (i7 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JvmBuiltInsCustomizer I0(JvmBuiltIns this$0, StorageManager storageManager) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(storageManager, "$storageManager");
        ModuleDescriptorImpl moduleDescriptorImplR = this$0.r();
        Intrinsics.i(moduleDescriptorImplR, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(moduleDescriptorImplR, storageManager, new e(this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Settings J0(JvmBuiltIns this$0) {
        Intrinsics.j(this$0, "this$0");
        Function0 function0 = this$0.f49674i;
        if (function0 == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        Settings settings = (Settings) function0.invoke();
        this$0.f49674i = null;
        return settings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Settings N0(ModuleDescriptor moduleDescriptor, boolean z6) {
        Intrinsics.j(moduleDescriptor, "$moduleDescriptor");
        return new Settings(moduleDescriptor, z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public List v() {
        Iterable iterableV = super.v();
        Intrinsics.i(iterableV, "getClassDescriptorFactories(...)");
        StorageManager storageManagerU = U();
        Intrinsics.i(storageManagerU, "getStorageManager(...)");
        ModuleDescriptorImpl moduleDescriptorImplR = r();
        Intrinsics.i(moduleDescriptorImplR, "getBuiltInsModule(...)");
        return CollectionsKt___CollectionsKt.z0(iterableV, new JvmBuiltInClassDescriptorFactory(storageManagerU, moduleDescriptorImplR, null, 4, null));
    }

    public final JvmBuiltInsCustomizer L0() {
        return (JvmBuiltInsCustomizer) StorageKt.a(this.f49675j, this, f49672k[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    protected PlatformDependentDeclarationFilter M() {
        return L0();
    }

    public final void M0(ModuleDescriptor moduleDescriptor, boolean z6) {
        Intrinsics.j(moduleDescriptor, "moduleDescriptor");
        O0(new d(moduleDescriptor, z6));
    }

    public final void O0(Function0 computation) {
        Intrinsics.j(computation, "computation");
        this.f49674i = computation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    protected AdditionalClassPartsProvider g() {
        return L0();
    }
}
