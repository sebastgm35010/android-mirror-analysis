package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeserializedTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1557#2:59\n1628#2,3:60\n*S KotlinDebug\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n*L\n51#1:59\n51#1:60,3\n*E\n"})
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final DeserializationContext f52072o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ProtoBuf.TypeParameter f52073p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final DeserializedAnnotations f52074q0;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(DeserializationContext c7, ProtoBuf.TypeParameter proto, int i7) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(proto, "proto");
        StorageManager storageManagerH = c7.h();
        DeclarationDescriptor declarationDescriptorE = c7.e();
        Annotations annotationsB = Annotations.f49796c0.b();
        Name nameB = NameResolverUtilKt.b(c7.g(), proto.L());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f51966a;
        ProtoBuf.TypeParameter.Variance varianceR = proto.R();
        Intrinsics.i(varianceR, "getVariance(...)");
        super(storageManagerH, declarationDescriptorE, annotationsB, nameB, protoEnumFlags.d(varianceR), proto.M(), i7, SourceElement.f49767a, SupertypeLoopChecker.EMPTY.f49769a);
        this.f52072o0 = c7;
        this.f52073p0 = proto;
        this.f52074q0 = new DeserializedAnnotations(c7.h(), new e0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List I0(DeserializedTypeParameterDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return CollectionsKt___CollectionsKt.S0(this$0.f52072o0.c().d().d(this$0.f52073p0, this$0.f52072o0.g()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected List G0() {
        List listS = ProtoTypeTableUtilKt.s(this.f52073p0, this.f52072o0.j());
        if (listS.isEmpty()) {
            return kotlin.collections.e.e(DescriptorUtilsKt.m(this).y());
        }
        List list = listS;
        TypeDeserializer typeDeserializerI = this.f52072o0.i();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializerI.u((ProtoBuf.Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public DeserializedAnnotations getAnnotations() {
        return this.f52074q0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public Void F0(KotlinType type) {
        Intrinsics.j(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
