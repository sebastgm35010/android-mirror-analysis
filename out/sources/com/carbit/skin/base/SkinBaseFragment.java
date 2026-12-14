package com.carbit.skin.base;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.carbit.skin.ISkinUpdate;
import com.carbit.skin.loader.SkinInflaterFactory;
import com.carbit.skin.loader.SkinManager;

/* JADX INFO: loaded from: classes3.dex */
public class SkinBaseFragment extends Fragment implements ISkinUpdate {
    private void removeViewInSkinInflaterFactory(View view) {
        if (getSkinInflaterFactory() != null) {
            getSkinInflaterFactory().removeSkinView(view);
        }
    }

    public final SkinInflaterFactory getSkinInflaterFactory() {
        if (getActivity() instanceof SkinBaseActivity) {
            return ((SkinBaseActivity) getActivity()).getInflaterFactory();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SkinManager.getInstance().detach(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        removeAllView(getView());
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        SkinManager.getInstance().attach(this);
    }

    public void onThemeUpdate() {
    }

    protected void removeAllView(View view) {
        if (!(view instanceof ViewGroup)) {
            removeViewInSkinInflaterFactory(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            removeAllView(viewGroup.getChildAt(i7));
        }
        removeViewInSkinInflaterFactory(view);
    }
}
