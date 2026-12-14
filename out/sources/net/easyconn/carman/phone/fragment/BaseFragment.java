package net.easyconn.carman.phone.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes7.dex */
public class BaseFragment extends Fragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected LayoutInflater f56628f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f56629g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Context f56630h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ViewGroup f56631i0;

    protected void M(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f56630h0 = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f56628f0 = layoutInflater;
        this.f56631i0 = viewGroup;
        M(bundle);
        View view = this.f56629g0;
        return view == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f56629g0 = null;
        this.f56631i0 = null;
        this.f56628f0 = null;
    }
}
