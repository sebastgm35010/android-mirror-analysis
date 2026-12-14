package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyJavaTypeParameterResolver implements TypeParameterResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyJavaResolverContext f50358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeclarationDescriptor f50359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f50361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50362e;

    public LazyJavaTypeParameterResolver(LazyJavaResolverContext c7, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int i7) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(typeParameterOwner, "typeParameterOwner");
        this.f50358a = c7;
        this.f50359b = containingDeclaration;
        this.f50360c = i7;
        this.f50361d = CollectionsKt.d(typeParameterOwner.getTypeParameters());
        this.f50362e = c7.e().c(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyJavaTypeParameterDescriptor c(LazyJavaTypeParameterResolver this$0, JavaTypeParameter typeParameter) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(typeParameter, "typeParameter");
        Integer num = (Integer) this$0.f50361d.get(typeParameter);
        if (num == null) {
            return null;
        }
        return new LazyJavaTypeParameterDescriptor(ContextKt.k(ContextKt.d(this$0.f50358a, this$0), this$0.f50359b.getAnnotations()), typeParameter, this$0.f50360c + num.intValue(), this$0.f50359b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
    public TypeParameterDescriptor a(JavaTypeParameter javaTypeParameter) {
        Intrinsics.j(javaTypeParameter, "javaTypeParameter");
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor = (LazyJavaTypeParameterDescriptor) this.f50362e.invoke(javaTypeParameter);
        return lazyJavaTypeParameterDescriptor != null ? lazyJavaTypeParameterDescriptor : this.f50358a.f().a(javaTypeParameter);
    }
}
