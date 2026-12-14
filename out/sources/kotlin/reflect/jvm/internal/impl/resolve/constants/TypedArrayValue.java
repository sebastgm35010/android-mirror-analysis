package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public final class TypedArrayValue extends ArrayValue {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinType f51751c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypedArrayValue(List value, KotlinType type) {
        super(value, new d(type));
        Intrinsics.j(value, "value");
        Intrinsics.j(type, "type");
        this.f51751c = type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType c(KotlinType type, ModuleDescriptor it) {
        Intrinsics.j(type, "$type");
        Intrinsics.j(it, "it");
        return type;
    }

    public final KotlinType e() {
        return this.f51751c;
    }
}
