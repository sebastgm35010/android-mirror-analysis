package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KotlinBuiltIns f49800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f49801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f49802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f49803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f49804e;

    public BuiltInAnnotationDescriptor(KotlinBuiltIns builtIns, FqName fqName, Map allValueArguments, boolean z6) {
        Intrinsics.j(builtIns, "builtIns");
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(allValueArguments, "allValueArguments");
        this.f49800a = builtIns;
        this.f49801b = fqName;
        this.f49802c = allValueArguments;
        this.f49803d = z6;
        this.f49804e = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType e(BuiltInAnnotationDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.f49800a.o(this$0.d()).p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public Map a() {
        return this.f49802c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public FqName d() {
        return this.f49801b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f49767a;
        Intrinsics.i(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public KotlinType getType() {
        Object obj = this.f49804e.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        Intrinsics.i(obj, "getValue(...)");
        return (KotlinType) obj;
    }

    public /* synthetic */ BuiltInAnnotationDescriptor(KotlinBuiltIns kotlinBuiltIns, FqName fqName, Map map, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinBuiltIns, fqName, map, (i7 & 8) != 0 ? false : z6);
    }
}
