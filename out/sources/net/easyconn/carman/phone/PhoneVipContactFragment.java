package net.easyconn.carman.phone;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import e4.g;
import java.util.HashMap;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.phone.adapter.CustomContactAdapter;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.phone.view.DraggableGridViewPager;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class PhoneVipContactFragment extends PhoneBaseFragment implements c4.c, e4.a.InterfaceC0206a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private DraggableGridViewPager f56556g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CustomContactAdapter f56557h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private HashMap f56558i0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private LinearLayout f56560k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f56561l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f56562m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private c4.b f56563n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f56564o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f56565p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f56566q0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f56559j0 = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f56567r0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f56568s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Handler f56569t0 = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            View view;
            if (message.what == 0 && (view = (View) message.obj) != null) {
                view.setPressed(false);
            }
        }
    }

    class b implements DraggableGridViewPager.d {
        b() {
        }

        @Override // net.easyconn.carman.phone.view.DraggableGridViewPager.d
        public void onPageScrollStateChanged(int i7) {
            if (i7 != 2) {
                if (i7 == 0) {
                    if (PhoneVipContactFragment.this.f56567r0) {
                        PhoneVipContactFragment.this.f56556g0.setCurrentItem(PhoneVipContactFragment.this.f56561l0 - 1);
                    }
                    if (PhoneVipContactFragment.this.f56568s0) {
                        PhoneVipContactFragment.this.f56556g0.setCurrentItem(0);
                    }
                    PhoneVipContactFragment.this.f56567r0 = false;
                    PhoneVipContactFragment.this.f56568s0 = false;
                    return;
                }
                return;
            }
            if (PhoneVipContactFragment.this.f56566q0 == 0 && PhoneVipContactFragment.this.f56565p0 < (-PhoneVipContactFragment.this.f56564o0)) {
                PhoneVipContactFragment.this.f56567r0 = true;
            } else if (PhoneVipContactFragment.this.f56566q0 == PhoneVipContactFragment.this.f56561l0 - 1 && PhoneVipContactFragment.this.f56565p0 > PhoneVipContactFragment.this.f56564o0) {
                PhoneVipContactFragment.this.f56568s0 = true;
            } else {
                PhoneVipContactFragment.this.f56567r0 = false;
                PhoneVipContactFragment.this.f56568s0 = false;
            }
        }

        @Override // net.easyconn.carman.phone.view.DraggableGridViewPager.d
        public void onPageScrolled(int i7, float f7, int i8) {
            PhoneVipContactFragment.this.f56565p0 = i8;
            PhoneVipContactFragment.this.f56566q0 = i7;
        }

        @Override // net.easyconn.carman.phone.view.DraggableGridViewPager.d
        public void onPageSelected(int i7) {
            PhoneVipContactFragment.this.f56562m0 = i7;
            PhoneVipContactFragment.this.f0(i7);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomContact f56572b;

        c(CustomContact customContact) {
            this.f56572b = customContact;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.e(PhoneVipContactFragment.this.f56511f0, this.f56572b.getName(), this.f56572b.l());
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhoneVipContactFragment.this.f56557h0.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(int i7) {
        for (int i8 = 0; i8 < this.f56560k0.getChildCount(); i8++) {
            if (i8 != i7) {
                ((TextView) this.f56560k0.getChildAt(i8)).setBackgroundResource(R.drawable.phone_indicator_normal);
            } else {
                ((TextView) this.f56560k0.getChildAt(i8)).setBackgroundResource(R.drawable.phone_indicator_select);
            }
        }
    }

    @Override // c4.c
    public void G(int i7) {
        this.f56559j0 = true;
        HashMap map = (HashMap) SpUtil.readObject(this.f56511f0, "VIP_CONTACT");
        if (map != null && map.get(Integer.valueOf(i7)) != null) {
            map.remove(Integer.valueOf(i7));
            this.f56558i0.clear();
            this.f56558i0.putAll(map);
            SpUtil.saveObject(this.f56511f0, "VIP_CONTACT", map);
            this.f56557h0.setLongClick(false);
            e4.a.a((BaseActivity) getActivity()).b(map);
            this.f56559j0 = false;
        }
        this.f56557h0.notifyDataSetChanged();
    }

    @Override // c4.c
    public void I() {
        this.f56559j0 = false;
        this.f56557h0.setLongClick(false);
        this.f56557h0.notifyDataSetChanged();
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public void M(int i7) {
        HashMap map = this.f56558i0;
        if (map == null || map.size() <= 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("position", i7);
            ((BaseActivity) this.f56511f0).S(new CustomContactFragment(), false, bundle);
            return;
        }
        int i8 = (this.f56562m0 * 4) + i7;
        CustomContact customContact = (CustomContact) this.f56558i0.get(Integer.valueOf(i8));
        if (customContact != null) {
            d0(customContact);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("position", i8);
        ((BaseActivity) this.f56511f0).S(new CustomContactFragment(), false, bundle2);
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public int N() {
        return R.layout.view_phone_custom_contact;
    }

    public void c0() {
        if (this.f56559j0) {
            this.f56557h0.setLongClick(false);
            this.f56557h0.notifyDataSetChanged();
            this.f56559j0 = false;
        }
    }

    public void d0(CustomContact customContact) {
        if (TextUtils.isEmpty(customContact.l()) || "-1".equals(customContact.l())) {
            return;
        }
        ((BaseActivity) this.f56511f0).runOnUiThread(new c(customContact));
    }

    public boolean e0() {
        return this.f56559j0;
    }

    public void g0(c4.b bVar) {
        this.f56563n0 = bVar;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "PhoneVipContactFragment";
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public void initView(View view) throws Throwable {
        e4.a.a((BaseActivity) getActivity()).c(this);
        this.f56556g0 = (DraggableGridViewPager) view.findViewById(R.id.dgv_custom);
        this.f56560k0 = (LinearLayout) view.findViewById(R.id.ll_container);
        this.f56558i0 = new HashMap(4);
        HashMap map = (HashMap) SpUtil.readObject(this.f56511f0, "VIP_CONTACT");
        if (map != null) {
            this.f56558i0.putAll(map);
        } else {
            CustomContact customContactD = a4.a.c(this.f56511f0).d();
            if (customContactD != null) {
                this.f56558i0.put(0, customContactD);
                HashMap map2 = new HashMap();
                map2.put(0, customContactD);
                SpUtil.saveObject(this.f56511f0, "VIP_CONTACT", map2);
            }
        }
        CustomContactAdapter customContactAdapter = new CustomContactAdapter(this.f56511f0, this.f56558i0);
        this.f56557h0 = customContactAdapter;
        this.f56556g0.setAdapter(customContactAdapter);
        this.f56557h0.setListener(this);
        this.f56556g0.setNoScroll(true);
        this.f56556g0.setGridGap(6);
        this.f56556g0.setColCount(2);
        this.f56556g0.setRowCount(2);
        this.f56564o0 = getResources().getDimensionPixelSize(net.easyconn.carman.common.R.dimen.x250);
        this.f56556g0.setOnPageChangeListener(new b());
    }

    @Override // e4.a.InterfaceC0206a
    public void m(HashMap map) {
        if (map != null) {
            this.f56558i0.clear();
            this.f56558i0.putAll(map);
        }
        if (isAdded()) {
            getActivity().runOnUiThread(new d());
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f56557h0.notifyDataSetChanged();
    }

    @Override // c4.c
    public void s(String str) {
        this.f56559j0 = true;
        this.f56557h0.setLongClick(true);
        this.f56557h0.notifyDataSetChanged();
    }
}
