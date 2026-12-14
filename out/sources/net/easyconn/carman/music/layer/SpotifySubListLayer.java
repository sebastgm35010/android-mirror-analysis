package net.easyconn.carman.music.layer;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.client.ErrorCallback;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.ListItems;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.base.mirror.b0;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.SpotifyAppRemoteApi;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.music.adapter.DataAdapter;
import net.easyconn.carman.music.callback.SimplePlayingCallback;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.ReadyPlayItem;
import net.easyconn.carman.music.playing.SpotifyMusicPlayingPresenter;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifySubListLayer extends net.easyconn.carman.common.base.mirror.b {
    public static final String PLAY_ALL = "SpotifySubListLayer_play_all";
    public static final String TAG = "SpotifySubListLayer";
    private DataAdapter adapter;
    private SpotifyAppRemote mSpotifyRemote;
    private RecyclerView musicList;
    private ListItem parentItem;
    private View vBtnContainer;
    private View vNotice_view;
    private View vRetry;
    private LayerStandardTitleView vTitleView;
    SimplePlayingCallback simplePlayingCallback = new SimplePlayingCallback() { // from class: net.easyconn.carman.music.layer.SpotifySubListLayer.1
        @Override // net.easyconn.carman.music.callback.PlayingCallBack
        public void playingBegin(@NonNull AudioInfo audioInfo) {
            SpotifySubListLayer.this.adapter.notifyDataSetChanged();
        }
    };
    SpotifyMusicManager.OnSpotifyConnectedListener listener = new SpotifyMusicManager.OnSpotifyConnectedListener() { // from class: net.easyconn.carman.music.layer.SpotifySubListLayer.2

        /* JADX INFO: renamed from: net.easyconn.carman.music.layer.SpotifySubListLayer$2$1, reason: invalid class name */
        class AnonymousClass1 implements SpotifyAppRemoteApi.ResultCallback<ListItems> {
            AnonymousClass1() {
            }

            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onError(Throwable th) {
                L.d(SpotifySubListLayer.TAG, "OnSpotifyConnectedListener setErrorCallback throwable= " + th);
                y.b();
                SpotifySubListLayer.this.vTitleView.setTitle(SpotifySubListLayer.this.parentItem.title);
                v.e(R.string.net_err_spotify);
                SpotifySubListLayer.this.vNotice_view.setVisibility(0);
                SpotifySubListLayer.this.vRetry.setVisibility(0);
            }

            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onTimeout() {
                y.b();
            }

            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onResult(ListItems listItems) {
                y.b();
                ArrayList arrayList = new ArrayList();
                L.d(SpotifySubListLayer.TAG, "parentItem  = " + SpotifySubListLayer.this.parentItem + listItems.items.length);
                if (listItems.items.length == 0) {
                    SpotifySubListLayer.this.playParent();
                    return;
                }
                SpotifySubListLayer.this.vTitleView.setTitle(SpotifySubListLayer.this.parentItem.title);
                boolean z6 = true;
                for (ListItem listItem : listItems.items) {
                    L.d(SpotifySubListLayer.TAG, "getChildrenOfItem  item = " + listItem);
                    arrayList.add(listItem);
                    z6 = z6 && DataAdapter.isPlayable(listItem);
                }
                if (SpotifySubListLayer.this.parentItem.id.startsWith("spotify:show")) {
                    arrayList.sort(Comparator.comparing(new Function() { // from class: net.easyconn.carman.music.layer.t
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((ListItem) obj).title;
                        }
                    }));
                }
                if (z6) {
                    arrayList.add(0, new ListItem(SpotifySubListLayer.PLAY_ALL, SpotifySubListLayer.this.parentItem.uri, SpotifySubListLayer.this.parentItem.imageUri, SpotifySubListLayer.this.getResources().getString(R.string.play_all), "", false, false));
                }
                SpotifySubListLayer.this.vNotice_view.setVisibility(8);
                SpotifySubListLayer.this.adapter.addListItems(arrayList);
            }
        }

        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onConnectFailure() {
            y.b();
            SpotifySubListLayer.this.mSpotifyRemote = null;
            SpotifySubListLayer.this.vNotice_view.setVisibility(0);
            SpotifySubListLayer.this.vRetry.setVisibility(0);
        }

        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
            SpotifySubListLayer.this.mSpotifyRemote = spotifyAppRemote;
            SpotifyAppRemoteApi.getInstance().getChildrenOfItem(spotifyAppRemote, SpotifySubListLayer.this.parentItem, 200, 0, new AnonymousClass1());
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        if (this.parentItem != null) {
            SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(this.listener);
            y.e(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1() {
        this.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(SpotifyMusicPlayingPresenter spotifyMusicPlayingPresenter) {
        spotifyMusicPlayingPresenter.setOnSongChangeListener(null);
        L.d(TAG(), "onSongChange");
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.layer.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f56284b.lambda$onCreate$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(Object obj) {
        L.d(TAG(), "data = " + obj);
        y.b();
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof MusicPlayerLayer) {
            L.w(TAG(), "skip when top is MusicPlayerLayer");
        } else {
            net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(Throwable th) {
        y.b();
        if (th != null) {
            L.d(TAG(), "onError = " + Arrays.toString(th.getStackTrace()));
            if (!TextUtils.isEmpty(th.getMessage())) {
                L.d(TAG(), "message = " + th.getMessage());
            }
            v.f(getContext(), R.string.music_error_play_toast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(ListItem listItem, int i7) {
        if (!NetUtils.isOpenNetWork(getContext())) {
            v.e(R.string.net_err_spotify);
            return;
        }
        String audioSource = MusicPlayingManager.get().getAudioSource();
        if (this.parentItem.hasChildren || listItem.hasChildren) {
            SpotifySubListLayer spotifySubListLayer = new SpotifySubListLayer();
            net.easyconn.carman.common.base.mirror.h.f().a(spotifySubListLayer);
            spotifySubListLayer.setParentItem(listItem);
            return;
        }
        if (TextUtils.equals(audioSource, MusicConstant.LOCAL_MUSIC)) {
            MusicPlayingManager.get().setAudioSource("com.spotify.music");
        }
        if (this.mSpotifyRemote == null || i7 < 0) {
            SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(this.listener);
            return;
        }
        AudioInfo playingInfo = MusicPlayingManager.get().getSpotifyMusicPlaying().getPlayingInfo();
        if (playingInfo != null && TextUtils.equals(listItem.uri, playingInfo.getPath())) {
            if (!MusicPlayingManager.get().getSpotifyMusicPlaying().isPlaying()) {
                L.d(TAG, "play: item= the same song");
                MusicPlayingManager.get().getSpotifyMusicPlaying().resume(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
            }
            net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
            return;
        }
        MusicPlayingManager.get().getSpotifyMusicPlaying().resetSurplusTime();
        SpotifyMusicPlayingPresenter.resetPlaybackPosition();
        final SpotifyMusicPlayingPresenter spotifyMusicPlaying = MusicPlayingManager.get().getSpotifyMusicPlaying();
        L.d(TAG, "play: parentItem= " + GsonUtils.toJson(this.parentItem) + "\n pos= " + i7 + "\n item= " + GsonUtils.toJson(listItem));
        spotifyMusicPlaying.setOnSongChangeListener(new SpotifyMusicPlayingPresenter.OnSongChangeListener() { // from class: net.easyconn.carman.music.layer.q
            @Override // net.easyconn.carman.music.playing.SpotifyMusicPlayingPresenter.OnSongChangeListener
            public final void onSongChange() {
                this.f56285a.lambda$onCreate$2(spotifyMusicPlaying);
            }
        });
        y.e(getContext());
        if (spotifyMusicPlaying.playContentIndex(this.parentItem, this.adapter.getListItems(), i7, new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.layer.r
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56287a.lambda$onCreate$3(obj);
            }
        }, new ErrorCallback() { // from class: net.easyconn.carman.music.layer.s
            @Override // com.spotify.protocol.client.ErrorCallback
            public final void onError(Throwable th) {
                this.f56288a.lambda$onCreate$4(th);
            }
        }, MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK)) {
            return;
        }
        y.b();
        v.f(getContext(), R.string.music_error_play_toast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playParent() {
        if (TextUtils.equals(MusicPlayingManager.get().getAudioSource(), MusicConstant.LOCAL_MUSIC)) {
            MusicPlayingManager.get().setAudioSource("com.spotify.music");
        }
        if (this.mSpotifyRemote == null) {
            SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(this.listener);
            return;
        }
        AudioInfo playingInfo = MusicPlayingManager.get().getSpotifyMusicPlaying().getPlayingInfo();
        if (playingInfo == null || !TextUtils.equals(this.parentItem.uri, playingInfo.getPath())) {
            MusicPlayingManager.get().getLocalMusicPlaying().pause("spotify play");
            this.mSpotifyRemote.getPlayerApi().play(this.parentItem.uri);
            MusicPlayingManager.get().getSpotifyMusicPlaying().resetSurplusTime();
            SpotifyMusicPlayingPresenter.resetPlaybackPosition();
            MusicPlayingManager.get().getSpotifyMusicPlaying().setCurrentItem(ReadyPlayItem.clone(this.parentItem, true));
        } else if (!MusicPlayingManager.get().getSpotifyMusicPlaying().isPlaying()) {
            L.d(TAG, "play: item= the same song");
            MusicPlayingManager.get().getSpotifyMusicPlaying().resume(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
        }
        L.d(TAG, "play: parentItem= " + GsonUtils.toJson(this.parentItem));
        net.easyconn.carman.common.base.mirror.h.f().z(new MusicPlayerLayer(), new Bundle());
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return TAG;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.music.R.layout.layer_spotify_sublist;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    @SuppressLint({"NotifyDataSetChanged"})
    public void onCreate(@NonNull View view) {
        super.onCreate(view);
        this.vTitleView = (LayerStandardTitleView) view.findViewById(net.easyconn.carman.music.R.id.title_view);
        this.musicList = (RecyclerView) view.findViewById(net.easyconn.carman.music.R.id.content);
        View viewFindViewById = view.findViewById(net.easyconn.carman.music.R.id.notice_view);
        this.vNotice_view = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.music.layer.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SpotifySubListLayer.lambda$onCreate$0(view2);
            }
        });
        this.vBtnContainer = view.findViewById(net.easyconn.carman.music.R.id.btn_container);
        View viewFindViewById2 = view.findViewById(net.easyconn.carman.music.R.id.retry);
        this.vRetry = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new net.easyconn.carman.common.view.f() { // from class: net.easyconn.carman.music.layer.SpotifySubListLayer.3
            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view2) {
                if (NetUtils.isNetworkConnected(SpotifySubListLayer.this.getContext())) {
                    SpotifySubListLayer.this.initData();
                } else {
                    v.e(R.string.net_err_spotify);
                }
            }
        });
        if (OrientationManager.get().isLand(getContext())) {
            ViewGroup.LayoutParams layoutParams = this.vRetry.getLayoutParams();
            layoutParams.width = (int) (((double) this.vBtnContainer.getWidth()) * 0.5d);
            this.vRetry.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.vRetry.getLayoutParams();
            layoutParams2.width = (int) (((double) this.vBtnContainer.getWidth()) * 0.8d);
            this.vRetry.setLayoutParams(layoutParams2);
        }
        this.vTitleView.setOnTitleActionClickListener(new b0() { // from class: net.easyconn.carman.music.layer.SpotifySubListLayer.4
            @Override // net.easyconn.carman.common.base.mirror.b0
            public void onActionClick(@NonNull View view2) {
                net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
            }

            @Override // net.easyconn.carman.common.base.mirror.b0
            public /* bridge */ /* synthetic */ void onActionIconClick(@NonNull View view2) {
                super.onActionIconClick(view2);
            }
        });
        this.adapter = new DataAdapter(getContext());
        this.musicList.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.musicList.setAdapter(this.adapter);
        this.adapter.setListener(new DataAdapter.OnItemSelectListener() { // from class: net.easyconn.carman.music.layer.o
            @Override // net.easyconn.carman.music.adapter.DataAdapter.OnItemSelectListener
            public final void onItemSelect(ListItem listItem, int i7) {
                this.f56283a.lambda$onCreate$5(listItem, i7);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        MusicPlayingManager.get().getSpotifyMusicPlaying().setOnSongChangeListener(null);
        SpotifyMusicManager.getInstance(getContext()).removeSpotifyListener(this.listener);
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        MusicPlayingManager.get().getSpotifyMusicPlaying().unRegisterCallBack(this.simplePlayingCallback);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        this.vTitleView.s(TextUtils.equals(MusicPlayingManager.get().getAudioSource(), "com.spotify.music"));
        MusicPlayingManager.get().getSpotifyMusicPlaying().registerCallBack(this.simplePlayingCallback);
    }

    public void setParentItem(ListItem listItem) {
        this.parentItem = listItem;
        initData();
    }
}
