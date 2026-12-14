package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;

/* JADX INFO: loaded from: classes7.dex */
public final class RuntimeModuleData {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f50064c = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeserializationComponents f50065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PackagePartScopeCache f50066b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RuntimeModuleData a(ClassLoader classLoader) {
            Intrinsics.j(classLoader, "classLoader");
            ReflectKotlinClassFinder reflectKotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            DeserializationComponentsForJava.Companion companion = DeserializationComponentsForJava.f50672b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.i(classLoader2, "getClassLoader(...)");
            DeserializationComponentsForJava.Companion.ModuleData moduleDataA = companion.a(reflectKotlinClassFinder, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.f50063b, RuntimeSourceElementFactory.f50067a);
            return new RuntimeModuleData(moduleDataA.a().a(), new PackagePartScopeCache(moduleDataA.b(), reflectKotlinClassFinder), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache, DefaultConstructorMarker defaultConstructorMarker) {
        this(deserializationComponents, packagePartScopeCache);
    }

    public final DeserializationComponents a() {
        return this.f50065a;
    }

    public final ModuleDescriptor b() {
        return this.f50065a.q();
    }

    public final PackagePartScopeCache c() {
        return this.f50066b;
    }

    private RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache) {
        this.f50065a = deserializationComponents;
        this.f50066b = packagePartScopeCache;
    }
}
