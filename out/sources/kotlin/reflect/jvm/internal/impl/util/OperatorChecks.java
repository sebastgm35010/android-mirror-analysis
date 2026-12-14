package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nmodifierChecks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/OperatorChecks\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 modifierChecks.kt\norg/jetbrains/kotlin/util/AbstractModifierChecks\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1#2:265\n171#3:266\n171#3:270\n171#3:271\n1755#4,3:267\n*S KotlinDebug\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/OperatorChecks\n*L\n189#1:266\n203#1:270\n220#1:271\n203#1:267,3\n*E\n"})
public final class OperatorChecks extends AbstractModifierChecks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OperatorChecks f52443a = new OperatorChecks();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f52444b;

    static {
        Name name = OperatorNameConventions.f52457k;
        MemberKindCheck.MemberOrExtension memberOrExtension = MemberKindCheck.MemberOrExtension.f52437b;
        Checks checks = new Checks(name, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks2 = new Checks(OperatorNameConventions.f52458l, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(2)}, c.f52490b);
        Name name2 = OperatorNameConventions.f52447b;
        b bVar = b.f52488a;
        ValueParameterCountCheck.AtLeast atLeast = new ValueParameterCountCheck.AtLeast(2);
        a aVar = a.f52486a;
        Checks checks3 = new Checks(name2, new Check[]{memberOrExtension, bVar, atLeast, aVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks4 = new Checks(OperatorNameConventions.f52449c, new Check[]{memberOrExtension, bVar, new ValueParameterCountCheck.AtLeast(3), aVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks5 = new Checks(OperatorNameConventions.f52450d, new Check[]{memberOrExtension, bVar, new ValueParameterCountCheck.Equals(2), aVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks6 = new Checks(OperatorNameConventions.f52455i, new Check[]{memberOrExtension}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name3 = OperatorNameConventions.f52454h;
        ValueParameterCountCheck.SingleValueParameter singleValueParameter = ValueParameterCountCheck.SingleValueParameter.f52485b;
        ReturnsCheck.ReturnsBoolean returnsBoolean = ReturnsCheck.ReturnsBoolean.f52476d;
        Checks checks7 = new Checks(name3, new Check[]{memberOrExtension, singleValueParameter, bVar, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name4 = OperatorNameConventions.f52456j;
        ValueParameterCountCheck.NoValueParameters noValueParameters = ValueParameterCountCheck.NoValueParameters.f52484b;
        f52444b = kotlin.collections.f.n(checks, checks2, checks3, checks4, checks5, checks6, checks7, new Checks(name4, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f52459m, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f52460n, new Check[]{memberOrExtension, noValueParameters, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.I, new Check[]{memberOrExtension, singleValueParameter, bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.J, new Check[]{memberOrExtension, singleValueParameter, bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f52451e, new Check[]{MemberKindCheck.Member.f52436b}, d.f52491b), new Checks(OperatorNameConventions.f52453g, new Check[]{memberOrExtension, ReturnsCheck.ReturnsInt.f52477d, singleValueParameter, bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.S, new Check[]{memberOrExtension, singleValueParameter, bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.R, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(kotlin.collections.f.n(OperatorNameConventions.f52470x, OperatorNameConventions.f52471y), new Check[]{memberOrExtension}, e.f52492b), new Checks(OperatorNameConventions.X, new Check[]{memberOrExtension, ReturnsCheck.ReturnsUnit.f52478d, singleValueParameter, bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f52462p, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private OperatorChecks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(FunctionDescriptor Checks) {
        Intrinsics.j(Checks, "$this$Checks");
        List listG = Checks.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt___CollectionsKt.t0(listG);
        boolean z6 = false;
        if (valueParameterDescriptor != null && !DescriptorUtilsKt.f(valueParameterDescriptor) && valueParameterDescriptor.x0() == null) {
            z6 = true;
        }
        if (z6) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public static final String g(FunctionDescriptor Checks) {
        boolean z6;
        Intrinsics.j(Checks, "$this$Checks");
        DeclarationDescriptor declarationDescriptorB = Checks.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        if (h(declarationDescriptorB)) {
            z6 = true;
        } else {
            Collection collectionE = Checks.e();
            Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
            Collection collection = collectionE;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        DeclarationDescriptor declarationDescriptorB2 = ((FunctionDescriptor) it.next()).b();
                        Intrinsics.i(declarationDescriptorB2, "getContainingDeclaration(...)");
                        if (h(declarationDescriptorB2)) {
                        }
                    } else if (DescriptorUtilKt.c(Checks)) {
                        z6 = false;
                    }
                    z6 = true;
                }
            } else if (DescriptorUtilKt.c(Checks)) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        if (z6) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("must override ''equals()'' in Any");
        DeclarationDescriptor declarationDescriptorB3 = Checks.b();
        Intrinsics.i(declarationDescriptorB3, "getContainingDeclaration(...)");
        if (InlineClassesUtilsKt.g(declarationDescriptorB3)) {
            DescriptorRenderer descriptorRenderer = DescriptorRenderer.f51625j;
            DeclarationDescriptor declarationDescriptorB4 = Checks.b();
            Intrinsics.h(declarationDescriptorB4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            SimpleType simpleTypeP = ((ClassDescriptor) declarationDescriptorB4).p();
            Intrinsics.i(simpleTypeP, "getDefaultType(...)");
            sb.append(" or define ''equals(other: " + descriptorRenderer.U(TypeUtilsKt.D(simpleTypeP)) + "): Boolean''");
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    private static final boolean h(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.a0((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    public static final String i(FunctionDescriptor Checks) {
        boolean z6;
        Intrinsics.j(Checks, "$this$Checks");
        ReceiverParameterDescriptor receiverParameterDescriptorZ = Checks.Z();
        if (receiverParameterDescriptorZ == null) {
            receiverParameterDescriptorZ = Checks.c0();
        }
        OperatorChecks operatorChecks = f52443a;
        if (receiverParameterDescriptorZ == null) {
            z6 = false;
        } else {
            KotlinType returnType = Checks.getReturnType();
            if (returnType != null) {
                KotlinType type = receiverParameterDescriptorZ.getType();
                Intrinsics.i(type, "getType(...)");
                if (!TypeUtilsKt.w(returnType, type)) {
                    if (operatorChecks.j(Checks, receiverParameterDescriptorZ)) {
                        z6 = false;
                    }
                }
            } else if (operatorChecks.j(Checks, receiverParameterDescriptorZ)) {
                z6 = false;
            }
            z6 = true;
        }
        if (z6) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    private final boolean j(FunctionDescriptor functionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        ClassId classIdN;
        KotlinType returnType;
        ReceiverValue value = receiverParameterDescriptor.getValue();
        Intrinsics.i(value, "getValue(...)");
        if (!(value instanceof ImplicitClassReceiver)) {
            return false;
        }
        ClassDescriptor classDescriptorI = ((ImplicitClassReceiver) value).i();
        if (!classDescriptorI.o0() || (classIdN = DescriptorUtilsKt.n(classDescriptorI)) == null) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorC = FindClassInModuleKt.c(DescriptorUtilsKt.s(classDescriptorI), classIdN);
        TypeAliasDescriptor typeAliasDescriptor = classifierDescriptorC instanceof TypeAliasDescriptor ? (TypeAliasDescriptor) classifierDescriptorC : null;
        if (typeAliasDescriptor == null || (returnType = functionDescriptor.getReturnType()) == null) {
            return false;
        }
        return TypeUtilsKt.w(returnType, typeAliasDescriptor.W());
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractModifierChecks
    public List b() {
        return f52444b;
    }
}
