package z2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.SpecialTrialHttp;
import net.easyconn.carman.common.httpapi.model.GoogleOrder;
import net.easyconn.carman.common.httpapi.request.SpecialTrialRequest;
import net.easyconn.carman.common.httpapi.response.SpecialTrialResponse;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t {

    class a implements n.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Purchase f60882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f60883b;

        /* JADX INFO: renamed from: z2.t$a$a, reason: collision with other inner class name */
        class C0384a implements y3.b.InterfaceC0381b {
            C0384a() {
            }

            @Override // y3.b.InterfaceC0381b
            public void a() {
                t.n();
                t.y();
            }

            @Override // y3.b.InterfaceC0381b
            public void b(List list) {
                t.n();
                EventBus.getDefault().post("event_pay_success");
                t.z();
            }
        }

        a(Purchase purchase, boolean z6) {
            this.f60882a = purchase;
            this.f60883b = z6;
        }

        @Override // z2.n.b
        public void a() {
            L.d("PayUtils", "onCreateOrderSuccess");
            t.w(this.f60882a.getSignature());
            if (this.f60883b) {
                y3.b.k(new C0384a());
            }
        }

        @Override // z2.n.b
        public void b() {
            L.w("PayUtils", "onCreateOrderFailed");
            if (this.f60883b) {
                t.k(this.f60882a.getSignature(), this.f60882a.getOriginalJson());
                t.n();
                t.y();
            }
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f60885a;

        b(Context context) {
            this.f60885a = context;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SpecialTrialResponse specialTrialResponse, String str) {
            t.A(this.f60885a, specialTrialResponse.getCan_trial() == 1);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            t.A(this.f60885a, false);
        }
    }

    public static void B(final int i7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.o
            @Override // java.lang.Runnable
            public final void run() {
                v.e(i7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(String str, String str2) {
        p().edit().putString(str, str2).commit();
    }

    public static void l() {
        Map<String, ?> all = p().getAll();
        L.d("PayUtils", "local failed order info is: " + all);
        if (all == null || all.isEmpty()) {
            return;
        }
        try {
            for (String str : all.keySet()) {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    m(new Purchase((String) obj, str), false);
                }
            }
        } catch (Exception e7) {
            L.e("PayUtils", e7);
        }
    }

    public static void m(Purchase purchase, boolean z6) {
        if (purchase == null) {
            return;
        }
        boolean z7 = true;
        if (purchase.getPurchaseState() != 1) {
            L.w("PayUtils", "purchase is not PURCHASED");
            return;
        }
        List<String> products = purchase.getProducts();
        if (products.isEmpty()) {
            L.e("PayUtils", "purchase.getProducts().isEmpty()");
            return;
        }
        String str = products.get(0);
        if (z6) {
            x();
        }
        L.d("PayUtils", "createPayOrder explicit is: " + z6);
        GoogleOrder googleOrder = new GoogleOrder();
        googleOrder.setOrder_id(purchase.getOrderId());
        googleOrder.setPackage_name(purchase.getPackageName());
        googleOrder.setProduct_id(str);
        googleOrder.setPurchase_time(purchase.getPurchaseTime());
        googleOrder.setPurchase_state(purchase.getPurchaseState());
        googleOrder.setPurchase_token(purchase.getPurchaseToken());
        googleOrder.setDevice_id(o());
        int i7 = z6 ? 3 : 0;
        if (!TextUtils.equals(str, "twinspace_quarter") && !TextUtils.equals(str, "twinspace_month")) {
            z7 = false;
        }
        n.b(i7, googleOrder, new a(purchase, z6), z7);
    }

    public static void n() {
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.p
            @Override // java.lang.Runnable
            public final void run() {
                y.b();
            }
        });
    }

    public static String o() {
        return SpUtil.getChannel(x.a()) + FileUtils.FILE_EXTENSION_SEPARATOR + net.easyconn.carman.sdk_communication.h.p();
    }

    private static SharedPreferences p() {
        return x.a().getSharedPreferences("google_pay_order", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s() {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        if (mirrorStandardNoTitleDialog != null) {
            mirrorStandardNoTitleDialog.setContent(R.string.pay_failed);
            mirrorStandardNoTitleDialog.setCenterEnterText(R.string.dialog_sure);
            mirrorStandardNoTitleDialog.setCanceledOnTouchOutside(false);
            mirrorStandardNoTitleDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t() {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        if (mirrorStandardNoTitleDialog != null) {
            mirrorStandardNoTitleDialog.setContent(R.string.pay_success);
            mirrorStandardNoTitleDialog.setCenterEnterText(R.string.dialog_sure);
            mirrorStandardNoTitleDialog.setCanceledOnTouchOutside(false);
            mirrorStandardNoTitleDialog.show();
        }
    }

    public static void v(Context context) {
        x();
        SpecialTrialHttp specialTrialHttp = new SpecialTrialHttp();
        SpecialTrialRequest specialTrialRequest = new SpecialTrialRequest();
        specialTrialRequest.setAction_name("special_trial");
        specialTrialHttp.setBody(specialTrialRequest);
        specialTrialHttp.setOnJsonHttpResponseListener(new b(context));
        specialTrialHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(String str) {
        p().edit().remove(str).commit();
    }

    public static void x() {
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.r
            @Override // java.lang.Runnable
            public final void run() {
                y.e(null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y() {
        i1.onAction(NewMotion.PAY_RESULT.value, "fail");
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.q
            @Override // java.lang.Runnable
            public final void run() {
                t.s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z() {
        i1.onAction(NewMotion.PAY_RESULT.value, "success");
        net.easyconn.carman.j.p(new Runnable() { // from class: z2.s
            @Override // java.lang.Runnable
            public final void run() {
                t.t();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A(Context context, boolean z6) {
    }
}
