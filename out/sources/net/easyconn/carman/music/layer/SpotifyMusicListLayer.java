package net.easyconn.carman.music.layer;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.spotify.android.appremote.api.ContentApi;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.client.ErrorCallback;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.ListItems;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.BackgroundStartActivity;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.music.view.SpotifyListPage;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifyMusicListLayer extends net.easyconn.carman.common.base.mirror.b {
    public static final String TAG = "SpotifyMusicListLayer";
    private static final int WAIT_TIME = 30000;
    private MyPagerAdapter pagerAdapter;
    private long starTime;
    private RadioGroup tabTitle;
    private View vBtnContainer;
    private View vNotice_view;
    private TextView vNotices;
    private ImageView vPlayer;
    private RadioButton vRbInspired;
    private RadioButton vRbOther;
    private RadioButton vRbRecently;
    private View vRetry;
    private ViewPager2 viewPager;
    private ArrayList<ArrayList<ListItem>> subListPages = new ArrayList<>();

    @NonNull
    private final f5.d mInstallPackageAction = new f5.d() { // from class: net.easyconn.carman.music.layer.SpotifyMusicListLayer.1
        @Override // f5.d
        public int getInstallActionOrder() {
            return 2;
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            if (TextUtils.equals(appInfo.getPackage_name(), "com.spotify.music")) {
                SpotifyMusicListLayer.this.showFailureView();
            }
        }
    };
    private boolean mTimeoutFlag = false;
    private final Runnable mTimeoutRunnable = new AnonymousClass6();
    private final SpotifyMusicManager.OnSpotifyConnectedListener listener = new AnonymousClass7();

    /* JADX INFO: renamed from: net.easyconn.carman.music.layer.SpotifyMusicListLayer$2, reason: invalid class name */
    class AnonymousClass2 extends net.easyconn.carman.common.view.f {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSingleClick$0() {
            SpotifyMusicListLayer.this.initData();
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (!NetUtils.isNetworkConnected(SpotifyMusicListLayer.this.getContext())) {
                v.e(R.string.net_err_spotify);
                return;
            }
            y.e(SpotifyMusicListLayer.this.getContext());
            SpotifyMusicListLayer.this.openSpotifyApp();
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.music.layer.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56278b.lambda$onSingleClick$0();
                }
            }, 1500L);
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.music.layer.SpotifyMusicListLayer$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            SpotifyMusicListLayer.this.showFailureView();
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d(SpotifyMusicListLayer.TAG, "timeout runnable");
            SpotifyMusicListLayer.this.mTimeoutFlag = true;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.layer.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56279b.lambda$run$0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.music.layer.SpotifyMusicListLayer$7, reason: invalid class name */
    class AnonymousClass7 implements SpotifyMusicManager.OnSpotifyConnectedListener {
        AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSpotifyConnected$0(boolean z6, ListItems listItems) {
            if (SpotifyMusicListLayer.this.mTimeoutFlag) {
                return;
            }
            net.easyconn.carman.j.i().n(SpotifyMusicListLayer.this.mTimeoutRunnable);
            SpotifyMusicListLayer.this.vNotice_view.setVisibility(8);
            L.d(SpotifyMusicListLayer.TAG, "OnSpotifyConnectedListener getRecommendedContentItems listItem.items.length= " + listItems.items.length);
            y.b();
            SpotifyMusicListLayer.this.tabTitle.setVisibility(0);
            SpotifyMusicListLayer.this.handleData(listItems);
            Activity activityO = net.easyconn.carman.b.n().o();
            boolean zQ = net.easyconn.carman.b.n().q();
            L.d(SpotifyMusicListLayer.this.TAG(), "getTopActivity activity=" + activityO + " ,isAppStarted=" + zQ + " ,connected=" + z6);
            if (z6 && !zQ && (activityO instanceof BaseActivity)) {
                if (z1.A().b()) {
                    L.d(SpotifyMusicListLayer.this.TAG(), "split is onMirroring");
                    OpenMirrorAppBridge.getImpl().toPhoneLauncher();
                } else {
                    L.d(SpotifyMusicListLayer.this.TAG(), "app is background when connected, launch to front");
                    BackgroundStartActivity.a(activityO, null);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSpotifyConnected$1(Throwable th) {
            if (SpotifyMusicListLayer.this.mTimeoutFlag) {
                return;
            }
            net.easyconn.carman.j.i().n(SpotifyMusicListLayer.this.mTimeoutRunnable);
            L.d(SpotifyMusicListLayer.TAG, "OnSpotifyConnectedListener setErrorCallback throwable= " + th);
            y.b();
            v.e(R.string.net_err_spotify);
            SpotifyMusicListLayer.this.tabTitle.setVisibility(4);
            SpotifyMusicListLayer.this.vNotice_view.setVisibility(0);
            SpotifyMusicListLayer.this.vNotices.setText(SpotifyMusicListLayer.this.getContext().getString(R.string.please_open_spotify_sync));
        }

        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onConnectFailure() {
            L.d(SpotifyMusicListLayer.TAG, "OnSpotifyConnectedListener onConnectFailure");
            SpotifyMusicListLayer.this.showFailureView();
        }

        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, final boolean z6) {
            L.d(SpotifyMusicListLayer.TAG, "OnSpotifyConnectedListener onSpotifyConnected");
            SpotifyMusicListLayer.this.mTimeoutFlag = false;
            net.easyconn.carman.j.i().n(SpotifyMusicListLayer.this.mTimeoutRunnable);
            net.easyconn.carman.j.i().g(SpotifyMusicListLayer.this.mTimeoutRunnable, SpotifyMusicListLayer.WAIT_TIME);
            spotifyAppRemote.getContentApi().getRecommendedContentItems(ContentApi.ContentType.DEFAULT).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.layer.l
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    this.f56280a.lambda$onSpotifyConnected$0(z6, (ListItems) obj);
                }
            }).setErrorCallback(new ErrorCallback() { // from class: net.easyconn.carman.music.layer.m
                @Override // com.spotify.protocol.client.ErrorCallback
                public final void onError(Throwable th) {
                    this.f56282a.lambda$onSpotifyConnected$1(th);
                }
            });
        }
    }

    class MyPagerAdapter extends RecyclerView.Adapter<VH> {

        class VH extends RecyclerView.ViewHolder {
            SpotifyListPage spotifySubListPage;

            public VH(View view) {
                super(view);
                this.spotifySubListPage = (SpotifyListPage) view.findViewById(net.easyconn.carman.music.R.id.page_content);
            }
        }

        MyPagerAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (SpotifyMusicListLayer.this.subListPages == null) {
                return 0;
            }
            return SpotifyMusicListLayer.this.subListPages.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull VH vh, int i7) {
            vh.spotifySubListPage.setItem((List) SpotifyMusicListLayer.this.subListPages.get(i7));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
            View viewInflate = View.inflate(SpotifyMusicListLayer.this.getContext(), net.easyconn.carman.music.R.layout.item_page_view, null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return new VH(viewInflate);
        }
    }

    private void adjustDrawableSize(@NonNull RadioButton radioButton) {
        Drawable[] compoundDrawables = radioButton.getCompoundDrawables();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.radio_btn_drawable_size);
        compoundDrawables[1].setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        radioButton.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        L.d(TAG, "initData");
        this.subListPages.clear();
        this.pagerAdapter.notifyDataSetChanged();
        SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(this.listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(RadioGroup radioGroup, int i7) {
        int i8;
        if (i7 == net.easyconn.carman.music.R.id.inspired) {
            i8 = 0;
        } else {
            i8 = i7 == net.easyconn.carman.music.R.id.recently ? 1 : 2;
        }
        this.viewPager.setCurrentItem(i8, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSpotifyApp() {
        if (!net.easyconn.carman.b.n().q()) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                BackgroundStartActivity.a(activityO, "com.spotify.music");
                return;
            }
            return;
        }
        try {
            Intent launchIntentForPackage = getContext().getPackageManager().getLaunchIntentForPackage("com.spotify.music");
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(270532608);
                getContext().startActivity(launchIntentForPackage);
            }
        } catch (Exception e7) {
            L.e(TAG(), "openSpotifyApp e=" + e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFailureView() {
        y.b();
        this.vNotice_view.setVisibility(0);
        if (SpotifyAppRemote.isSpotifyInstalled(getContext())) {
            this.vNotices.setText(getContext().getString(R.string.please_open_spotify_sync));
            this.vRetry.setVisibility(0);
        } else {
            this.vNotices.setText(getContext().getString(R.string.install_spotify));
            this.vRetry.setVisibility(8);
        }
    }

    private void uAction() {
        if (this.starTime == 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.starTime) / 1000;
        this.starTime = 0L;
        HashMap map = new HashMap();
        map.put("time", String.valueOf(jCurrentTimeMillis));
        i1.onAction(NewMotion.SPOTIFY_MUSIC_TIME.value, map);
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return TAG;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return super.containerId();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.music.R.layout.layer_spotify_music_list;
    }

    void handleData(ListItems listItems) {
        ArrayList<ListItem> arrayList = new ArrayList<>();
        ArrayList<ListItem> arrayList2 = new ArrayList<>();
        ArrayList<ListItem> arrayList3 = new ArrayList<>();
        ListItem[] listItemArr = listItems.items;
        if (listItemArr == null) {
            L.e(TAG(), "itemArray is null");
            return;
        }
        for (int i7 = 0; i7 < listItemArr.length; i7++) {
            if (i7 == 0) {
                arrayList.add(listItemArr[i7]);
            } else if (i7 == 1) {
                arrayList2.add(listItemArr[i7]);
            } else {
                arrayList3.add(listItemArr[i7]);
            }
        }
        this.subListPages.add(arrayList);
        this.subListPages.add(arrayList2);
        this.subListPages.add(arrayList3);
        this.pagerAdapter.notifyDataSetChanged();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(@NonNull View view) {
        super.onCreate(view);
        this.starTime = System.currentTimeMillis();
        InstallAppBroadcastReceiver.h(this.mInstallPackageAction);
        MusicPlayingManager.get().initSpotify();
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(net.easyconn.carman.music.R.id.container);
        this.viewPager = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.tabTitle = (RadioGroup) view.findViewById(net.easyconn.carman.music.R.id.tab_title);
        RadioButton radioButton = (RadioButton) view.findViewById(net.easyconn.carman.music.R.id.inspired);
        this.vRbInspired = radioButton;
        adjustDrawableSize(radioButton);
        RadioButton radioButton2 = (RadioButton) view.findViewById(net.easyconn.carman.music.R.id.recently);
        this.vRbRecently = radioButton2;
        adjustDrawableSize(radioButton2);
        RadioButton radioButton3 = (RadioButton) view.findViewById(net.easyconn.carman.music.R.id.other);
        this.vRbOther = radioButton3;
        adjustDrawableSize(radioButton3);
        View viewFindViewById = view.findViewById(net.easyconn.carman.music.R.id.notice_view);
        this.vNotice_view = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.music.layer.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SpotifyMusicListLayer.lambda$onCreate$0(view2);
            }
        });
        this.vBtnContainer = view.findViewById(net.easyconn.carman.music.R.id.btn_container);
        View viewFindViewById2 = view.findViewById(net.easyconn.carman.music.R.id.retry);
        this.vRetry = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new AnonymousClass2());
        this.vPlayer = (ImageView) view.findViewById(net.easyconn.carman.music.R.id.player);
        if (OrientationManager.get().isLand(getContext())) {
            ViewGroup.LayoutParams layoutParams = this.vRetry.getLayoutParams();
            layoutParams.width = (int) (((double) this.vBtnContainer.getWidth()) * 0.5d);
            this.vRetry.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.vRetry.getLayoutParams();
            layoutParams2.width = (int) (((double) this.vBtnContainer.getWidth()) * 0.8d);
            this.vRetry.setLayoutParams(layoutParams2);
        }
        this.vNotices = (TextView) view.findViewById(net.easyconn.carman.music.R.id.notices);
        view.findViewById(net.easyconn.carman.music.R.id.title_spotify).setOnClickListener(new net.easyconn.carman.common.view.f() { // from class: net.easyconn.carman.music.layer.SpotifyMusicListLayer.3
            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view2) {
                net.easyconn.carman.common.base.mirror.h.f().v();
            }
        });
        view.findViewById(net.easyconn.carman.music.R.id.player).setOnClickListener(new net.easyconn.carman.common.view.f() { // from class: net.easyconn.carman.music.layer.SpotifyMusicListLayer.4
            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view2) {
                net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
            }
        });
        if (!SpotifyAppRemote.isSpotifyInstalled(getContext())) {
            L.d(TAG, "isSpotify NOT  Installed");
            this.vNotices.setText(getContext().getString(R.string.install_spotify));
            this.vRetry.setVisibility(8);
            this.vNotice_view.setVisibility(0);
            return;
        }
        L.d(TAG, "isSpotifyInstalled");
        this.tabTitle.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: net.easyconn.carman.music.layer.i
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i7) {
                this.f56277b.lambda$onCreate$1(radioGroup, i7);
            }
        });
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: net.easyconn.carman.music.layer.SpotifyMusicListLayer.5
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i7) {
                if (i7 == 0) {
                    SpotifyMusicListLayer.this.vRbInspired.setChecked(true);
                    SpotifyMusicListLayer.this.vRbRecently.setChecked(false);
                    SpotifyMusicListLayer.this.vRbOther.setChecked(false);
                } else if (i7 == 1) {
                    SpotifyMusicListLayer.this.vRbInspired.setChecked(false);
                    SpotifyMusicListLayer.this.vRbRecently.setChecked(true);
                    SpotifyMusicListLayer.this.vRbOther.setChecked(false);
                } else {
                    SpotifyMusicListLayer.this.vRbInspired.setChecked(false);
                    SpotifyMusicListLayer.this.vRbRecently.setChecked(false);
                    SpotifyMusicListLayer.this.vRbOther.setChecked(true);
                }
            }
        });
        MyPagerAdapter myPagerAdapter = new MyPagerAdapter();
        this.pagerAdapter = myPagerAdapter;
        this.viewPager.setAdapter(myPagerAdapter);
        y.e(getContext());
        initData();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        uAction();
        super.onDestroy();
        InstallAppBroadcastReceiver.j(this.mInstallPackageAction);
        net.easyconn.carman.j.i().n(this.mTimeoutRunnable);
        y.b();
        SpotifyMusicManager.getInstance(getContext()).removeSpotifyListener(this.listener);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        this.vPlayer.setVisibility(TextUtils.equals(MusicPlayingManager.get().getAudioSource(), "com.spotify.music") ? 0 : 4);
    }
}
