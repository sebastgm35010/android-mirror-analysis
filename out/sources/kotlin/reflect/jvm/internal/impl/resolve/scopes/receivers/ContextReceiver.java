package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitContextReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CallableDescriptor f51853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Name f51854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextReceiver(CallableDescriptor declarationDescriptor, KotlinType receiverType, Name name, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics.j(declarationDescriptor, "declarationDescriptor");
        Intrinsics.j(receiverType, "receiverType");
        this.f51853c = declarationDescriptor;
        this.f51854d = name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver
    public Name a() {
        return this.f51854d;
    }

    public CallableDescriptor d() {
        return this.f51853c;
    }

    public String toString() {
        return "Cxt { " + d() + " }";
    }
}
