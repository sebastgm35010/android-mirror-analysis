package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.f;
import kotlin.collections.s;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Kind f50749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmMetadataVersion f50750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f50751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f50752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f50753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f50754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f50755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f50756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f50757i;

    @SourceDebugExtension({"SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n8578#2,2:76\n8838#2,4:78\n*S KotlinDebug\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n*L\n34#1:76,2\n34#1:78,4\n*E\n"})
    public enum Kind {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        @NotNull
        private static final Map<Integer, Kind> entryById;
        private final int id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());

        @NotNull
        public static final Companion Companion = new Companion(null);

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Kind a(int i7) {
                Kind kind = (Kind) Kind.entryById.get(Integer.valueOf(i7));
                return kind == null ? Kind.UNKNOWN : kind;
            }

            private Companion() {
            }
        }

        static {
            Kind[] kindArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(kindArrValues.length), 16));
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.id), kind);
            }
            entryById = linkedHashMap;
        }

        Kind(int i7) {
            this.id = i7;
        }

        public static final Kind i(int i7) {
            return Companion.a(i7);
        }
    }

    public KotlinClassHeader(Kind kind, JvmMetadataVersion metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i7, String str2, byte[] bArr) {
        Intrinsics.j(kind, "kind");
        Intrinsics.j(metadataVersion, "metadataVersion");
        this.f50749a = kind;
        this.f50750b = metadataVersion;
        this.f50751c = strArr;
        this.f50752d = strArr2;
        this.f50753e = strArr3;
        this.f50754f = str;
        this.f50755g = i7;
        this.f50756h = str2;
        this.f50757i = bArr;
    }

    private final boolean h(int i7, int i8) {
        return (i7 & i8) != 0;
    }

    public final String[] a() {
        return this.f50751c;
    }

    public final String[] b() {
        return this.f50752d;
    }

    public final Kind c() {
        return this.f50749a;
    }

    public final JvmMetadataVersion d() {
        return this.f50750b;
    }

    public final String e() {
        String str = this.f50754f;
        if (this.f50749a == Kind.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public final List f() {
        String[] strArr = this.f50751c;
        if (this.f50749a != Kind.MULTIFILE_CLASS) {
            strArr = null;
        }
        List listF = strArr != null ? ArraysKt___ArraysJvmKt.f(strArr) : null;
        return listF == null ? f.k() : listF;
    }

    public final String[] g() {
        return this.f50753e;
    }

    public final boolean i() {
        return h(this.f50755g, 2);
    }

    public final boolean j() {
        return h(this.f50755g, 16) && !h(this.f50755g, 32);
    }

    public String toString() {
        return this.f50749a + " version=" + this.f50750b;
    }
}
