package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class Checks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Name f52426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Regex f52427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f52428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f52429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Check[] f52430e;

    static final class a implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52431b = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.j(functionDescriptor, "<this>");
            return null;
        }
    }

    static final class b implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f52432b = new b();

        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.j(functionDescriptor, "<this>");
            return null;
        }
    }

    static final class c implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f52433b = new c();

        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.j(functionDescriptor, "<this>");
            return null;
        }
    }

    private Checks(Name name, Regex regex, Collection collection, Function1 function1, Check... checkArr) {
        this.f52426a = name;
        this.f52427b = regex;
        this.f52428c = collection;
        this.f52429d = function1;
        this.f52430e = checkArr;
    }

    public final CheckResult a(FunctionDescriptor functionDescriptor) {
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        for (Check check : this.f52430e) {
            String strA = check.a(functionDescriptor);
            if (strA != null) {
                return new CheckResult.IllegalSignature(strA);
            }
        }
        String str = (String) this.f52429d.invoke(functionDescriptor);
        return str != null ? new CheckResult.IllegalSignature(str) : CheckResult.SuccessCheck.f52425b;
    }

    public final boolean b(FunctionDescriptor functionDescriptor) {
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        if (this.f52426a != null && !Intrinsics.e(functionDescriptor.getName(), this.f52426a)) {
            return false;
        }
        if (this.f52427b != null) {
            String strF = functionDescriptor.getName().f();
            Intrinsics.i(strF, "asString(...)");
            if (!this.f52427b.d(strF)) {
                return false;
            }
        }
        Collection collection = this.f52428c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ Checks(Name name, Check[] checkArr, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(name, checkArr, (i7 & 4) != 0 ? a.f52431b : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Name name, Check[] checks, Function1 additionalChecks) {
        this(name, (Regex) null, (Collection) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.j(name, "name");
        Intrinsics.j(checks, "checks");
        Intrinsics.j(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Regex regex, Check[] checkArr, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, checkArr, (i7 & 4) != 0 ? b.f52432b : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Regex regex, Check[] checks, Function1 additionalChecks) {
        this((Name) null, regex, (Collection) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.j(regex, "regex");
        Intrinsics.j(checks, "checks");
        Intrinsics.j(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Collection collection, Check[] checkArr, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, checkArr, (i7 & 4) != 0 ? c.f52433b : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Collection nameList, Check[] checks, Function1 additionalChecks) {
        this((Name) null, (Regex) null, nameList, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.j(nameList, "nameList");
        Intrinsics.j(checks, "checks");
        Intrinsics.j(additionalChecks, "additionalChecks");
    }
}
