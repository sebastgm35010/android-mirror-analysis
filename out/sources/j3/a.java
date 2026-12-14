package j3;

import com.google.android.libraries.navigation.internal.zi.q;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0226a f48421e = new C0226a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f48422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f48423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0 f48424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f48425d;

    /* JADX INFO: renamed from: j3.a$a, reason: collision with other inner class name */
    public static final class C0226a {
        public /* synthetic */ C0226a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0226a() {
        }
    }

    public a(Function2 function2, Function1 function1, Function0 function0, Function1 onSuccess) {
        Intrinsics.j(onSuccess, "onSuccess");
        this.f48422a = function2;
        this.f48423b = function1;
        this.f48424c = function0;
        this.f48425d = onSuccess;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable t6) {
        Intrinsics.j(call, "call");
        Intrinsics.j(t6, "t");
        String message = t6.getMessage();
        if (message != null) {
            L.e("ApiCallback", message);
        }
        Function1 function1 = this.f48423b;
        if (function1 == null) {
            return;
        }
        function1.invoke(t6);
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.j(call, "call");
        Intrinsics.j(response, "response");
        q.a(response.body());
        okhttp3.Response responseRaw = response.raw();
        String strMessage = responseRaw.message();
        L.e("ApiCallback", strMessage);
        Function2 function2 = this.f48422a;
        if (function2 == null) {
            return;
        }
        function2.invoke(Integer.valueOf(responseRaw.code()), strMessage);
    }

    public /* synthetic */ a(Function2 function2, Function1 function1, Function0 function0, Function1 function3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : function2, (i7 & 2) != 0 ? null : function1, (i7 & 4) != 0 ? null : function0, function3);
    }
}
