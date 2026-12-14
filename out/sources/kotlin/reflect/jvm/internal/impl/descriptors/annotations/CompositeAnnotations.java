package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,123:1\n1734#2,3:124\n1368#2:129\n1454#2,5:130\n1251#3,2:127\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n*L\n105#1:124,3\n112#1:129\n112#1:130,5\n107#1:127,2\n*E\n"})
public final class CompositeAnnotations implements Annotations {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f49805b;

    public CompositeAnnotations(List delegates) {
        Intrinsics.j(delegates, "delegates");
        this.f49805b = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotationDescriptor d(FqName fqName, Annotations it) {
        Intrinsics.j(fqName, "$fqName");
        Intrinsics.j(it, "it");
        return it.a(fqName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence e(Annotations it) {
        Intrinsics.j(it, "it");
        return CollectionsKt___CollectionsKt.W(it);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public AnnotationDescriptor a(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return (AnnotationDescriptor) SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.B(CollectionsKt___CollectionsKt.W(this.f49805b), new c(fqName)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List list = this.f49805b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.t(CollectionsKt___CollectionsKt.W(this.f49805b), d.f49812b).getF52632a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean j(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        Iterator f52632a = CollectionsKt___CollectionsKt.W(this.f49805b).getF52632a();
        while (f52632a.hasNext()) {
            if (((Annotations) f52632a.next()).j(fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(Annotations... delegates) {
        this(ArraysKt___ArraysKt.z0(delegates));
        Intrinsics.j(delegates, "delegates");
    }
}
