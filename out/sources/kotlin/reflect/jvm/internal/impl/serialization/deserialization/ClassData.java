package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NameResolver f51887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ProtoBuf.Class f51888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BinaryVersion f51889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SourceElement f51890d;

    public ClassData(NameResolver nameResolver, ProtoBuf.Class classProto, BinaryVersion metadataVersion, SourceElement sourceElement) {
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(classProto, "classProto");
        Intrinsics.j(metadataVersion, "metadataVersion");
        Intrinsics.j(sourceElement, "sourceElement");
        this.f51887a = nameResolver;
        this.f51888b = classProto;
        this.f51889c = metadataVersion;
        this.f51890d = sourceElement;
    }

    public final NameResolver a() {
        return this.f51887a;
    }

    public final ProtoBuf.Class b() {
        return this.f51888b;
    }

    public final BinaryVersion c() {
        return this.f51889c;
    }

    public final SourceElement d() {
        return this.f51890d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassData)) {
            return false;
        }
        ClassData classData = (ClassData) obj;
        return Intrinsics.e(this.f51887a, classData.f51887a) && Intrinsics.e(this.f51888b, classData.f51888b) && Intrinsics.e(this.f51889c, classData.f51889c) && Intrinsics.e(this.f51890d, classData.f51890d);
    }

    public int hashCode() {
        return (((((this.f51887a.hashCode() * 31) + this.f51888b.hashCode()) * 31) + this.f51889c.hashCode()) * 31) + this.f51890d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f51887a + ", classProto=" + this.f51888b + ", metadataVersion=" + this.f51889c + ", sourceElement=" + this.f51890d + ')';
    }
}
