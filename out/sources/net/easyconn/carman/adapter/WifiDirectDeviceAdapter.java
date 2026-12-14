package net.easyconn.carman.adapter;

import android.app.Application;
import android.net.wifi.p2p.WifiP2pDevice;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import net.easyconn.carman.common.base.n2;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.j;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class WifiDirectDeviceAdapter extends RecyclerView.Adapter<BaseHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f53840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f53841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f53842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53843e;

    protected static class BaseHolder extends RecyclerView.ViewHolder {
        public BaseHolder(View view) {
            super(view);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewType {
    }

    private class a extends BaseHolder {

        /* JADX INFO: renamed from: net.easyconn.carman.adapter.WifiDirectDeviceAdapter$a$a, reason: collision with other inner class name */
        class C0271a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WifiDirectDeviceAdapter f53845b;

            C0271a(WifiDirectDeviceAdapter wifiDirectDeviceAdapter) {
                this.f53845b = wifiDirectDeviceAdapter;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (WifiDirectDeviceAdapter.this.f53841c != null) {
                    WifiDirectDeviceAdapter.this.f53841c.e();
                }
            }
        }

        public a(View view) {
            super(view);
            view.findViewById(R.id.tv_search_fail_to_help).setOnClickListener(new C0271a(WifiDirectDeviceAdapter.this));
        }
    }

    public static class b {
    }

    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f53847a;
    }

    public static class d extends b {
    }

    private static class e extends BaseHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final TextView f53848f0;

        public e(View view) {
            super(view);
            this.f53848f0 = (TextView) view.findViewById(R.id.tv_hint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(c cVar) {
            if (TextUtils.isEmpty(cVar.f53847a)) {
                this.f53848f0.setVisibility(8);
            } else {
                this.f53848f0.setVisibility(0);
                this.f53848f0.setText(cVar.f53847a);
            }
        }
    }

    private class f extends BaseHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final View f53849f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ImageView f53850g0;

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WifiDirectDeviceAdapter f53852b;

            a(WifiDirectDeviceAdapter wifiDirectDeviceAdapter) {
                this.f53852b = wifiDirectDeviceAdapter;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (WifiDirectDeviceAdapter.this.f53841c != null) {
                    WifiDirectDeviceAdapter.this.f53841c.f();
                }
            }
        }

        public f(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.iv_refresh);
            this.f53849f0 = viewFindViewById;
            this.f53850g0 = (ImageView) view.findViewById(R.id.pb_scan);
            viewFindViewById.setOnClickListener(new a(WifiDirectDeviceAdapter.this));
            b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            L.d("WifiDirectDeviceAdapter", "setLoadingState: " + WifiDirectDeviceAdapter.this.f53843e);
            if (!WifiDirectDeviceAdapter.this.f53843e) {
                this.f53850g0.clearAnimation();
                this.f53850g0.setVisibility(4);
                this.f53849f0.setVisibility(0);
            } else {
                this.f53849f0.setVisibility(4);
                this.f53850g0.setVisibility(0);
                this.f53850g0.setAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), net.easyconn.carman.common.R.anim.wlan_loading));
            }
        }
    }

    class g extends BaseHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final TextView f53854f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final TextView f53855g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final LinearLayout f53856h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final View f53857i0;

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WifiDirectDeviceAdapter f53859b;

            a(WifiDirectDeviceAdapter wifiDirectDeviceAdapter) {
                this.f53859b = wifiDirectDeviceAdapter;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                int adapterPosition = g.this.getAdapterPosition();
                if (adapterPosition == -1 || WifiDirectDeviceAdapter.this.f53841c == null) {
                    return;
                }
                WifiDirectDeviceAdapter.this.f53841c.onItemClick(adapterPosition - 3);
            }
        }

        g(View view) {
            super(view);
            this.f53854f0 = (TextView) view.findViewById(R.id.tv_device_name);
            this.f53855g0 = (TextView) view.findViewById(R.id.tv_status);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.cls_root);
            this.f53856h0 = linearLayout;
            this.f53857i0 = view.findViewById(R.id.v_divider);
            linearLayout.setOnClickListener(new a(WifiDirectDeviceAdapter.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i7) {
            n2 n2Var = (n2) WifiDirectDeviceAdapter.this.f53840b.get(i7);
            this.f53854f0.setText(n2Var.b());
            this.f53854f0.setTextAlignment(5);
            WifiP2pDevice wifiP2pDeviceD = n2Var.d();
            if (wifiP2pDeviceD == null || wifiP2pDeviceD.status != 0) {
                this.f53855g0.setVisibility(8);
            } else {
                this.f53855g0.setVisibility(0);
            }
            this.f53854f0.setTextColor(x.a().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
            this.f53855g0.setTextColor(x.a().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
            if (i7 == 0) {
                if (WifiDirectDeviceAdapter.this.f53840b.size() == 1) {
                    this.f53856h0.setBackgroundResource(R.drawable.selector_wifi_connect_card_total);
                    this.f53857i0.setVisibility(8);
                    return;
                } else {
                    this.f53856h0.setBackgroundResource(R.drawable.selector_wifi_connect_card_top);
                    this.f53857i0.setVisibility(0);
                    return;
                }
            }
            if (i7 == WifiDirectDeviceAdapter.this.f53840b.size() - 1) {
                this.f53856h0.setBackgroundResource(R.drawable.selector_wifi_connect_card_bottom);
                this.f53857i0.setVisibility(8);
            } else {
                this.f53856h0.setBackgroundResource(R.drawable.selector_wifi_connect_card);
                this.f53857i0.setVisibility(0);
            }
        }
    }

    public interface h {
        void a();

        void e();

        void f();

        void onItemClick(int i7);
    }

    private class i extends BaseHolder {

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WifiDirectDeviceAdapter f53862b;

            a(WifiDirectDeviceAdapter wifiDirectDeviceAdapter) {
                this.f53862b = wifiDirectDeviceAdapter;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (WifiDirectDeviceAdapter.this.f53841c != null) {
                    WifiDirectDeviceAdapter.this.f53841c.a();
                }
            }
        }

        public i(View view) {
            super(view);
            view.findViewById(R.id.tv_scan).setOnClickListener(new a(WifiDirectDeviceAdapter.this));
        }
    }

    public WifiDirectDeviceAdapter(List list) {
        this.f53840b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) {
        if (this.f53840b.isEmpty() && System.currentTimeMillis() - this.f53842d < 500) {
            L.d("WifiDirectDeviceAdapter", "skip notifyError when just start");
            return;
        }
        L.d("WifiDirectDeviceAdapter", "notifyError = " + str);
        c cVar = new c();
        cVar.f53847a = str;
        notifyItemChanged(2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        if (this.f53840b.size() > 0) {
            int itemCount = getItemCount();
            int size = this.f53840b.size();
            this.f53840b.clear();
            notifyItemRangeRemoved(3, size);
            notifyItemRangeChanged(3, itemCount);
        }
        Object dVar = new d();
        this.f53843e = false;
        notifyItemChanged(1, dVar);
        c cVar = new c();
        cVar.f53847a = str;
        notifyItemChanged(2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z6) {
        Object dVar = new d();
        this.f53843e = z6;
        notifyItemChanged(1, dVar);
        Application applicationA = x.a();
        if (z6) {
            this.f53842d = System.currentTimeMillis();
            c cVar = new c();
            if (this.f53840b.isEmpty()) {
                cVar.f53847a = applicationA.getString(net.easyconn.carman.common.R.string.wifi_direct_scanning);
            } else {
                cVar.f53847a = "";
            }
            notifyItemChanged(2, cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return b0.b1(Config.isSdk() ? m2.e.h().B(-1) : b0.U()) ? this.f53840b.size() + 4 : this.f53840b.size() + 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            return 2;
        }
        return i7 == this.f53840b.size() + 3 ? 4 : 3;
    }

    public void j(final String str) {
        j.p(new Runnable() { // from class: net.easyconn.carman.adapter.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f53877b.g(str);
            }
        });
    }

    public void k(final String str) {
        L.d("WifiDirectDeviceAdapter", "notifyErrorAndStopLoading = " + str);
        j.p(new Runnable() { // from class: net.easyconn.carman.adapter.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f53873b.h(str);
            }
        });
    }

    public void l(final boolean z6) {
        L.d("WifiDirectDeviceAdapter", "notifyLoadingState isLoading = " + z6);
        j.p(new Runnable() { // from class: net.easyconn.carman.adapter.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f53875b.i(z6);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseHolder baseHolder, int i7) {
        if (!(baseHolder instanceof g) || i7 < 3) {
            return;
        }
        ((g) baseHolder).b(i7 - 3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseHolder baseHolder, int i7, List list) {
        Object obj = list.size() > 0 ? list.get(0) : null;
        if (baseHolder instanceof f) {
            ((f) baseHolder).b();
            return;
        }
        if ((obj instanceof c) && (baseHolder instanceof e)) {
            ((e) baseHolder).b((c) obj);
        } else if ("change_device".equals(obj) && (baseHolder instanceof g)) {
            ((g) baseHolder).b(i7 - 3);
        } else {
            super.onBindViewHolder(baseHolder, i7, list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public BaseHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        if (i7 == 0) {
            return new i(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wifi_scan_view, viewGroup, false));
        }
        if (i7 == 1) {
            return new f(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wifi_loading_view, viewGroup, false));
        }
        if (i7 != 2) {
            return i7 != 3 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wifi_bottom_view, viewGroup, false)) : new g(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wifi_direct_device, viewGroup, false));
        }
        return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wifi_error_view, viewGroup, false));
    }

    public void p(h hVar) {
        this.f53841c = hVar;
    }
}
