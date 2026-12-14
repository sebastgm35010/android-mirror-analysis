package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReturnsCheck implements Check {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f52474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f52475c;

    public static final class ReturnsBoolean extends ReturnsCheck {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ReturnsBoolean f52476d = new ReturnsBoolean();

        private ReturnsBoolean() {
            super("Boolean", f.f52493b, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KotlinType c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.j(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeN = kotlinBuiltIns.n();
            Intrinsics.i(simpleTypeN, "getBooleanType(...)");
            return simpleTypeN;
        }
    }

    public static final class ReturnsInt extends ReturnsCheck {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ReturnsInt f52477d = new ReturnsInt();

        private ReturnsInt() {
            super("Int", g.f52494b, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KotlinType c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.j(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeD = kotlinBuiltIns.D();
            Intrinsics.i(simpleTypeD, "getIntType(...)");
            return simpleTypeD;
        }
    }

    public static final class ReturnsUnit extends ReturnsCheck {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ReturnsUnit f52478d = new ReturnsUnit();

        private ReturnsUnit() {
            super("Unit", h.f52495b, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KotlinType c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.j(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeZ = kotlinBuiltIns.Z();
            Intrinsics.i(simpleTypeZ, "getUnitType(...)");
            return simpleTypeZ;
        }
    }

    public /* synthetic */ ReturnsCheck(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String a(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public boolean b(FunctionDescriptor functionDescriptor) {
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        return Intrinsics.e(functionDescriptor.getReturnType(), this.f52474b.invoke(DescriptorUtilsKt.m(functionDescriptor)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.f52475c;
    }

    private ReturnsCheck(String str, Function1 function1) {
        this.f52473a = str;
        this.f52474b = function1;
        this.f52475c = "must return " + str;
    }
}
