package z2;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.search.result.SearchAddress;
import java.util.List;
import l2.e0;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.api.Login;
import net.easyconn.carman.common.httpapi.api.LoginOutHttp;
import net.easyconn.carman.common.httpapi.request.LoginRequest;
import net.easyconn.carman.common.httpapi.response.CommonResponse;
import net.easyconn.carman.common.httpapi.response.LoginResponse;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f60872a;

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LoginRequest f60873a;

        /* JADX INFO: renamed from: z2.l$a$a, reason: collision with other inner class name */
        class C0383a implements y3.b.InterfaceC0381b {
            C0383a() {
            }

            @Override // y3.b.InterfaceC0381b
            public void a() {
                l.f();
            }

            @Override // y3.b.InterfaceC0381b
            public void b(List list) {
                l.f();
            }
        }

        a(LoginRequest loginRequest) {
            this.f60873a = loginRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
            v.f(x.a(), R.string.login_failed);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(LoginResponse loginResponse, String str) {
            L.i("LoginPresenter", "success: " + str);
            SpUtil.put(x.a(), "X-TOKEN", loginResponse.getToken());
            SpUtil.put(x.a(), HttpConstants.USER_ID, loginResponse.getUser_id());
            SpUtil.put(x.a(), HttpConstants.SIGN, loginResponse.getSign_in());
            SpUtil.put(x.a(), HttpConstants.ACCOUNT_ID, this.f60873a.getThird_id());
            Accounts.saveUserInfo(loginResponse.getUser_info());
            y3.b.k(new C0383a());
            e0.d("GOOGLE_LOGIN_SUCCESS");
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            y.b();
            EventBus.getDefault().post("http_login_fail");
            l.f60872a = 0;
            L.w("LoginPresenter", th.getMessage());
            net.easyconn.carman.j.p(new Runnable() { // from class: z2.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.a.b();
                }
            });
            e0.d("GOOGLE_LOGIN_FAILED");
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {
        b() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(CommonResponse commonResponse, String str) {
            L.d("LoginPresenter", "logout success");
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.w("LoginPresenter", "logout failed:" + str);
        }
    }

    class c implements OnFailureListener {
        c() {
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            L.e("LoginPresenter", "GoogleSignInClient signOut fail:" + exc.getMessage());
        }
    }

    class d implements OnCompleteListener {
        d() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task task) {
            L.d("LoginPresenter", "GoogleSignInClient signOut success");
        }
    }

    private static GoogleSignInClient d(Activity activity) {
        if (activity == null) {
            return null;
        }
        return GoogleSignIn.getClient(activity, new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build());
    }

    public static String e() {
        return SpUtil.getString(x.a(), HttpConstants.NICK_NAME, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        L.d("LoginPresenter", "handleLoginSuccess: " + f60872a);
        EventBus.getDefault().post("http_login_success_vip_info");
        y.b();
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.j
            @Override // java.lang.Runnable
            public final void run() {
                l.h();
            }
        });
    }

    public static void g(Task task) {
        try {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) task.getResult(ApiException.class);
            if (googleSignInAccount != null) {
                L.d("LoginPresenter", "sign in success:" + googleSignInAccount.getId() + SearchAddress.SEPARATOR + Thread.currentThread().getName());
                LoginRequest loginRequest = new LoginRequest();
                loginRequest.setLogin_type("GOOGLE");
                loginRequest.setThird_id(googleSignInAccount.getId());
                loginRequest.setUnion_id(googleSignInAccount.getId());
                loginRequest.setThird_nick_name(googleSignInAccount.getDisplayName());
                j(loginRequest);
            }
        } catch (ApiException e7) {
            L.w("LoginPresenter", "signInResult:failed code=" + e7.getStatusCode());
            EventBus.getDefault().post("http_login_fail");
            f60872a = 0;
            net.easyconn.carman.j.p(new Runnable() { // from class: z2.i
                @Override // java.lang.Runnable
                public final void run() {
                    l.i();
                }
            });
            e0.d("GOOGLE_LOGIN_FAILED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h() {
        v.f(x.a(), R.string.login_success);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i() {
        v.e(R.string.login_failed);
    }

    private static void j(LoginRequest loginRequest) {
        y.e(x.a());
        Login login = new Login();
        L.d("LoginPresenter", "login send request:" + loginRequest.toString());
        login.setBody(loginRequest);
        login.setOnJsonHttpResponseListener(new a(loginRequest));
        login.post();
    }

    public static void k(Activity activity) {
        Intent signInIntent;
        L.d("LoginPresenter", "loginByGoogle: ");
        GoogleSignInClient googleSignInClientD = d(activity);
        if (googleSignInClientD == null || (signInIntent = googleSignInClientD.getSignInIntent()) == null) {
            return;
        }
        activity.startActivityForResult(signInIntent, 123);
    }

    public static void l(Activity activity) {
        LoginOutHttp loginOutHttp = new LoginOutHttp();
        loginOutHttp.setOnJsonHttpResponseListener(new b());
        loginOutHttp.post();
        GoogleSignInClient googleSignInClientD = d(activity);
        if (googleSignInClientD != null) {
            googleSignInClientD.signOut().addOnCompleteListener(new d()).addOnFailureListener(new c());
        }
    }
}
