package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJsr305Settings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,26:1\n1#2:27\n216#3,2:28\n37#4,2:30\n*S KotlinDebug\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n*L\n19#1:28,2\n20#1:30,2\n*E\n"})
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReportLevel f50194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReportLevel f50195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f50196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f50197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50198e;

    public Jsr305Settings(ReportLevel globalLevel, ReportLevel reportLevel, Map userDefinedLevelForSpecificAnnotation) {
        Intrinsics.j(globalLevel, "globalLevel");
        Intrinsics.j(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f50194a = globalLevel;
        this.f50195b = reportLevel;
        this.f50196c = userDefinedLevelForSpecificAnnotation;
        this.f50197d = LazyKt__LazyJVMKt.b(new g(this));
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f50198e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] b(Jsr305Settings this$0) {
        Intrinsics.j(this$0, "this$0");
        List listC = kotlin.collections.e.c();
        listC.add(this$0.f50194a.g());
        ReportLevel reportLevel = this$0.f50195b;
        if (reportLevel != null) {
            listC.add("under-migration:" + reportLevel.g());
        }
        for (Map.Entry entry : this$0.f50196c.entrySet()) {
            listC.add('@' + entry.getKey() + ':' + ((ReportLevel) entry.getValue()).g());
        }
        return (String[]) kotlin.collections.e.a(listC).toArray(new String[0]);
    }

    public final ReportLevel c() {
        return this.f50194a;
    }

    public final ReportLevel d() {
        return this.f50195b;
    }

    public final Map e() {
        return this.f50196c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f50194a == jsr305Settings.f50194a && this.f50195b == jsr305Settings.f50195b && Intrinsics.e(this.f50196c, jsr305Settings.f50196c);
    }

    public final boolean f() {
        return this.f50198e;
    }

    public int hashCode() {
        int iHashCode = this.f50194a.hashCode() * 31;
        ReportLevel reportLevel = this.f50195b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f50196c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f50194a + ", migrationLevel=" + this.f50195b + ", userDefinedLevelForSpecificAnnotation=" + this.f50196c + ')';
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i7 & 2) != 0 ? null : reportLevel2, (i7 & 4) != 0 ? t.i() : map);
    }
}
