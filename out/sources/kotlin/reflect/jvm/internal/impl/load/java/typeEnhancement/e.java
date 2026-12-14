package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
final class e implements Annotations {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f50589b;

    public e(FqName fqNameToMatch) {
        Intrinsics.j(fqNameToMatch, "fqNameToMatch");
        this.f50589b = fqNameToMatch;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        if (Intrinsics.e(fqName, this.f50589b)) {
            return d.f50587a;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return kotlin.collections.f.k().iterator();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean j(FqName fqName) {
        return Annotations.DefaultImpls.b(this, fqName);
    }
}
