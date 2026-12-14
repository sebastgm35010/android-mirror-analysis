package v4;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.ProductHttp;
import net.easyconn.carman.common.httpapi.request.ProductRequest;
import net.easyconn.carman.common.httpapi.response.Product;
import net.easyconn.carman.common.httpapi.response.ProductResponse;
import net.easyconn.carman.common.httpapi.response.VipBean;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import z2.t;

/* JADX INFO: loaded from: classes8.dex */
public class m extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f60707b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f60708f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f60709g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f60710h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ViewGroup f60711i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ViewGroup f60712j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f60713k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f60714l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f60715m0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (m.this.f60707b == null) {
                L.e(m.this.TAG(), "mProductId is null");
                return;
            }
            if (m.this.getContext() instanceof Activity) {
                L.d(m.this.TAG(), "pay on phone");
            } else {
                v.e(R.string.please_operation_phone);
            }
            m.this.N();
            if (m.this.f60711i0.getVisibility() == 0) {
                i1.onAction(NewMotion.MAPBOX_TRIAL_BUTTON.value, "");
            }
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {
        b() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProductResponse productResponse, String str) {
            List<Product> product_list = productResponse.getProduct_list();
            if (product_list == null || product_list.isEmpty()) {
                L.d(m.this.TAG(), "product list is null");
                return;
            }
            for (Product product : product_list) {
                if (TextUtils.equals(product.getProduct_id(), m.this.f60707b)) {
                    m.this.O(product);
                    return;
                }
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            t.n();
            v.e(R.string.load_failure_please_check_network);
        }
    }

    class c implements y3.b.InterfaceC0381b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Product f60718a;

        c(Product product) {
            this.f60718a = product;
        }

        @Override // y3.b.InterfaceC0381b
        public void a() {
            t.n();
        }

        @Override // y3.b.InterfaceC0381b
        public void b(List list) {
            t.n();
            if (list != null && !list.isEmpty()) {
                boolean zEquals = TextUtils.equals(m.this.f60707b, "spotify_monthly");
                Iterator it = list.iterator();
                boolean zCanTrial = false;
                while (it.hasNext()) {
                    VipBean vipBean = (VipBean) it.next();
                    if (TextUtils.equals(vipBean.getProduct(), "mapbox") && !zEquals) {
                        zCanTrial = vipBean.canTrial();
                    } else if (TextUtils.equals(vipBean.getProduct(), PalaceGridItemSpotify.KEY_SPOTIFY) && zEquals) {
                        zCanTrial = vipBean.canTrial();
                    }
                }
                if (zCanTrial) {
                    m.this.f60711i0.setVisibility(0);
                    m.this.f60712j0.setVisibility(8);
                    m.this.f60713k0.setText(m.this.getContext().getString(R.string.trial_info_text, Integer.valueOf(this.f60718a.getTrial_days())));
                    m.this.f60714l0.setText(m.this.getContext().getString(R.string.trial_content_text, this.f60718a.getProduct_price()));
                    m.this.f60715m0.setText(R.string.trial_button_text);
                    if (TextUtils.equals(m.this.f60707b, "mapbox_monthly")) {
                        i1.onAction(NewMotion.MAPBOX_TRIAL_PAGE.value, "");
                        return;
                    }
                    return;
                }
            }
            m.this.f60711i0.setVisibility(8);
            m.this.f60712j0.setVisibility(0);
            if (TextUtils.isEmpty(this.f60718a.getProduct_original_price())) {
                m.this.f60709g0.setVisibility(8);
            } else {
                m.this.f60709g0.setText(this.f60718a.getProduct_original_price());
                m.this.f60709g0.setVisibility(0);
            }
            m.this.f60708f0.setText(m.this.getContext().getString(R.string.price_month_label, this.f60718a.getProduct_price()));
            if (TextUtils.isEmpty(this.f60718a.getProduct_discount())) {
                m.this.f60710h0.setVisibility(8);
            } else {
                m.this.f60710h0.setText(this.f60718a.getProduct_discount() + " off");
                m.this.f60710h0.setVisibility(0);
            }
            m.this.f60715m0.setText(R.string.member_center_join);
        }
    }

    private void K(ViewGroup viewGroup, boolean z6) {
        int i7;
        if (b0.f0()) {
            i7 = R.array.buy_mapbox_info;
        } else {
            i7 = z6 ? R.array.buy_spotify_info : R.array.buy_mapbox_spotify_info;
        }
        String[] stringArray = getContext().getResources().getStringArray(i7);
        int i8 = 0;
        while (i8 < stringArray.length) {
            ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(getContext()).inflate(net.easyconn.carman.system.R.layout.item_product_rights, viewGroup, false);
            ImageView imageView = (ImageView) viewGroup2.findViewById(net.easyconn.carman.system.R.id.iv_item_icon);
            ((TextView) viewGroup2.findViewById(net.easyconn.carman.system.R.id.tv_item_text)).setText(stringArray[i8]);
            viewGroup2.findViewById(net.easyconn.carman.system.R.id.view_top).setVisibility(i8 == 0 ? 8 : 0);
            imageView.setImageResource((b0.f0() || z6 || i8 != stringArray.length + (-1)) ? net.easyconn.carman.theme.dark.R.drawable.theme_ivi_toll_ic_selected : net.easyconn.carman.theme.dark.R.drawable.theme_ivi_toll_ic_green_selected);
            viewGroup.addView(viewGroup2);
            i8++;
        }
    }

    public static Bundle L(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    private void M() {
        t.x();
        ProductRequest productRequest = new ProductRequest();
        productRequest.setAction_name("product_list");
        ProductHttp productHttp = new ProductHttp();
        productHttp.setBody(productRequest);
        productHttp.setOnJsonHttpResponseListener(new b());
        productHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(Product product) {
        y3.b.k(new c(product));
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "PayLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return (!(getContext() instanceof Activity) && OrientationManager.get().isMirrorLand()) ? net.easyconn.carman.system.R.layout.layer_pay_land : net.easyconn.carman.system.R.layout.layer_pay;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (getArguments() != null) {
            this.f60707b = getArguments().getString("id");
        }
        boolean zEquals = TextUtils.equals(this.f60707b, "spotify_monthly");
        OutlineProvider.clipRoundRect(view.findViewById(net.easyconn.carman.system.R.id.cl_bottom_card), net.easyconn.carman.theme.dark.R.dimen.r_2);
        K((ViewGroup) view.findViewById(net.easyconn.carman.system.R.id.buy_item_layout), zEquals);
        ImageView imageView = (ImageView) view.findViewById(net.easyconn.carman.system.R.id.iv_buy_icon);
        if (b0.f0()) {
            imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_toc_img_member_mapbox02);
        } else if (zEquals) {
            imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_toc_img_member_spotify);
        } else {
            imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_toc_img_member_mapbox);
        }
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_buy);
        this.f60715m0 = textView;
        textView.setOnClickListener(new a());
        this.f60708f0 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_price);
        this.f60709g0 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_price_before);
        this.f60710h0 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_discount);
        TextView textView2 = this.f60709g0;
        textView2.setPaintFlags(textView2.getPaintFlags() | 16);
        this.f60711i0 = (ViewGroup) view.findViewById(net.easyconn.carman.system.R.id.trial_layout);
        this.f60712j0 = (ViewGroup) view.findViewById(net.easyconn.carman.system.R.id.buy_layout);
        this.f60713k0 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_trial_day);
        this.f60714l0 = (TextView) view.findViewById(net.easyconn.carman.system.R.id.tv_trial_info);
        M();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "event_pay_success")) {
            finish();
        } else if (TextUtils.equals(str, "http_token_error")) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
    }
}
