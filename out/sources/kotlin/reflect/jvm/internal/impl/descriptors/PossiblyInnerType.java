package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class PossiblyInnerType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassifierDescriptorWithTypeParameters f49758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f49759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PossiblyInnerType f49760c;

    public PossiblyInnerType(ClassifierDescriptorWithTypeParameters classifierDescriptor, List arguments, PossiblyInnerType possiblyInnerType) {
        Intrinsics.j(classifierDescriptor, "classifierDescriptor");
        Intrinsics.j(arguments, "arguments");
        this.f49758a = classifierDescriptor;
        this.f49759b = arguments;
        this.f49760c = possiblyInnerType;
    }

    public final List a() {
        return this.f49759b;
    }

    public final ClassifierDescriptorWithTypeParameters b() {
        return this.f49758a;
    }

    public final PossiblyInnerType c() {
        return this.f49760c;
    }
}
