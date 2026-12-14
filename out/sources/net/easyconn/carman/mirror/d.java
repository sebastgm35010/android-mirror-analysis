package net.easyconn.carman.mirror;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.KeyboardStatus;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.USBConnectView;
import net.easyconn.carman.view.WLanConnectView;

/* JADX INFO: loaded from: classes7.dex */
public class d extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioButton f55858b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private RadioButton f55859f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ViewPager2 f55860g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private List f55861h0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.iv_back) {
                net.easyconn.carman.common.base.mirror.h.f().v();
            }
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i7) {
            if (d.this.f55861h0 != null && i7 < d.this.f55861h0.size()) {
                KeyEvent.Callback callback = (View) d.this.f55861h0.get(i7);
                if (callback instanceof InterfaceC0289d) {
                    ((InterfaceC0289d) callback).h();
                }
            }
        }
    }

    private static class c extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f55864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f55865c;

        public c(Context context, List list) {
            this.f55864b = context;
            this.f55865c = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(e eVar, int i7) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e onCreateViewHolder(ViewGroup viewGroup, int i7) {
            return new e((View) this.f55865c.get(i7));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f55865c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i7) {
            return i7;
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.mirror.d$d, reason: collision with other inner class name */
    public interface InterfaceC0289d {
        void h();
    }

    private static class e extends RecyclerView.ViewHolder {
        public e(View view) {
            super(view);
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
    }

    private void A(View view) {
        this.f55858b = (RadioButton) view.findViewById(R.id.rb_usb);
        this.f55859f0 = (RadioButton) view.findViewById(R.id.rb_wlan);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.vp_connect);
        this.f55860g0 = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.f55861h0 = new ArrayList();
        int iB = Config.isSdk() ? m2.e.h().B(-1) : net.easyconn.carman.sdk_communication.b0.U();
        L.d(TAG(), "conntectType is: " + iB);
        if (net.easyconn.carman.sdk_communication.b0.Z0(iB) && D(iB)) {
            this.f55858b.setVisibility(0);
            this.f55859f0.setVisibility(0);
            this.f55861h0.add(new USBConnectView(getContext()));
            this.f55861h0.add(new WLanConnectView(getContext()));
        } else if (net.easyconn.carman.sdk_communication.b0.Z0(iB)) {
            this.f55858b.setVisibility(0);
            this.f55859f0.setVisibility(8);
            this.f55861h0.add(new USBConnectView(getContext()));
        } else if (D(iB)) {
            this.f55858b.setVisibility(8);
            this.f55859f0.setVisibility(0);
            this.f55861h0.add(new WLanConnectView(getContext()));
        } else {
            L.e(TAG(), "config errror");
        }
        this.f55860g0.setAdapter(new c(getContext(), this.f55861h0));
        if (this.f55858b.getVisibility() == 0) {
            this.f55858b.setChecked(true);
        } else {
            this.f55859f0.setChecked(true);
            this.f55859f0.setCompoundDrawablesRelative(null, null, null, null);
        }
        KeyboardStatus.hideKeyboard(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(CompoundButton compoundButton, boolean z6) {
        if (compoundButton.getId() == R.id.rb_usb && z6) {
            this.f55860g0.setCurrentItem(0, false);
        } else if (compoundButton.getId() == R.id.rb_wlan && z6) {
            this.f55860g0.setCurrentItem(1, false);
        }
    }

    private boolean D(int i7) {
        return net.easyconn.carman.sdk_communication.b0.b1(i7) || net.easyconn.carman.sdk_communication.b0.c1(i7) || net.easyconn.carman.sdk_communication.b0.W0();
    }

    private void z() {
        new a();
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.mirror.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                this.f55851a.B(compoundButton, z6);
            }
        };
        this.f55858b.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f55859f0.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f55860g0.registerOnPageChangeCallback(new b());
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "ConnectLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_connect;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        A(view);
        z();
    }
}
