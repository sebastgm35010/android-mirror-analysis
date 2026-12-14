package z2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import l2.e0;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class h implements PurchasesUpdatedListener, ProductDetailsResponseListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile h f60861f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BillingClient f60862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f60863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f60864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f60865d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f60866e;

    class a implements BillingClientStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f60867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f60868b;

        a(Runnable runnable, Runnable runnable2) {
            this.f60867a = runnable;
            this.f60868b = runnable2;
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            L.w("BillingClientApi", "onBillingServiceDisconnected");
            h.this.f60863b = false;
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(BillingResult billingResult) {
            h.this.f60863b = billingResult.getResponseCode() == 0;
            if (h.this.f60863b) {
                L.d("BillingClientApi", "onBillingSetupFinished success");
                Runnable runnable = this.f60867a;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            L.d("BillingClientApi", "onBillingSetupFinished fail:" + billingResult.getResponseCode() + ", reason:" + billingResult.getDebugMessage());
            Runnable runnable2 = this.f60868b;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    class b implements AcknowledgePurchaseResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Purchase f60870a;

        b(Purchase purchase) {
            this.f60870a = purchase;
        }

        @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
        public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            if (responseCode == 0) {
                L.d("BillingClientApi", "acknowledgePurchase success");
                t.m(this.f60870a, true);
                return;
            }
            L.e("BillingClientApi", "acknowledgePurchase fail:" + responseCode + ", reason" + debugMessage);
        }
    }

    public interface c {
        void a(boolean z6);

        void b(boolean z6);

        void c(boolean z6);
    }

    private h() {
    }

    private void h(final ProductDetails productDetails) {
        j(x.a(), new Runnable() { // from class: z2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f60852b.p(productDetails);
            }
        }, new Runnable() { // from class: z2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f60854b.q();
            }
        });
    }

    public static h k() {
        if (f60861f == null) {
            synchronized (h.class) {
                try {
                    if (f60861f == null) {
                        f60861f = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f60861f;
    }

    private String l() {
        return SpUtil.getString(x.a(), HttpConstants.USER_ID, null);
    }

    private void m(Purchase purchase) {
        if (this.f60862a == null) {
            return;
        }
        L.d("BillingClientApi", "handlePurchase:" + purchase);
        if (purchase.getPurchaseState() != 1 || purchase.isAcknowledged()) {
            return;
        }
        n(purchase);
    }

    private void n(Purchase purchase) {
        if (this.f60862a == null) {
            return;
        }
        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
        if (accountIdentifiers != null) {
            if (!TextUtils.equals(accountIdentifiers.getObfuscatedAccountId(), l())) {
                L.w("BillingClientApi", "pay on other device, skip this order");
                return;
            }
            L.d("BillingClientApi", "pay on this device");
        }
        this.f60862a.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build(), new b(purchase));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Activity activity) {
        ((BaseActivity) activity).z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(ProductDetails productDetails) {
        if (this.f60862a == null) {
            return;
        }
        final Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            L.e("BillingClientApi", "current activity is null");
            return;
        }
        if (TextUtils.isEmpty(Accounts.getToken(activityO))) {
            L.e("BillingClientApi", "app not login");
            return;
        }
        if (activityO instanceof BaseActivity) {
            activityO.runOnUiThread(new Runnable() { // from class: z2.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.o(activityO);
                }
            });
        }
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        String offerToken = (subscriptionOfferDetails == null || subscriptionOfferDetails.isEmpty()) ? "" : subscriptionOfferDetails.get(0).getOfferToken();
        L.d("BillingClientApi", "offerToken: " + offerToken);
        ArrayList arrayList = new ArrayList();
        arrayList.add(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails).setOfferToken(offerToken).build());
        BillingFlowParams.Builder productDetailsParamsList = BillingFlowParams.newBuilder().setObfuscatedAccountId(l()).setProductDetailsParamsList(arrayList);
        HashMap map = new HashMap();
        map.put("product", productDetails.getProductId());
        if (TextUtils.isEmpty(this.f60866e)) {
            map.put("type", "pay");
        } else {
            L.d("BillingClientApi", "upgrade purchase, old token is: " + this.f60866e);
            productDetailsParamsList.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(this.f60866e).setSubscriptionReplacementMode(2).build());
            this.f60866e = null;
            map.put("type", "upgrade");
        }
        i1.onAction(NewMotion.PAY.value, map);
        int responseCode = this.f60862a.launchBillingFlow(activityO, productDetailsParamsList.build()).getResponseCode();
        if (responseCode == 0) {
            L.d("BillingClientApi", "launchBillingFlow success");
            this.f60865d = true;
            c cVar = this.f60864c;
            if (cVar != null) {
                cVar.b(true);
                return;
            }
            return;
        }
        L.w("BillingClientApi", "launchBillingFlow failed:" + responseCode);
        c cVar2 = this.f60864c;
        if (cVar2 != null) {
            cVar2.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        c cVar = this.f60864c;
        if (cVar != null) {
            cVar.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(String str, String str2, QueryProductDetailsParams queryProductDetailsParams) {
        if (this.f60862a == null) {
            L.e("BillingClientApi", "billingClient is null");
            return;
        }
        L.d("BillingClientApi", "queryProductDetailsAsync: " + str);
        this.f60866e = str2;
        this.f60862a.queryProductDetailsAsync(queryProductDetailsParams, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        c cVar = this.f60864c;
        if (cVar != null) {
            cVar.c(false);
        }
    }

    public void i(Context context, Runnable runnable) {
        j(context, runnable, null);
    }

    public void j(Context context, Runnable runnable, Runnable runnable2) {
        if (this.f60862a == null) {
            this.f60862a = BillingClient.newBuilder(context).setListener(this).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
        }
        if (!this.f60863b) {
            this.f60862a.startConnection(new a(runnable, runnable2));
            return;
        }
        L.d("BillingClientApi", "BillingService is connected");
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
        boolean z6 = false;
        if (billingResult.getResponseCode() != 0 || productDetailsList.isEmpty()) {
            L.w("BillingClientApi", "onProductDetailsResponse error:" + billingResult.getResponseCode() + ", reason:" + billingResult.getDebugMessage());
        } else {
            L.d("BillingClientApi", "onProductDetailsResponse: " + productDetailsList.size());
            boolean zIsEmpty = productDetailsList.isEmpty() ^ true;
            if (zIsEmpty) {
                h(productDetailsList.get(0));
            }
            z6 = zIsEmpty;
        }
        c cVar = this.f60864c;
        if (cVar != null) {
            cVar.c(z6);
        }
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List list) {
        L.d("BillingClientApi", "onPurchasesUpdated, mLaunchBillingFlow is: " + this.f60865d);
        boolean z6 = false;
        this.f60865d = false;
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).B();
        }
        int responseCode = billingResult.getResponseCode();
        if (responseCode == 0 && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m((Purchase) it.next());
            }
            e0.d("PURCHASE_SUCCESS");
            z6 = true;
        } else if (responseCode == 1) {
            L.d("BillingClientApi", "user cancelling the purchase flow");
            t.B(R.string.toast_cancel_pay);
            e0.d("PURCHASE_CANCEL");
        } else {
            L.w("BillingClientApi", "onPurchasesUpdated error:" + responseCode);
            e0.d("PURCHASE_FAILED");
        }
        c cVar = this.f60864c;
        if (cVar != null) {
            cVar.a(z6);
        }
    }

    public void t(Context context, final String str, final String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId(str).setProductType("subs").build());
        final QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayList).build();
        j(context, new Runnable() { // from class: z2.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f60855b.r(str, str2, queryProductDetailsParamsBuild);
            }
        }, new Runnable() { // from class: z2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f60859b.s();
            }
        });
    }

    public void u(c cVar) {
        this.f60864c = cVar;
    }
}
