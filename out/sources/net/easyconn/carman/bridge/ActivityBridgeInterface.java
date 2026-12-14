package net.easyconn.carman.bridge;

import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes7.dex */
public interface ActivityBridgeInterface {

    public interface HomePageIndexListener {
        int getHomePageIndex();

        void setCurrentIndex(int i7);
    }

    void enforceLandscapeOrPortrait(boolean z6, int i7);

    int getHomePageIndex();

    void popTopFragment();

    void setCurrentIndex(int i7);

    void setFragmentActivity(FragmentActivity fragmentActivity, int i7);

    void setHomePageIndexListener(HomePageIndexListener homePageIndexListener);

    void shortCutStartFragment(int i7);

    void toQrFragment(String str);

    void toQrFragment(String str, i2.f fVar);
}
