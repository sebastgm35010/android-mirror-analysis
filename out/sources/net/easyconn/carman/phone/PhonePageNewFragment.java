package net.easyconn.carman.phone;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.utils.AbsListViewScrollDetector;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public final class PhonePageNewFragment extends BaseFragment implements c4.b, c4.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Activity f56529f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private PhoneVipContactFragment f56530g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private PhoneCallLogFragment f56531h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LinearLayout f56532i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f56533j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private RelativeLayout f56534k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private RelativeLayout f56535l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private RelativeLayout f56536m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f56537n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private FragmentManager f56538o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private PhoneBaseFragment f56539p0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f56543t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    ListView f56544u0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final int f56540q0 = 10;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final int f56541r0 = 11;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final long f56542s0 = 500;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f56545v0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Handler f56546w0 = new a();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private f f56547x0 = new d();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                PhonePageNewFragment.this.f56539p0.M(0);
                return;
            }
            if (i7 == 1) {
                PhonePageNewFragment.this.f56539p0.M(1);
                return;
            }
            if (i7 == 2) {
                PhonePageNewFragment.this.f56539p0.M(2);
                return;
            }
            if (i7 == 3) {
                PhonePageNewFragment.this.f56539p0.M(3);
            } else if (i7 == 10) {
                PhonePageNewFragment.this.f56539p0.M(0);
            } else {
                if (i7 != 11) {
                    return;
                }
                PhonePageNewFragment.this.f56539p0.M(1);
            }
        }
    }

    class b extends AbsListViewScrollDetector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f56549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f56550b;

        class a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f56552b;

            a(boolean z6) {
                this.f56552b = z6;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                PhonePageNewFragment.this.f56536m0.clearAnimation();
                if (this.f56552b) {
                    PhonePageNewFragment.this.f56536m0.setVisibility(4);
                    return;
                }
                PhonePageNewFragment.this.f56536m0.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PhonePageNewFragment.this.f56534k0.getLayoutParams();
                layoutParams.addRule(2, PhonePageNewFragment.this.f56536m0.getId());
                PhonePageNewFragment.this.f56534k0.setLayoutParams(layoutParams);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        b(AbsListView absListView) {
            super(absListView);
            this.f56549a = false;
            this.f56550b = -1;
        }

        private void a(boolean z6) {
            int height;
            int i7;
            if (this.f56549a || !PhonePageNewFragment.this.f56545v0 || PhonePageNewFragment.this.f56543t0) {
                return;
            }
            if (this.f56550b == 1) {
                this.f56549a = true;
            }
            if (z6) {
                if (PhonePageNewFragment.this.f56536m0.getVisibility() == 4) {
                    return;
                }
                int height2 = PhonePageNewFragment.this.f56536m0.getHeight();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PhonePageNewFragment.this.f56534k0.getLayoutParams();
                layoutParams.addRule(2, 0);
                PhonePageNewFragment.this.f56534k0.setLayoutParams(layoutParams);
                i7 = height2;
                height = 0;
            } else {
                if (PhonePageNewFragment.this.f56536m0.getVisibility() == 0) {
                    return;
                }
                height = PhonePageNewFragment.this.f56536m0.getHeight();
                i7 = 0;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, height, i7);
            translateAnimation.setDuration(500L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setRepeatCount(0);
            translateAnimation.setAnimationListener(new a(z6));
            PhonePageNewFragment.this.f56536m0.startAnimation(translateAnimation);
            translateAnimation.startNow();
        }

        @Override // net.easyconn.carman.utils.AbsListViewScrollDetector
        public void onLastItemVisible() {
        }

        @Override // net.easyconn.carman.utils.AbsListViewScrollDetector
        public void onScrollDown() {
            a(false);
        }

        @Override // net.easyconn.carman.utils.AbsListViewScrollDetector, android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i7) {
            L.d(AbsListViewScrollDetector.TAG, "onScrollStateChanged-->scrollState:" + i7);
            this.f56550b = i7;
            if (i7 == 0) {
                this.f56549a = false;
            }
        }

        @Override // net.easyconn.carman.utils.AbsListViewScrollDetector
        public void onScrollUp() {
            a(true);
        }
    }

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PhonePageNewFragment.this.f56545v0 = true;
            return false;
        }
    }

    class d extends f {
        d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.ll_back) {
                PhonePageNewFragment.this.f56529f0.onBackPressed();
            } else if (view.getId() == R.id.img_dial) {
                PhonePageNewFragment.this.V();
            } else {
                view.getId();
            }
        }
    }

    private void W(boolean z6) {
        this.f56543t0 = z6;
        this.f56536m0.setVisibility(0);
        this.f56545v0 = false;
        if (z6) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x768), (int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x768));
            layoutParams.addRule(20);
            layoutParams.addRule(13);
            int dimension = (int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x50);
            layoutParams.setMargins(dimension, dimension, dimension, dimension);
            this.f56536m0.setPadding(0, 0, 0, 0);
            this.f56536m0.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(17, this.f56536m0.getId());
            this.f56534k0.setLayoutParams(layoutParams2);
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x646));
        layoutParams3.addRule(12);
        layoutParams3.addRule(13);
        int dimension2 = (int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x87);
        int dimension3 = (int) this.f56529f0.getResources().getDimension(net.easyconn.carman.common.R.dimen.x50);
        layoutParams3.setMargins(0, 0, 0, 0);
        this.f56536m0.setPadding(dimension2, dimension3, dimension2, dimension3);
        this.f56536m0.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.addRule(2, this.f56536m0.getId());
        this.f56534k0.setLayoutParams(layoutParams4);
        ListView listView = this.f56531h0.getListView();
        this.f56544u0 = listView;
        if (listView == null || listView.getCount() <= 7) {
            return;
        }
        X();
    }

    private void X() {
        this.f56544u0.setOnScrollListener(new b(this.f56544u0));
        this.f56544u0.setOnTouchListener(new c());
    }

    public void T(int i7) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = this.f56538o0.beginTransaction();
            PhoneCallLogFragment phoneCallLogFragment = this.f56531h0;
            if (phoneCallLogFragment == null) {
                PhoneCallLogFragment phoneCallLogFragment2 = new PhoneCallLogFragment();
                this.f56531h0 = phoneCallLogFragment2;
                phoneCallLogFragment2.V(this);
                fragmentTransactionBeginTransaction.add(i7, this.f56531h0, "CallLogFragment");
            } else {
                fragmentTransactionBeginTransaction.show(phoneCallLogFragment);
            }
            fragmentTransactionBeginTransaction.commit();
            this.f56539p0 = this.f56531h0;
        } catch (Exception e7) {
            L.e("PhonePageFragment", e7);
        }
    }

    public void U(int i7) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = this.f56538o0.beginTransaction();
            PhoneVipContactFragment phoneVipContactFragment = this.f56530g0;
            if (phoneVipContactFragment == null) {
                PhoneVipContactFragment phoneVipContactFragment2 = new PhoneVipContactFragment();
                this.f56530g0 = phoneVipContactFragment2;
                phoneVipContactFragment2.g0(this);
                fragmentTransactionBeginTransaction.add(i7, this.f56530g0, "ContactFragment");
            } else {
                fragmentTransactionBeginTransaction.show(phoneVipContactFragment);
            }
            fragmentTransactionBeginTransaction.commit();
            this.f56539p0 = this.f56530g0;
        } catch (Exception e7) {
            L.e("PhonePageFragment", e7);
        }
    }

    public void V() {
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "PhonePageNewFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((BaseActivity) getActivity()).f(0, true);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        PhoneVipContactFragment phoneVipContactFragment = this.f56530g0;
        if (phoneVipContactFragment == null || !phoneVipContactFragment.e0()) {
            return false;
        }
        this.f56530g0.c0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        W(configuration.orientation == 2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        L.i("PhonePageFragment", "onCreateView");
        this.f56529f0 = getActivity();
        this.f56538o0 = getChildFragmentManager();
        View viewInflate = LayoutInflater.from(this.f56529f0).inflate(R.layout.view_phone_main_4, (ViewGroup) null);
        this.f56535l0 = (RelativeLayout) viewInflate.findViewById(R.id.ll_phone_bg);
        this.f56534k0 = (RelativeLayout) viewInflate.findViewById(R.id.rl_phone_calllog);
        this.f56536m0 = (RelativeLayout) viewInflate.findViewById(R.id.rl_phone_vip);
        this.f56533j0 = (ImageView) viewInflate.findViewById(R.id.img_dial);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_know);
        this.f56537n0 = textView;
        textView.setOnClickListener(this.f56547x0);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.ll_back);
        this.f56532i0 = linearLayout;
        linearLayout.setOnClickListener(this.f56547x0);
        this.f56533j0.setOnClickListener(this.f56547x0);
        T(R.id.rl_phone_calllog);
        U(R.id.rl_phone_vip);
        W(getResources().getConfiguration().orientation == 2);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        L.i("PhonePageFragment", "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        L.i("PhonePageFragment", "onDestroyView");
        this.f56531h0 = null;
        this.f56530g0 = null;
        if (this.f56529f0 != null) {
            b4.c.f().l(null);
            b4.c.f().n(null);
            b4.c.f().o(null);
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        L.i("PhonePageFragment", "onDetach");
    }

    @Override // c4.a
    public void p() {
        W(getResources().getConfiguration().orientation == 2);
    }
}
