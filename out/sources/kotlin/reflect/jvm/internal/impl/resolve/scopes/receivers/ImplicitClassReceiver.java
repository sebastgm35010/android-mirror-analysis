package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassDescriptor f51856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImplicitClassReceiver f51857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClassDescriptor f51858c;

    public ImplicitClassReceiver(ClassDescriptor classDescriptor, ImplicitClassReceiver implicitClassReceiver) {
        Intrinsics.j(classDescriptor, "classDescriptor");
        this.f51856a = classDescriptor;
        this.f51857b = implicitClassReceiver == null ? this : implicitClassReceiver;
        this.f51858c = classDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        SimpleType simpleTypeP = this.f51856a.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        return simpleTypeP;
    }

    public boolean equals(Object obj) {
        ClassDescriptor classDescriptor = this.f51856a;
        ImplicitClassReceiver implicitClassReceiver = obj instanceof ImplicitClassReceiver ? (ImplicitClassReceiver) obj : null;
        return Intrinsics.e(classDescriptor, implicitClassReceiver != null ? implicitClassReceiver.f51856a : null);
    }

    public int hashCode() {
        return this.f51856a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver
    public final ClassDescriptor i() {
        return this.f51856a;
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }
}
