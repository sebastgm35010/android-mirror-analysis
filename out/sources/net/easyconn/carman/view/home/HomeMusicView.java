package net.easyconn.carman.view.home;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import l2.e;
import l2.j;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.system.dialog.impl.WhichAppDialog;
import net.easyconn.carman.utils.BaseHelper;
import net.easyconn.carman.utils.MusicHelper;
import net.easyconn.carman.utils.MusicUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.SpeechUtils;

/* JADX INFO: loaded from: classes8.dex */
public class HomeMusicView extends RelativeLayout implements x1.b {
    private static final String TAG = "HomeMusicView";
    private RelativeLayout home_music_new;
    private ImageView iv_cover;
    private ImageView iv_cover_default;
    private Context mContext;
    private f mSingleClickListener;
    private RelativeLayout rl_cover;
    private RelativeLayout rl_cover_default;
    private RelativeLayout rl_next;
    private RelativeLayout rl_play;
    private RelativeLayout rl_splitter1;
    private View rootView;
    private TextView tv_audio_name;
    private int value;

    class a implements WhichAppDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhichAppDialog f58296a;

        a(WhichAppDialog whichAppDialog) {
            this.f58296a = whichAppDialog;
        }

        @Override // net.easyconn.carman.system.dialog.impl.WhichAppDialog.d
        public void a(PackageInfo packageInfo) {
            this.f58296a.dismiss();
            SpeechUtils.getInstance().openMusic(HomeMusicView.this.mContext, packageInfo.packageName, false);
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MusicPlayingManager.get().getMusicPlaying() == null) {
                MusicPlayingManager.get().initContext(HomeMusicView.this.mContext);
            }
            int id = view.getId();
            if (id == R.id.rl_play) {
                String string = SpUtil.getString(HomeMusicView.this.mContext, "which_music", MusicConstant.LOCAL_MUSIC);
                if (TextUtils.isEmpty(string)) {
                    HomeMusicView.this.showMusicSelectDialog();
                    return;
                }
                if (MusicConstant.LOCAL_MUSIC.equalsIgnoreCase(string)) {
                    List<AudioInfo> playingList = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
                    if (playingList == null || playingList.size() == 0) {
                        HomeMusicView.this.showMusicNoticeDialog();
                        return;
                    } else {
                        MusicPlayingManager.get().getMusicPlaying().playPauseOrResume(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
                        return;
                    }
                }
                if (BaseHelper.isAppInstalled(HomeMusicView.this.mContext, string)) {
                    if (SpeechUtils.getInstance().isPackageStarted(string)) {
                        MusicUtils.playOrPause();
                        return;
                    } else {
                        SpeechUtils.getInstance().openMusic(HomeMusicView.this.mContext, string, true);
                        return;
                    }
                }
                List<AudioInfo> playingList2 = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
                if (playingList2 == null || playingList2.size() == 0) {
                    HomeMusicView.this.showMusicNoticeDialog();
                    return;
                } else {
                    MusicPlayingManager.get().getMusicPlaying().playPauseOrResume(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
                    return;
                }
            }
            if (id != R.id.rl_next) {
                if (id == R.id.rl_cover) {
                    HomeMusicView.this.homeClick();
                    return;
                }
                return;
            }
            String string2 = SpUtil.getString(HomeMusicView.this.mContext, "which_music", MusicConstant.LOCAL_MUSIC);
            if (TextUtils.isEmpty(string2)) {
                HomeMusicView.this.showMusicSelectDialog();
                return;
            }
            if (MusicConstant.LOCAL_MUSIC.equalsIgnoreCase(string2)) {
                List<AudioInfo> playingList3 = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
                if (playingList3 == null || playingList3.size() == 0) {
                    HomeMusicView.this.showMusicNoticeDialog();
                    return;
                } else {
                    MusicPlayingManager.get().getMusicPlaying().playNext(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
                    return;
                }
            }
            if (BaseHelper.isAppInstalled(HomeMusicView.this.mContext, string2)) {
                if (SpeechUtils.getInstance().isPackageStarted(string2)) {
                    MusicUtils.playNext();
                    return;
                } else {
                    SpeechUtils.getInstance().openMusic(HomeMusicView.this.mContext, string2, true);
                    return;
                }
            }
            List<AudioInfo> playingList4 = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
            if (playingList4 == null || playingList4.size() == 0) {
                HomeMusicView.this.showMusicNoticeDialog();
            } else {
                MusicPlayingManager.get().getMusicPlaying().playNext(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
            }
        }
    }

    public HomeMusicView(Context context) {
        this(context, null);
    }

    private void initOrientation() {
        changetLayout(true);
        this.rl_splitter1.setVisibility(4);
    }

    private void initView() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.view_music_home_new, (ViewGroup) null);
        this.rootView = viewInflate;
        addView(viewInflate);
        int iD = j.c().d(this.mContext);
        this.value = iD;
        if (iD == 1) {
            this.rootView.setBackgroundResource(R.drawable.music_home_view_bg_shape);
        } else {
            this.rootView.setBackgroundColor(0);
        }
        this.home_music_new = (RelativeLayout) this.rootView.findViewById(R.id.home_music_new);
        this.rl_cover = (RelativeLayout) this.rootView.findViewById(R.id.rl_cover);
        this.rl_cover_default = (RelativeLayout) this.rootView.findViewById(R.id.rl_cover_default);
        this.rl_splitter1 = (RelativeLayout) this.rootView.findViewById(R.id.rl_splitter1);
        this.rl_play = (RelativeLayout) this.rootView.findViewById(R.id.rl_play);
        this.rl_next = (RelativeLayout) this.rootView.findViewById(R.id.rl_next);
        this.iv_cover_default = (ImageView) this.rootView.findViewById(R.id.iv_cover_default);
        this.iv_cover = (ImageView) this.rootView.findViewById(R.id.iv_cover);
        this.tv_audio_name = (TextView) this.rootView.findViewById(R.id.tv_audio_name);
        this.rl_cover.setOnClickListener(this.mSingleClickListener);
        this.rl_play.setOnClickListener(this.mSingleClickListener);
        this.rl_next.setOnClickListener(this.mSingleClickListener);
        initOrientation();
        j.c().g(this.mContext, this);
    }

    private void setCornerBackground(int i7) {
        if (OrientationManager.get().isLand(this.mContext)) {
            if (i7 == 1) {
                this.rl_cover.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part1_bg);
                this.rl_play.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part2_bg);
                this.rl_next.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part3_bg);
                return;
            } else {
                this.rl_cover.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part1_night_bg);
                this.rl_play.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part2_night_bg);
                this.rl_next.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part3_night_bg);
                return;
            }
        }
        if (i7 == 1) {
            this.rl_cover.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part1_bg);
            this.rl_play.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part2_bg);
            this.rl_next.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part3_bg);
        } else {
            this.rl_cover.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part1_night_bg);
            this.rl_play.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part2_night_bg);
            this.rl_next.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_port_part3_night_bg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMusicNoticeDialog() {
        e.b(this.mContext, net.easyconn.carman.common.R.string.empty_music_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMusicSelectDialog() {
        ArrayList<PackageInfo> aailableMusic = MusicHelper.getAailableMusic(this.mContext);
        if (aailableMusic == null || aailableMusic.size() <= 0) {
            Context context = this.mContext;
            Toast.makeText(context, context.getString(net.easyconn.carman.common.R.string.no_music_player), 1).show();
            return;
        }
        if (aailableMusic.size() == 1) {
            SpUtil.put(this.mContext, "which_music", aailableMusic.get(0).packageName);
            SpeechUtils.getInstance().openMusic(this.mContext, aailableMusic.get(0).packageName, true);
            return;
        }
        WhichAppDialog whichAppDialog = (WhichAppDialog) net.easyconn.carman.common.dialog.c.a(WhichAppDialog.class);
        whichAppDialog.setPackageInfos(aailableMusic);
        whichAppDialog.setTitle(net.easyconn.carman.common.R.string.which_music_title);
        whichAppDialog.setListner(new a(whichAppDialog));
        if (whichAppDialog.isShowing()) {
            return;
        }
        whichAppDialog.show();
    }

    public void changetLayout(boolean z6) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.home_music_new.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.rl_cover.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.iv_cover.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.rl_play.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.rl_next.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.rl_splitter1.getLayoutParams();
        layoutParams.width = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x600);
        layoutParams.height = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x440);
        layoutParams2.width = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x438);
        layoutParams2.height = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x440);
        layoutParams4.width = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x162);
        layoutParams4.height = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x220);
        layoutParams4.addRule(21);
        layoutParams4.addRule(10);
        layoutParams4.addRule(20, 0);
        layoutParams4.addRule(12, 0);
        layoutParams5.width = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x162);
        layoutParams5.height = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x220);
        layoutParams6.width = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.f54078x2);
        layoutParams6.height = -1;
        layoutParams6.addRule(21);
        layoutParams6.addRule(12, 0);
        this.tv_audio_name.setMaxWidth((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x378));
        this.home_music_new.setLayoutParams(layoutParams);
        this.rl_cover.setLayoutParams(layoutParams2);
        this.iv_cover.setLayoutParams(layoutParams3);
        this.rl_play.setLayoutParams(layoutParams4);
        this.rl_next.setLayoutParams(layoutParams5);
        this.rl_splitter1.setLayoutParams(layoutParams6);
        setCornerBackground(this.value);
    }

    public RelativeLayout getRl_next() {
        return this.rl_next;
    }

    public RelativeLayout getRl_play() {
        return this.rl_play;
    }

    public void homeClick() {
    }

    @Override // x1.b
    public void homeModelChange(int i7) {
        this.value = i7;
        if (i7 == 1) {
            this.rootView.setBackgroundResource(R.drawable.music_home_view_bg_shape);
        } else {
            this.rootView.setBackgroundColor(0);
        }
        setCornerBackground(i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onBleLongClick() {
    }

    public void onBleLongClickPre() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onMiniLeftKey() {
        MusicUtils.playPrev();
    }

    public void onMiniRightKey() {
        MusicUtils.playNext();
    }

    public void orientationChangeLayout(boolean z6) {
        this.value = j.c().d(this.mContext);
        changetLayout(true);
    }

    public void rlPrevClick() {
        String string = SpUtil.getString(this.mContext, "which_music", MusicConstant.LOCAL_MUSIC);
        if (TextUtils.isEmpty(string)) {
            showMusicSelectDialog();
            return;
        }
        if (MusicConstant.LOCAL_MUSIC.equalsIgnoreCase(string)) {
            List<AudioInfo> playingList = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
            if (playingList == null || playingList.size() == 0) {
                showMusicNoticeDialog();
                return;
            } else {
                MusicPlayingManager.get().getMusicPlaying().playPrev(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
                return;
            }
        }
        if (BaseHelper.isAppInstalled(this.mContext, string)) {
            if (SpeechUtils.getInstance().isPackageStarted(string)) {
                MusicUtils.playPrev();
                return;
            } else {
                SpeechUtils.getInstance().openMusic(this.mContext, string, true);
                return;
            }
        }
        List<AudioInfo> playingList2 = MusicPlayingManager.get().getMusicPlaying().getPlayingList();
        if (playingList2 == null || playingList2.size() == 0) {
            showMusicNoticeDialog();
        } else {
            MusicPlayingManager.get().getMusicPlaying().playPrev(MusicPlayerStatusManager.STATUS_CHANGE_BTN_CLICK);
        }
    }

    public HomeMusicView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeMusicView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mSingleClickListener = new b();
        this.mContext = context;
        initView();
    }
}
