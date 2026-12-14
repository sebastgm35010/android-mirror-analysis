package net.easyconn.carman.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.ConfigUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class LaunchPageFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Activity f55290f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private RelativeLayout f55291g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f55292h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f55293i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f55294j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f55295k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private String f55296l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private SpannableString f55297m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f55298n0;

    private void M() {
        String string = SpUtil.getString(this.f55290f0, "net.easyconn.carman.whichbusiness", "carbit");
        if (!TextUtils.isEmpty(this.f55295k0)) {
            string = this.f55295k0;
        }
        this.f55296l0 = string;
        SpUtil.put(this.f55290f0, "net.easyconn.carman.whichbusiness", string);
    }

    private void N() {
        this.f55298n0 = this.f55293i0.getText().toString();
        if (ConfigUtils.getInstance().is_change_pkgname()) {
            if ("_hyty05".equals(ConfigUtils.getInstance().getBuildFlavor())) {
                this.f55298n0 = getString(R.string.app_name_icon);
            }
        } else if ("10202".equals(this.f55296l0) || "10207".equals(this.f55296l0) || "10209".equals(this.f55296l0) || "10210".equals(this.f55296l0) || "10211".equals(this.f55296l0)) {
            this.f55298n0 = getString(R.string.app_name_icon);
        }
        SpannableString spannableString = new SpannableString(this.f55298n0);
        this.f55297m0 = spannableString;
        spannableString.setSpan(new StyleSpan(1), 0, this.f55298n0.length(), 18);
        this.f55293i0.setText(this.f55297m0);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "LaunchPageFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f55292h0.setVisibility(8);
        this.f55293i0.setVisibility(8);
        this.f55294j0.setVisibility(8);
        this.f55291g0.setVisibility(8);
        M();
        N();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f55290f0 = activity;
        this.f55295k0 = getArguments().getString(TypedValues.TransitionType.S_FROM);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f55291g0 = (RelativeLayout) view.findViewById(R.id.rl_welcome);
        this.f55292h0 = (ImageView) view.findViewById(R.id.wel_logo);
        this.f55293i0 = (TextView) view.findViewById(R.id.wel_title);
        this.f55294j0 = (ImageView) view.findViewById(R.id.wel_content);
    }
}
