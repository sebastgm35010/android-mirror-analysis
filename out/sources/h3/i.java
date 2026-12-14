package h3;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.s1;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f47804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f47805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Function1 f47806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Calendar f47807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Calendar f47808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Timer f47809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static TimerTask f47810h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f47803a = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final LinkedHashSet f47811i = new LinkedHashSet();

    public interface a {
        void onThemeChanged(b bVar);
    }

    public enum b {
        LIGHT(2),
        DARK(4),
        AUTO(8);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());

        @NotNull
        public static final a Companion = new a(null);

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(int i7) {
                b bVar = b.DARK;
                if (i7 == bVar.value) {
                    return bVar;
                }
                b bVar2 = b.LIGHT;
                return i7 == bVar2.value ? bVar2 : b.AUTO;
            }
        }

        b(int i7) {
            this.value = i7;
        }

        public final int k() {
            return this.value;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47812a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47812a = iArr;
        }
    }

    public static final class d extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47813b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ b f47814f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b bVar, Continuation continuation) {
            super(2, continuation);
            this.f47814f0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.f47814f0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.f47813b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            LinkedHashSet linkedHashSet = i.f47811i;
            b bVar = this.f47814f0;
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((a) it.next()).onThemeChanged(bVar);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((d) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final class e extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Function0 function0;
            boolean z6;
            if (i.f47803a.i()) {
                function0 = f.f47815b;
                z6 = true;
            } else {
                function0 = g.f47817b;
                z6 = false;
            }
            j.a(z6, function0);
        }
    }

    public static final class f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f47815b = new f();

        public static final class a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f47816b;

            public a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.f47816b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Iterator it = i.f47811i.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).onThemeChanged(b.DARK);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(n0 n0Var, Continuation continuation) {
                return ((a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2454invoke();
            return Unit.f48771a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2454invoke() {
            l.d(s1.f53158b, d1.c(), null, new a(null), 2, null);
        }
    }

    public static final class g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f47817b = new g();

        public static final class a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f47818b;

            public a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.f47818b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Iterator it = i.f47811i.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).onThemeChanged(b.LIGHT);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(n0 n0Var, Continuation continuation) {
                return ((a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2455invoke();
            return Unit.f48771a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2455invoke() {
            l.d(s1.f53158b, d1.c(), null, new a(null), 2, null);
        }
    }

    private i() {
    }

    private final SharedPreferences d(Context context) {
        if (context != null) {
            return context.getSharedPreferences("share_data", 0);
        }
        L.d("ThemeSetting", "getSharedPreferences() context is null");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        calendar.setTime(new Date());
        L.d("SunriseSunsetUtil", "当前时间:" + calendar.get(1) + '-' + calendar.get(2) + '-' + calendar.get(5) + ' ' + calendar.get(11) + ':' + calendar.get(12) + ':' + calendar.get(13));
        Calendar calendar2 = f47807e;
        if (calendar2 == null || f47808f == null) {
            int i7 = calendar.get(2);
            int i8 = calendar.get(11);
            if (4 > i7 || i7 >= 9) {
                if (i8 >= 18 || i8 < 7) {
                    return true;
                }
            } else if (i8 >= 19 || i8 < 6) {
                return true;
            }
        } else {
            Intrinsics.g(calendar2);
            Calendar calendar3 = f47808f;
            Intrinsics.g(calendar3);
            if (calendar2.before(calendar3)) {
                Calendar calendar4 = f47807e;
                Intrinsics.g(calendar4);
                if (calendar.before(calendar4)) {
                    return true;
                }
                Calendar calendar5 = f47808f;
                Intrinsics.g(calendar5);
                if (calendar.after(calendar5)) {
                    return true;
                }
            } else {
                Calendar calendar6 = f47808f;
                Intrinsics.g(calendar6);
                if (calendar.after(calendar6) && calendar.before(f47807e)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void p() {
        Timer timer = f47809g;
        if (timer != null) {
            Intrinsics.g(timer);
            timer.cancel();
            f47809g = null;
        }
        TimerTask timerTask = f47810h;
        if (timerTask != null) {
            Intrinsics.g(timerTask);
            timerTask.cancel();
            f47810h = null;
        }
    }

    public final Context c() {
        Context context = f47804b;
        if (context != null) {
            return context;
        }
        Intrinsics.B("context");
        return null;
    }

    public final Function1 e() {
        return f47806d;
    }

    public final b f() {
        SharedPreferences sharedPreferencesD = d(c());
        return sharedPreferencesD != null ? b.Companion.a(sharedPreferencesD.getInt("MAP_MODE", b.AUTO.k())) : b.AUTO;
    }

    public final void g(Context context) {
        Intrinsics.j(context, "context");
        l(context);
        if (f() == b.AUTO) {
            o(0L);
        }
    }

    public final boolean h() {
        int i7 = c.f47812a[f().ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        if (i7 == 3) {
            return i();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean j() {
        SharedPreferences sharedPreferencesD = d(c());
        if (sharedPreferencesD != null) {
            return sharedPreferencesD.getBoolean("MAP_MODE_VISIBLE", true);
        }
        return true;
    }

    public final void k(a aVar) {
        if (aVar != null) {
            f47811i.add(aVar);
        }
    }

    public final void l(Context context) {
        Intrinsics.j(context, "<set-?>");
        f47804b = context;
    }

    public final void m(boolean z6) {
        f47805c = z6;
    }

    public final void n(b mode) {
        Intrinsics.j(mode, "mode");
        L.d("SunriseSunsetUtil", "setThemeMode() mode:" + mode.k());
        SharedPreferences sharedPreferencesD = d(c());
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putInt("MAP_MODE", mode.k()).apply();
        }
        int i7 = c.f47812a[mode.ordinal()];
        if (i7 == 1 || i7 == 2) {
            p();
        } else if (i7 == 3) {
            o(0L);
        }
        l.d(s1.f53158b, d1.c(), null, new d(mode, null), 2, null);
    }

    public final void o(long j7) {
        p();
        if (f47809g == null) {
            f47809g = new Timer();
        }
        if (f47810h == null) {
            f47810h = new e();
        }
        Timer timer = f47809g;
        Intrinsics.g(timer);
        timer.schedule(f47810h, j7, 60000L);
    }

    public final void q(a aVar) {
        TypeIntrinsics.a(f47811i).remove(aVar);
    }
}
