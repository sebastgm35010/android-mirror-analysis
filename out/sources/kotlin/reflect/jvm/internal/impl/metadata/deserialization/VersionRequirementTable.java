package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
public final class VersionRequirementTable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f51269b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final VersionRequirementTable f51270c = new VersionRequirementTable(f.k());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f51271a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VersionRequirementTable a(ProtoBuf.VersionRequirementTable table) {
            Intrinsics.j(table, "table");
            if (table.t() == 0) {
                return b();
            }
            List listU = table.u();
            Intrinsics.i(listU, "getRequirementList(...)");
            return new VersionRequirementTable(listU, null);
        }

        public final VersionRequirementTable b() {
            return VersionRequirementTable.f51270c;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VersionRequirementTable(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private VersionRequirementTable(List list) {
        this.f51271a = list;
    }
}
