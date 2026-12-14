package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n5343#2,7:102\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n*L\n73#1:102,7\n*E\n"})
public abstract class BinaryVersion {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f51230f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f51231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f51233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f51234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f51235e;

    @SourceDebugExtension({"SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,101:1\n1557#2:102\n1628#2,3:103\n37#3,2:106\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n*L\n97#1:102\n97#1:103,3\n98#1:106,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BinaryVersion(int... numbers) {
        List listK;
        Intrinsics.j(numbers, "numbers");
        this.f51231a = numbers;
        Integer numO = ArraysKt___ArraysKt.O(numbers, 0);
        this.f51232b = numO != null ? numO.intValue() : -1;
        Integer numO2 = ArraysKt___ArraysKt.O(numbers, 1);
        this.f51233c = numO2 != null ? numO2.intValue() : -1;
        Integer numO3 = ArraysKt___ArraysKt.O(numbers, 2);
        this.f51234d = numO3 != null ? numO3.intValue() : -1;
        if (numbers.length <= 3) {
            listK = f.k();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listK = CollectionsKt___CollectionsKt.S0(ArraysKt___ArraysJvmKt.e(numbers).subList(3, numbers.length));
        }
        this.f51235e = listK;
    }

    public final int a() {
        return this.f51232b;
    }

    public final int b() {
        return this.f51233c;
    }

    public final boolean c(int i7, int i8, int i9) {
        int i10 = this.f51232b;
        if (i10 > i7) {
            return true;
        }
        if (i10 < i7) {
            return false;
        }
        int i11 = this.f51233c;
        if (i11 > i8) {
            return true;
        }
        return i11 >= i8 && this.f51234d >= i9;
    }

    public final boolean d(BinaryVersion version) {
        Intrinsics.j(version, "version");
        return c(version.f51232b, version.f51233c, version.f51234d);
    }

    public final boolean e(int i7, int i8, int i9) {
        int i10 = this.f51232b;
        if (i10 < i7) {
            return true;
        }
        if (i10 > i7) {
            return false;
        }
        int i11 = this.f51233c;
        if (i11 < i8) {
            return true;
        }
        return i11 <= i8 && this.f51234d <= i9;
    }

    public boolean equals(Object obj) {
        if (obj != null && Intrinsics.e(getClass(), obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.f51232b == binaryVersion.f51232b && this.f51233c == binaryVersion.f51233c && this.f51234d == binaryVersion.f51234d && Intrinsics.e(this.f51235e, binaryVersion.f51235e)) {
                return true;
            }
        }
        return false;
    }

    protected final boolean f(BinaryVersion ourVersion) {
        Intrinsics.j(ourVersion, "ourVersion");
        int i7 = this.f51232b;
        if (i7 == 0) {
            if (ourVersion.f51232b != 0 || this.f51233c != ourVersion.f51233c) {
                return false;
            }
        } else if (i7 != ourVersion.f51232b || this.f51233c > ourVersion.f51233c) {
            return false;
        }
        return true;
    }

    public final int[] g() {
        return this.f51231a;
    }

    public int hashCode() {
        int i7 = this.f51232b;
        int i8 = i7 + (i7 * 31) + this.f51233c;
        int i9 = i8 + (i8 * 31) + this.f51234d;
        return i9 + (i9 * 31) + this.f51235e.hashCode();
    }

    public String toString() {
        int[] iArrG = g();
        ArrayList arrayList = new ArrayList();
        for (int i7 : iArrG) {
            if (i7 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i7));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt___CollectionsKt.p0(arrayList, FileUtils.FILE_EXTENSION_SEPARATOR, null, null, 0, null, null, 62, null);
    }
}
