package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyJavaResolverContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JavaResolverComponents f50353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterResolver f50354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f50355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f50356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaTypeResolver f50357e;

    public LazyJavaResolverContext(JavaResolverComponents components, TypeParameterResolver typeParameterResolver, Lazy delegateForDefaultTypeQualifiers) {
        Intrinsics.j(components, "components");
        Intrinsics.j(typeParameterResolver, "typeParameterResolver");
        Intrinsics.j(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f50353a = components;
        this.f50354b = typeParameterResolver;
        this.f50355c = delegateForDefaultTypeQualifiers;
        this.f50356d = delegateForDefaultTypeQualifiers;
        this.f50357e = new JavaTypeResolver(this, typeParameterResolver);
    }

    public final JavaResolverComponents a() {
        return this.f50353a;
    }

    public final JavaTypeQualifiersByElementType b() {
        return (JavaTypeQualifiersByElementType) this.f50356d.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public final Lazy c() {
        return this.f50355c;
    }

    public final ModuleDescriptor d() {
        return this.f50353a.m();
    }

    public final StorageManager e() {
        return this.f50353a.u();
    }

    public final TypeParameterResolver f() {
        return this.f50354b;
    }

    public final JavaTypeResolver g() {
        return this.f50357e;
    }
}
