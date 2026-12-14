package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
final class a implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterDescriptor f49784b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DeclarationDescriptor f49785f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f49786g0;

    public a(TypeParameterDescriptor originalDescriptor, DeclarationDescriptor declarationDescriptor, int i7) {
        Intrinsics.j(originalDescriptor, "originalDescriptor");
        Intrinsics.j(declarationDescriptor, "declarationDescriptor");
        this.f49784b = originalDescriptor;
        this.f49785f0 = declarationDescriptor;
        this.f49786g0 = i7;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public boolean B() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return this.f49784b.T(declarationDescriptorVisitor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public StorageManager a0() {
        StorageManager storageManagerA0 = this.f49784b.a0();
        Intrinsics.i(storageManagerA0, "getStorageManager(...)");
        return storageManagerA0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public DeclarationDescriptor b() {
        return this.f49785f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f49784b.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public int getIndex() {
        return this.f49786g0 + this.f49784b.getIndex();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        Name name = this.f49784b.getName();
        Intrinsics.i(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement source = this.f49784b.getSource();
        Intrinsics.i(source, "getSource(...)");
        return source;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public List getUpperBounds() {
        List upperBounds = this.f49784b.getUpperBounds();
        Intrinsics.i(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public Variance h() {
        Variance varianceH = this.f49784b.h();
        Intrinsics.i(varianceH, "getVariance(...)");
        return varianceH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        TypeConstructor typeConstructorK = this.f49784b.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return typeConstructorK;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public SimpleType p() {
        SimpleType simpleTypeP = this.f49784b.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        return simpleTypeP;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public boolean t() {
        return this.f49784b.t();
    }

    public String toString() {
        return this.f49784b + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor F0() {
        TypeParameterDescriptor typeParameterDescriptorA = this.f49784b.F0();
        Intrinsics.i(typeParameterDescriptorA, "getOriginal(...)");
        return typeParameterDescriptorA;
    }
}
