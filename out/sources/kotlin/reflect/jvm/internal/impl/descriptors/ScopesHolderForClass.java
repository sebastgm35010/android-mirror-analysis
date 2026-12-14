package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class ScopesHolderForClass<T extends MemberScope> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassDescriptor f49763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f49764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinTypeRefiner f49765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotNullLazyValue f49766d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49762f = {Reflection.j(new PropertyReference1Impl(Reflection.b(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f49761e = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScopesHolderForClass a(ClassDescriptor classDescriptor, StorageManager storageManager, KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, Function1 scopeFactory) {
            Intrinsics.j(classDescriptor, "classDescriptor");
            Intrinsics.j(storageManager, "storageManager");
            Intrinsics.j(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics.j(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, storageManager, function1, kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope d(ScopesHolderForClass this$0, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(kotlinTypeRefiner, "$kotlinTypeRefiner");
        return (MemberScope) this$0.f49764b.invoke(kotlinTypeRefiner);
    }

    private final MemberScope e() {
        return (MemberScope) StorageKt.a(this.f49766d, this, f49762f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope f(ScopesHolderForClass this$0) {
        Intrinsics.j(this$0, "this$0");
        return (MemberScope) this$0.f49764b.invoke(this$0.f49765c);
    }

    public final MemberScope c(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.d(DescriptorUtilsKt.s(this.f49763a))) {
            return e();
        }
        TypeConstructor typeConstructorK = this.f49763a.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.e(typeConstructorK) ? e() : kotlinTypeRefiner.c(this.f49763a, new h(this, kotlinTypeRefiner));
    }

    private ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f49763a = classDescriptor;
        this.f49764b = function1;
        this.f49765c = kotlinTypeRefiner;
        this.f49766d = storageManager.e(new g(this));
    }
}
