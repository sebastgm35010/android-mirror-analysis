package net.easyconn.carman.system.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseSystemFragment extends BaseFragment {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected static String f57344l0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected Context f57345f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected BaseActivity f57346g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected b5.a f57347h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected int f57348i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    protected int f57349j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected float f57350k0 = 0.0f;

    protected abstract void M(View view);

    protected void N() {
    }

    protected abstract void O();

    protected abstract void P(Bundle bundle);

    protected abstract int Q();

    protected abstract void R();

    protected abstract void S();

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f57345f0 = activity.getApplicationContext();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f57344l0 = getClass().getSimpleName();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return Q() != 0 ? layoutInflater.inflate(Q(), (ViewGroup) null) : super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        L.p("Test", "onViewCreated:" + getClass());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f57350k0 = displayMetrics.density;
        this.f57349j0 = displayMetrics.heightPixels;
        this.f57348i0 = displayMetrics.widthPixels;
        if (getActivity() instanceof BaseActivity) {
            this.f57346g0 = (BaseActivity) getActivity();
        }
        this.f57347h0 = b5.a.a(this.f57345f0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            P(arguments);
        }
        R();
        M(view);
        S();
        O();
        N();
    }
}
