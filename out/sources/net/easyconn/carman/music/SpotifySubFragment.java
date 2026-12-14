package net.easyconn.carman.music;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.ListItems;
import net.easyconn.carman.common.base.BaseFragment;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifySubFragment extends BaseFragment {
    public static final String TAG = "SpotifySubFragment";
    private DataAdapter adapter;
    private ListItem data;
    private RecyclerView mDataList;
    private String title;

    class DataAdapter extends RecyclerView.Adapter<VH> {
        private ListItems listItems;

        DataAdapter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onBindViewHolder$0(VH vh, Bitmap bitmap) {
            vh.cover.setImageBitmap(bitmap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$1(int i7, final VH vh, SpotifyAppRemote spotifyAppRemote, boolean z6) {
            spotifyAppRemote.getImagesApi().getImage(this.listItems.items[i7].imageUri).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.j
                @Override // com.spotify.protocol.client.CallResult.ResultCallback
                public final void onResult(Object obj) {
                    SpotifySubFragment.DataAdapter.lambda$onBindViewHolder$0(vh, (Bitmap) obj);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            ListItems listItems = this.listItems;
            if (listItems == null) {
                return 0;
            }
            return listItems.items.length;
        }

        public ListItems getListItems() {
            return this.listItems;
        }

        public void setListItems(ListItems listItems) {
            this.listItems = listItems;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull final VH vh, final int i7) {
            vh.title.setText(this.listItems.items[i7].title);
            SpotifyMusicManager.getInstance(SpotifySubFragment.this.getContext()).getSpotifyAppRemote(new SpotifyMusicManager.OnSpotifyConnectedListener() { // from class: net.easyconn.carman.music.k
                @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
                public final void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
                    this.f56267a.lambda$onBindViewHolder$1(i7, vh, spotifyAppRemote, z6);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
            return SpotifySubFragment.this.new VH(View.inflate(SpotifySubFragment.this.getContext(), R.layout.item_spotify_music_info, null));
        }
    }

    class VH extends RecyclerView.ViewHolder {
        ImageView cover;
        TextView title;

        public VH(View view) {
            super(view);
            this.cover = (ImageView) view.findViewById(R.id.cover);
            this.title = (TextView) view.findViewById(R.id.title);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(SpotifyAppRemote spotifyAppRemote, boolean z6) {
        SpotifyAppRemoteApi.getInstance().getChildrenOfItem(spotifyAppRemote, this.data, 200, 0, new SpotifyAppRemoteApi.ResultCallback<ListItems>() { // from class: net.easyconn.carman.music.SpotifySubFragment.1
            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onError(Throwable th) {
            }

            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onTimeout() {
            }

            @Override // net.easyconn.carman.music.SpotifyAppRemoteApi.ResultCallback
            public void onResult(ListItems listItems) {
                SpotifySubFragment.this.adapter.setListItems(listItems);
            }
        });
    }

    public ListItem getData() {
        return this.data;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return this.title;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = View.inflate(getContext(), R.layout.fragment_spotify_sub, null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.content);
        this.mDataList = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        DataAdapter dataAdapter = new DataAdapter();
        this.adapter = dataAdapter;
        this.mDataList.setAdapter(dataAdapter);
        SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(new SpotifyMusicManager.OnSpotifyConnectedListener() { // from class: net.easyconn.carman.music.i
            @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
            public final void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
                this.f56265a.lambda$onCreateView$0(spotifyAppRemote, z6);
            }
        });
        return viewInflate;
    }

    public void setData(ListItem listItem) {
        this.data = listItem;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
