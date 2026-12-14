package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder\n*L\n1#1,254:1\n201#1:256\n13#2:255\n207#3:257\n207#3:258\n207#3:259\n207#3:260\n207#3:261\n207#3:262\n207#3:263\n207#3:264\n207#3:265\n207#3:266\n207#3:267\n207#3:268\n207#3:269\n207#3:270\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n*L\n52#1:256\n41#1:255\n53#1:257\n58#1:258\n63#1:259\n75#1:260\n80#1:261\n128#1:262\n148#1:263\n154#1:264\n160#1:265\n167#1:266\n172#1:267\n178#1:268\n184#1:269\n191#1:270\n*E\n"})
public final class PredefinedEnhancementInfoKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JavaTypeQualifiers f50560a = new JavaTypeQualifiers(NullabilityQualifier.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JavaTypeQualifiers f50561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final JavaTypeQualifiers f50562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f50563d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        f50561b = new JavaTypeQualifiers(nullabilityQualifier, null, false, false, 8, null);
        f50562c = new JavaTypeQualifiers(nullabilityQualifier, null, true, false, 8, null);
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f50721a;
        String strH = signatureBuildingComponents.h("Object");
        String strG = signatureBuildingComponents.g("Predicate");
        String strG2 = signatureBuildingComponents.g("Function");
        String strG3 = signatureBuildingComponents.g("Consumer");
        String strG4 = signatureBuildingComponents.g("BiFunction");
        String strG5 = signatureBuildingComponents.g("BiConsumer");
        String strG6 = signatureBuildingComponents.g("UnaryOperator");
        String strI = signatureBuildingComponents.i("stream/Stream");
        String strI2 = signatureBuildingComponents.i("Optional");
        SignatureEnhancementBuilder signatureEnhancementBuilder = new SignatureEnhancementBuilder();
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.i("Iterator")).a("forEachRemaining", new f(strG3));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.h("Iterable")).a("spliterator", new q(signatureBuildingComponents));
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.i("Collection"));
        classEnhancementBuilder.a("removeIf", new z(strG));
        classEnhancementBuilder.a("stream", new a0(strI));
        classEnhancementBuilder.a("parallelStream", new b0(strI));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.i("List")).a("replaceAll", new c0(strG6));
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder2 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.i("Map"));
        classEnhancementBuilder2.a("forEach", new d0(strG5));
        classEnhancementBuilder2.a("putIfAbsent", new e0(strH));
        classEnhancementBuilder2.a("replace", new f0(strH));
        classEnhancementBuilder2.a("replace", new g0(strH));
        classEnhancementBuilder2.a("replaceAll", new g(strG4));
        classEnhancementBuilder2.a("compute", new h(strH, strG4));
        classEnhancementBuilder2.a("computeIfAbsent", new i(strH, strG2));
        classEnhancementBuilder2.a("computeIfPresent", new j(strH, strG4));
        classEnhancementBuilder2.a(StepManeuver.MERGE, new k(strH, strG4));
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder3 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strI2);
        classEnhancementBuilder3.a("empty", new l(strI2));
        classEnhancementBuilder3.a("of", new m(strH, strI2));
        classEnhancementBuilder3.a("ofNullable", new n(strH, strI2));
        classEnhancementBuilder3.a("get", new o(strH));
        classEnhancementBuilder3.a("ifPresent", new p(strG3));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.h("ref/Reference")).a("get", new r(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strG).a("test", new s(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.g("BiPredicate")).a("test", new t(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strG3).a("accept", new u(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strG5).a("accept", new v(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strG2).a("apply", new w(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strG4).a("apply", new x(strH));
        new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.g("Supplier")).a("get", new y(strH));
        f50563d = signatureEnhancementBuilder.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String JUStream, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JUStream, "$JUStream");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.c(JUStream, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(String JFUnaryOperator, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFUnaryOperator, "$JFUnaryOperator");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JFUnaryOperator, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(String JFConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFConsumer, "$JFConsumer");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JFConsumer, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(String JFBiConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFBiConsumer, "$JFBiConsumer");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JFBiConsumer, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.c(JLObject, f50560a);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.c(JLObject, f50560a);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.d(JvmPrimitiveType.BOOLEAN);
        return Unit.f48771a;
    }

    public static final Map e0() {
        return f50563d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFBiFunction, "$JFBiFunction");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JFBiFunction, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String JLObject, String JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JFBiFunction, "$JFBiFunction");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f50560a;
        function.b(JFBiFunction, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers2);
        function.c(JLObject, javaTypeQualifiers2);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String JLObject, String JFFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JFFunction, "$JFFunction");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JFFunction, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        function.c(JLObject, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String JLObject, String JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JFBiFunction, "$JFBiFunction");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f50562c;
        JavaTypeQualifiers javaTypeQualifiers3 = f50560a;
        function.b(JFBiFunction, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers3);
        function.c(JLObject, javaTypeQualifiers3);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String JLObject, String JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JFBiFunction, "$JFBiFunction");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f50562c;
        function.b(JLObject, javaTypeQualifiers2);
        JavaTypeQualifiers javaTypeQualifiers3 = f50560a;
        function.b(JFBiFunction, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers2, javaTypeQualifiers3);
        function.c(JLObject, javaTypeQualifiers3);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JUOptional, "$JUOptional");
        Intrinsics.j(function, "$this$function");
        function.c(JUOptional, f50561b, f50562c);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String JLObject, String JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JUOptional, "$JUOptional");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50562c;
        function.b(JLObject, javaTypeQualifiers);
        function.c(JUOptional, f50561b, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String JLObject, String JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(JUOptional, "$JUOptional");
        Intrinsics.j(function, "$this$function");
        function.b(JLObject, f50560a);
        function.c(JUOptional, f50561b, f50562c);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        function.c(JLObject, f50562c);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String JFConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFConsumer, "$JFConsumer");
        Intrinsics.j(function, "$this$function");
        function.b(JFConsumer, f50561b, f50562c);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        function.c(JLObject, f50560a);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        function.b(JLObject, f50561b);
        function.d(JvmPrimitiveType.BOOLEAN);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(SignatureBuildingComponents this_signatures, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(this_signatures, "$this_signatures");
        Intrinsics.j(function, "$this$function");
        String strI = this_signatures.i("Spliterator");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.c(strI, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.d(JvmPrimitiveType.BOOLEAN);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        function.b(JLObject, f50561b);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.c(JLObject, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JLObject, javaTypeQualifiers);
        function.b(JLObject, javaTypeQualifiers);
        function.c(JLObject, javaTypeQualifiers);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(String JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JLObject, "$JLObject");
        Intrinsics.j(function, "$this$function");
        function.c(JLObject, f50561b);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String JFPredicate, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JFPredicate, "$JFPredicate");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.b(JFPredicate, javaTypeQualifiers, javaTypeQualifiers);
        function.d(JvmPrimitiveType.BOOLEAN);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(String JUStream, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.j(JUStream, "$JUStream");
        Intrinsics.j(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f50561b;
        function.c(JUStream, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f48771a;
    }
}
