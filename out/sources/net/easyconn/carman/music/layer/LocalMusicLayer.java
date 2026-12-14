package net.easyconn.carman.music.layer;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import l2.b0;
import net.easyconn.carman.common.base.mirror.LayerLargeTitleView;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.music.CustomAudioManager;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.MusicServiceManager;
import net.easyconn.carman.music.R;
import net.easyconn.carman.music.callback.IPlayingListItemListener;
import net.easyconn.carman.music.callback.PlayingCallBack;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.modle.PlayModel;
import net.easyconn.carman.music.utils.MusicUtils;
import net.easyconn.carman.music.utils.ScanUtils;
import net.easyconn.carman.utils.GlideRoundImageViewTarget;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class LocalMusicLayer extends net.easyconn.carman.common.base.mirror.b implements IPlayingListItemListener, PlayingCallBack {
    private static final String TAG = "LocalMusicLayer";
    private List<AudioInfo> musicList;
    private MusicAdapter playingListAdapter;
    private long starTime;
    private RecyclerView vLocalList;
    private TextView vNoData;
    private LayerLargeTitleView vTitleView;
    Random random = new Random();
    private int currentPlayPos = -1;
    private boolean isPlayerArivable = false;

    /* JADX INFO: renamed from: net.easyconn.carman.music.layer.LocalMusicLayer$1, reason: invalid class name */
    class AnonymousClass1 implements Function1<ArrayList<AudioInfo>, Unit> {
        AnonymousClass1() {
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(final ArrayList<AudioInfo> arrayList) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.layer.LocalMusicLayer.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MusicServiceManager.get().bindService(LocalMusicLayer.this.getContext().getApplicationContext());
                    MusicServiceManager.get().setBindListener(new MusicServiceManager.BindListener() { // from class: net.easyconn.carman.music.layer.LocalMusicLayer.1.1.1
                        @Override // net.easyconn.carman.music.MusicServiceManager.BindListener
                        public void bindSuccess() {
                            L.d(LocalMusicLayer.this.TAG(), "bindSuccess");
                            CustomAudioManager.get().initContext(LocalMusicLayer.this.getContext());
                            MusicPlayingManager.get().initContext(LocalMusicLayer.this.getContext());
                            MusicPlayingManager.get().getLocalMusicPlaying().setPlayingList(arrayList);
                            LocalMusicLayer.this.initData();
                        }
                    });
                }
            });
            ScanUtils.INSTANCE.get().init(LocalMusicLayer.this.getContext());
            return null;
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.music.layer.LocalMusicLayer$2, reason: invalid class name */
    class AnonymousClass2 implements Function1<ArrayList<AudioInfo>, Unit> {
        final /* synthetic */ long val$start;

        AnonymousClass2(long j7) {
            this.val$start = j7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$0(ArrayList arrayList, long j7) {
            LocalMusicLayer.this.musicList.clear();
            LocalMusicLayer.this.musicList.addAll(arrayList);
            if (LocalMusicLayer.this.playingListAdapter != null) {
                LocalMusicLayer.this.playingListAdapter.setPlayingPosition(MusicPlayingManager.get().getLocalMusicPlaying().getPlayingPosition());
            }
            L.d(LocalMusicLayer.this.TAG(), "scan music file cost: " + (System.currentTimeMillis() - j7));
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public Unit invoke(final ArrayList<AudioInfo> arrayList) {
            if (arrayList == null || arrayList.isEmpty() || LocalMusicLayer.this.musicList == null || LocalMusicLayer.this.musicList.size() == arrayList.size()) {
                return null;
            }
            MusicPlayingManager.get().getLocalMusicPlaying().setPlayingList(arrayList);
            final long j7 = this.val$start;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.layer.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56272b.lambda$invoke$0(arrayList, j7);
                }
            });
            return null;
        }
    }

    class MusicAdapter extends RecyclerView.Adapter<MusicViewHolder> {
        private List<AudioInfo> infoList;
        private IPlayingListItemListener listener;
        private int playingPosition = -1;

        class MusicViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
            ImageView ivCover;
            int pos;
            LinearLayout rl_center;
            TextView tv_artist;
            TextView tv_title;
            ImageView vHasSub;

            public MusicViewHolder(View view) {
                super(view);
                view.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.music.layer.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f56275b.onClick(view2);
                    }
                });
                this.tv_title = (TextView) view.findViewById(R.id.title);
                this.tv_artist = (TextView) view.findViewById(R.id.sub_title);
                this.rl_center = (LinearLayout) view.findViewById(R.id.ll_center);
                this.ivCover = (ImageView) view.findViewById(R.id.cover);
                ImageView imageView = (ImageView) view.findViewById(R.id.hasSub);
                this.vHasSub = imageView;
                imageView.setVisibility(4);
                this.ivCover.setVisibility(8);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MusicAdapter.this.listener != null) {
                    MusicAdapter.this.listener.itemClick((AudioInfo) MusicAdapter.this.infoList.get(this.pos), this.pos);
                    MusicAdapter.this.notifyDataSetChanged();
                }
            }
        }

        MusicAdapter() {
        }

        public List<AudioInfo> getInfoList() {
            return this.infoList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<AudioInfo> list = this.infoList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void setInfoList(List<AudioInfo> list) {
            this.infoList = list;
            notifyDataSetChanged();
        }

        public void setListener(IPlayingListItemListener iPlayingListItemListener) {
            this.listener = iPlayingListItemListener;
        }

        public void setPlayingPosition(int i7) {
            L.d(LocalMusicLayer.TAG, "setPlayingPosition-> " + i7);
            this.playingPosition = i7;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull MusicViewHolder musicViewHolder, @SuppressLint({"RecyclerView"}) int i7) throws IOException {
            musicViewHolder.pos = i7;
            AudioInfo audioInfo = this.infoList.get(i7);
            musicViewHolder.tv_title.setText(audioInfo.getTitle());
            musicViewHolder.tv_artist.setText(audioInfo.getArtist());
            musicViewHolder.tv_title.setTextAlignment(5);
            musicViewHolder.tv_artist.setTextAlignment(5);
            musicViewHolder.tv_artist.setVisibility(0);
            byte[] albumThumbnail = MusicUtils.INSTANCE.getAlbumThumbnail(audioInfo.getPath());
            Glide.with(LocalMusicLayer.this.getContext()).asBitmap().load(albumThumbnail).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop().placeholder(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_cdcover_default).error(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_cdcover_default).diskCacheStrategy(DiskCacheStrategy.ALL)).into(new GlideRoundImageViewTarget(musicViewHolder.ivCover, LocalMusicLayer.this.getResources().getDimensionPixelSize(net.easyconn.carman.theme.dark.R.dimen.r_2) / 2, net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_cdcover_default));
            if (!b0.b(LocalMusicLayer.this.getContext(), audioInfo.getPath())) {
                musicViewHolder.tv_title.setTextColor(LocalMusicLayer.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.gray));
            }
            if (i7 != this.playingPosition) {
                musicViewHolder.tv_title.setTextColor(LocalMusicLayer.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
                musicViewHolder.tv_title.setEllipsize(TextUtils.TruncateAt.END);
                musicViewHolder.tv_artist.setTextColor(LocalMusicLayer.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
            } else {
                musicViewHolder.tv_title.setTextColor(LocalMusicLayer.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
                musicViewHolder.tv_title.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                musicViewHolder.tv_title.setFocusable(true);
                musicViewHolder.tv_artist.setTextColor(LocalMusicLayer.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public MusicViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
            return new MusicViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_spotify_music_info, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        List<AudioInfo> playingList = MusicPlayingManager.get().getLocalMusicPlaying().getPlayingList();
        this.musicList = playingList;
        if (playingList == null || playingList.isEmpty()) {
            L.d(TAG(), "musicList is empty");
            this.isPlayerArivable = false;
            this.vLocalList.setVisibility(8);
            this.vNoData.setVisibility(0);
            return;
        }
        this.isPlayerArivable = true;
        MusicAdapter musicAdapter = new MusicAdapter();
        this.playingListAdapter = musicAdapter;
        musicAdapter.setInfoList(this.musicList);
        this.vLocalList.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.vLocalList.setAdapter(this.playingListAdapter);
        this.playingListAdapter.setListener(this);
        MusicPlayingManager.get().getLocalMusicPlaying().registerCallBack(this);
        this.playingListAdapter.setPlayingPosition(MusicPlayingManager.get().getLocalMusicPlaying().getPlayingPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$0(View view) {
        net.easyconn.carman.common.base.mirror.h.f().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        if (this.isPlayerArivable) {
            net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
        } else {
            v.e(net.easyconn.carman.common.R.string.nothing_can_play);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(boolean z6) {
        if (!z6) {
            this.isPlayerArivable = false;
            return;
        }
        if (MusicPlayingManager.get().getLocalMusicPlaying() == null) {
            MusicPlayingManager.get().initContext(getContext());
        }
        List<AudioInfo> playingList = MusicPlayingManager.get().getLocalMusicPlaying().getPlayingList();
        this.musicList = playingList;
        if (playingList == null || playingList.isEmpty()) {
            SpUtil.put(getContext(), "which_music", MusicConstant.LOCAL_MUSIC);
            MusicUtils.INSTANCE.refreshMusicList(getContext(), new AnonymousClass1());
        } else {
            initData();
            MusicUtils.INSTANCE.refreshMusicList(getContext(), new AnonymousClass2(System.currentTimeMillis()));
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
        i1.onAction(NewMotion.LOCAL_MUSIC_TIME.value, map);
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return TAG;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_local_music;
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void isCollected(@NonNull String str, boolean z6) {
    }

    @Override // net.easyconn.carman.music.callback.IPlayingListItemListener
    public void itemClick(@NonNull AudioInfo audioInfo, int i7) {
        MusicPlayingManager.get().setAudioSource(MusicConstant.LOCAL_MUSIC);
        this.vTitleView.t(true);
        MusicPlayingManager.get().getSpotifyMusicPlaying().pause("play local music");
        if (MusicPlayingManager.get().getLocalMusicPlaying().getPlayingPosition() != i7) {
            MusicPlayingManager.get().getLocalMusicPlaying().play(audioInfo);
            net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
        } else {
            MusicPlayingManager.get().getLocalMusicPlaying().resume(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
            net.easyconn.carman.common.base.mirror.h.f().a(new MusicPlayerLayer());
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(@NonNull View view) {
        super.onCreate(view);
        this.starTime = System.currentTimeMillis();
        LayerLargeTitleView layerLargeTitleView = (LayerLargeTitleView) view.findViewById(R.id.title_view);
        this.vTitleView = layerLargeTitleView;
        layerLargeTitleView.setvBackClickListener(new net.easyconn.carman.common.base.mirror.b0() { // from class: net.easyconn.carman.music.layer.a
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view2) {
                LocalMusicLayer.lambda$onCreate$0(view2);
            }
        });
        this.vTitleView.setOnTitleActionClickListener(new net.easyconn.carman.common.base.mirror.b0() { // from class: net.easyconn.carman.music.layer.b
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view2) {
                this.f56270a.lambda$onCreate$1(view2);
            }
        });
        this.vLocalList = (RecyclerView) view.findViewById(R.id.local_list);
        this.vNoData = (TextView) view.findViewById(R.id.tv_no_data);
        PermissionCheck.startCheckPermission(16, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.music.layer.c
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                this.f56271b.lambda$onCreate$2(z6);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        uAction();
        super.onDestroy();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        this.vTitleView.t(TextUtils.equals(MusicPlayingManager.get().getAudioSource(), MusicConstant.LOCAL_MUSIC));
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingBegin(@NonNull AudioInfo audioInfo) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingLength(long j7) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingModel(@NonNull PlayModel playModel) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPause(boolean z6) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingPosition(int i7) {
        this.playingListAdapter.setPlayingPosition(i7);
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingProgress(long j7, long j8) {
    }

    @Override // net.easyconn.carman.music.callback.PlayingCallBack
    public void playingResume() {
    }
}
