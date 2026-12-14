package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1557#2:76\n1628#2,3:77\n*S KotlinDebug\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n*L\n62#1:76\n62#1:77,3\n*E\n"})
public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final LazyJavaResolverContext f50461o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final JavaTypeParameter f50462p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaTypeParameterDescriptor(LazyJavaResolverContext c7, JavaTypeParameter javaTypeParameter, int i7, DeclarationDescriptor containingDeclaration) {
        super(c7.e(), containingDeclaration, new LazyJavaAnnotations(c7, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i7, SourceElement.f49767a, c7.a().v());
        Intrinsics.j(c7, "c");
        Intrinsics.j(javaTypeParameter, "javaTypeParameter");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        this.f50461o0 = c7;
        this.f50462p0 = javaTypeParameter;
    }

    private final List H0() {
        Collection upperBounds = this.f50462p0.getUpperBounds();
        if (upperBounds.isEmpty()) {
            SimpleType simpleTypeI = this.f50461o0.d().m().i();
            Intrinsics.i(simpleTypeI, "getAnyType(...)");
            SimpleType simpleTypeI2 = this.f50461o0.d().m().I();
            Intrinsics.i(simpleTypeI2, "getNullableAnyType(...)");
            return kotlin.collections.e.e(KotlinTypeFactory.e(simpleTypeI, simpleTypeI2));
        }
        Collection collection = upperBounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f50461o0.g().p((JavaClassifierType) it.next(), JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected List E0(List bounds) {
        Intrinsics.j(bounds, "bounds");
        return this.f50461o0.a().r().r(this, bounds, this.f50461o0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected void F0(KotlinType type) {
        Intrinsics.j(type, "type");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected List G0() {
        return H0();
    }
}
