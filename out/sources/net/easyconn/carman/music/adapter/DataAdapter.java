package net.easyconn.carman.music.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.types.Image;
import com.spotify.protocol.types.ListItem;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.j;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.R;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.music.layer.SpotifySubListLayer;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.music.utils.ImageCacheManager;

/* JADX INFO: loaded from: classes7.dex */
public class DataAdapter extends RecyclerView.Adapter<VH> {
    private final Context context;
    private OnItemSelectListener listener;
    private SpotifyAppRemote mRemote;
    SpotifyMusicManager.OnSpotifyConnectedListener spotifyConnectedListener = new SpotifyMusicManager.OnSpotifyConnectedListener() { // from class: net.easyconn.carman.music.adapter.DataAdapter.1
        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onConnectFailure() {
            DataAdapter.this.mRemote = null;
        }

        @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
        public void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
            DataAdapter.this.mRemote = spotifyAppRemote;
        }
    };
    private final List<ListItem> listItems = new ArrayList();

    public interface OnItemSelectListener {
        void onItemSelect(ListItem listItem, int i7);
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView vCover;
        ImageView vHasSub;
        View vItemView;
        TextView vSub_title;
        TextView vTitle;

        public VH(@NonNull View view) {
            super(view);
            this.vItemView = view;
            this.vCover = (ImageView) view.findViewById(R.id.cover);
            this.vTitle = (TextView) view.findViewById(R.id.title);
            this.vSub_title = (TextView) view.findViewById(R.id.sub_title);
            this.vHasSub = (ImageView) view.findViewById(R.id.hasSub);
        }
    }

    public DataAdapter(Context context) {
        this.context = context;
        SpotifyMusicManager.getInstance(context).getSpotifyAppRemote(this.spotifyConnectedListener);
    }

    public static boolean isPlayable(ListItem listItem) {
        String str;
        if (listItem == null || !listItem.playable || (str = listItem.uri) == null) {
            return false;
        }
        return str.startsWith("spotify:track");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addListItems$0(List list) {
        this.listItems.clear();
        this.listItems.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(VH vh, int i7, Bitmap bitmap) {
        if (vh.vCover.getTag() == null) {
            vh.vCover.setImageBitmap(bitmap);
        }
        ImageCacheManager.getInstance().put(this.listItems.get(i7).id, bitmap);
    }

    public void addListItems(final List<ListItem> list) {
        j.p(new Runnable() { // from class: net.easyconn.carman.music.adapter.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f56254b.lambda$addListItems$0(list);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ListItem> list = this.listItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<ListItem> getListItems() {
        return this.listItems;
    }

    public void setListener(OnItemSelectListener onItemSelectListener) {
        this.listener = onItemSelectListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final VH vh, final int i7) {
        vh.vTitle.setText(this.listItems.get(i7).title);
        vh.vSub_title.setText(this.listItems.get(i7).subtitle);
        vh.vItemView.setTag(Integer.valueOf(i7));
        if (SpotifySubListLayer.PLAY_ALL.equals(this.listItems.get(i7).id)) {
            vh.vCover.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_title_ic_playall_normal);
            vh.vSub_title.setVisibility(8);
            vh.vHasSub.setVisibility(4);
        } else {
            Bitmap bitmap = ImageCacheManager.getInstance().get(this.listItems.get(i7).id);
            if (bitmap != null || this.mRemote == null) {
                vh.vCover.setTag(bitmap);
                vh.vCover.setImageBitmap(bitmap);
            } else {
                vh.vCover.setTag(null);
                vh.vCover.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_music_cdcover_default);
                this.mRemote.getImagesApi().getImage(this.listItems.get(i7).imageUri, Image.Dimension.MEDIUM).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.adapter.a
                    @Override // com.spotify.protocol.client.CallResult.ResultCallback
                    public final void onResult(Object obj) {
                        this.f56251a.lambda$onBindViewHolder$1(vh, i7, (Bitmap) obj);
                    }
                });
            }
            vh.vSub_title.setVisibility(0);
            vh.vHasSub.setVisibility(isPlayable(this.listItems.get(i7)) ? 4 : 0);
        }
        AudioInfo playingInfo = MusicPlayingManager.get().getSpotifyMusicPlaying().getPlayingInfo();
        if (playingInfo == null || !TextUtils.equals(playingInfo.getPath(), this.listItems.get(i7).id)) {
            vh.vTitle.setTextColor(this.context.getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
            vh.vSub_title.setTextColor(this.context.getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
        } else {
            vh.vTitle.setTextColor(this.context.getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
            vh.vSub_title.setTextColor(this.context.getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
        }
        vh.vTitle.setTextAlignment(5);
        vh.vSub_title.setTextAlignment(5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_spotify_music_info, viewGroup, false);
        viewInflate.setOnClickListener(new f() { // from class: net.easyconn.carman.music.adapter.DataAdapter.2
            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                int iIntValue = ((Integer) view.getTag()).intValue();
                ListItem listItem = (ListItem) DataAdapter.this.listItems.get(iIntValue);
                if (DataAdapter.this.listener == null || listItem == null) {
                    return;
                }
                DataAdapter.this.listener.onItemSelect(listItem, iIntValue);
            }
        });
        return new VH(viewInflate);
    }
}
