package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.f;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationUtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Name f49791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Name f49792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Name f49793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Name f49794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Name f49795e;

    static {
        Name nameM = Name.m(CrashHianalyticsData.MESSAGE);
        Intrinsics.i(nameM, "identifier(...)");
        f49791a = nameM;
        Name nameM2 = Name.m("replaceWith");
        Intrinsics.i(nameM2, "identifier(...)");
        f49792b = nameM2;
        Name nameM3 = Name.m(HttpConstants.LEVEL);
        Intrinsics.i(nameM3, "identifier(...)");
        f49793c = nameM3;
        Name nameM4 = Name.m("expression");
        Intrinsics.i(nameM4, "identifier(...)");
        f49794d = nameM4;
        Name nameM5 = Name.m("imports");
        Intrinsics.i(nameM5, "identifier(...)");
        f49795e = nameM5;
    }

    public static final AnnotationDescriptor b(KotlinBuiltIns kotlinBuiltIns, String message, String replaceWith, String level, boolean z6) {
        Intrinsics.j(kotlinBuiltIns, "<this>");
        Intrinsics.j(message, "message");
        Intrinsics.j(replaceWith, "replaceWith");
        Intrinsics.j(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, StandardNames.FqNames.B, t.l(TuplesKt.a(f49794d, new StringValue(replaceWith)), TuplesKt.a(f49795e, new ArrayValue(f.k(), new a(kotlinBuiltIns)))), false, 8, null);
        FqName fqName = StandardNames.FqNames.f49594y;
        Pair pairA = TuplesKt.a(f49791a, new StringValue(message));
        Pair pairA2 = TuplesKt.a(f49792b, new AnnotationValue(builtInAnnotationDescriptor));
        Name name = f49793c;
        ClassId classIdC = ClassId.f51393d.c(StandardNames.FqNames.A);
        Name nameM = Name.m(level);
        Intrinsics.i(nameM, "identifier(...)");
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, t.l(pairA, pairA2, TuplesKt.a(name, new EnumValue(classIdC, nameM))), z6);
    }

    public static /* synthetic */ AnnotationDescriptor c(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = "";
        }
        if ((i7 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i7 & 8) != 0) {
            z6 = false;
        }
        return b(kotlinBuiltIns, str, str2, str3, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType d(KotlinBuiltIns this_createDeprecatedAnnotation, ModuleDescriptor module) {
        Intrinsics.j(this_createDeprecatedAnnotation, "$this_createDeprecatedAnnotation");
        Intrinsics.j(module, "module");
        SimpleType simpleTypeL = module.m().l(Variance.INVARIANT, this_createDeprecatedAnnotation.W());
        Intrinsics.i(simpleTypeL, "getArrayType(...)");
        return simpleTypeL;
    }
}
