package kotlin.reflect.jvm.internal.impl.types;

import com.mapbox.search.result.SearchAddress;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
    public SimpleType() {
        super(null);
    }

    public abstract SimpleType O0(boolean z6);

    public abstract SimpleType P0(TypeAttributes typeAttributes);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<AnnotationDescriptor> it = getAnnotations().iterator();
        while (it.hasNext()) {
            kotlin.text.j.i(sb, "[", DescriptorRenderer.Q(DescriptorRenderer.f51626k, it.next(), null, 2, null), "] ");
        }
        sb.append(H0());
        if (!F0().isEmpty()) {
            CollectionsKt___CollectionsKt.n0(F0(), sb, SearchAddress.SEPARATOR, "<", ">", 0, null, null, 112, null);
        }
        if (I0()) {
            sb.append("?");
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }
}
