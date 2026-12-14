package z2;

import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.ProductHttp;
import net.easyconn.carman.common.httpapi.model.GoogleOrder;
import net.easyconn.carman.common.httpapi.request.ProductRequest;
import net.easyconn.carman.common.httpapi.response.ProductResponse;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n {

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GoogleOrder f60878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f60879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f60880d;

        a(boolean z6, GoogleOrder googleOrder, b bVar, int i7) {
            this.f60877a = z6;
            this.f60878b = googleOrder;
            this.f60879c = bVar;
            this.f60880d = i7;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProductResponse productResponse, String str) {
            L.cd("OrderPresenter", "createPayOrder success");
            if (!this.f60877a) {
                n.d(this.f60878b, productResponse.getCarbit_order_no());
            }
            b bVar = this.f60879c;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.cd("OrderPresenter", "createPayOrder failed, retry count is: " + this.f60880d);
            int i7 = this.f60880d;
            if (i7 > 0) {
                n.b(i7 - 1, this.f60878b, null, this.f60877a);
            }
            b bVar = this.f60879c;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public interface c {
    }

    public static void b(int i7, GoogleOrder googleOrder, b bVar, boolean z6) {
        ProductHttp productHttp = new ProductHttp();
        ProductRequest productRequest = new ProductRequest();
        if (z6) {
            productHttp.setRequestUrl("twin-space");
            productRequest.setAction_name("android_create_order");
        } else {
            productRequest.setAction_name("create_order");
        }
        productRequest.setData(googleOrder);
        productHttp.setBody(productRequest);
        productHttp.setOnJsonHttpResponseListener(new a(z6, googleOrder, bVar, i7));
        productHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(GoogleOrder googleOrder, String str) {
        ProductHttp productHttp = new ProductHttp();
        ProductRequest productRequest = new ProductRequest();
        productRequest.setAction_name("android_verify_order");
        googleOrder.setOrder_no(str);
        productRequest.setData(googleOrder);
        productHttp.setBody(productRequest);
        productHttp.post();
    }

    public static void c(c cVar) {
    }
}
