package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nInlineClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/InlineClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class InlineClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Name f49742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SimpleTypeMarker f49743b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassRepresentation(Name underlyingPropertyName, SimpleTypeMarker underlyingType) {
        super(null);
        Intrinsics.j(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.j(underlyingType, "underlyingType");
        this.f49742a = underlyingPropertyName;
        this.f49743b = underlyingType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    public boolean a(Name name) {
        Intrinsics.j(name, "name");
        return Intrinsics.e(this.f49742a, name);
    }

    public final Name c() {
        return this.f49742a;
    }

    public final SimpleTypeMarker d() {
        return this.f49743b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f49742a + ", underlyingType=" + this.f49743b + ')';
    }
}
