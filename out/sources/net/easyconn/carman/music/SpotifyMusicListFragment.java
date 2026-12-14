package net.easyconn.carman.music;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.spotify.android.appremote.api.ContentApi;
import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.ListItems;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.music.view.SpotifyListPage;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifyMusicListFragment extends BaseFragment {
    private static final String INSPIRED_BY_RECENT = "spotify:space_item:partner-recommendations:inspired-by-recent-playlists[0]";
    private static final String RECENTLY_PLAYED = "spotify:space_item:partner-recommendations:partner-recently-played-v2";
    public static final String TAG = "SpotifyMusicListFragment";
    private MyPagerAdapter adapter;
    private ArrayList<SpotifySubFragment> fragments = new ArrayList<>();
    private ArrayList<ArrayList<ListItem>> subListPages = new ArrayList<>();
    private RadioGroup tabTitle;
    private ViewPager2 viewPager;

    class MyPagerAdapter extends RecyclerView.Adapter<VH> {

        class VH extends RecyclerView.ViewHolder {
            SpotifyListPage spotifySubListPage;

            public VH(View view) {
                super(view);
                this.spotifySubListPage = (SpotifyListPage) view.findViewById(R.id.page_content);
            }
        }

        MyPagerAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (SpotifyMusicListFragment.this.subListPages == null) {
                return 0;
            }
            return SpotifyMusicListFragment.this.subListPages.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull VH vh, int i7) {
            vh.spotifySubListPage.setItem((List) SpotifyMusicListFragment.this.subListPages.get(i7));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
            View viewInflate = View.inflate(SpotifyMusicListFragment.this.getContext(), R.layout.item_page_view, null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return new VH(viewInflate);
        }
    }

    private void initData() {
        this.fragments.clear();
        SpotifyMusicManager.getInstance(getContext()).getSpotifyAppRemote(new SpotifyMusicManager.OnSpotifyConnectedListener() { // from class: net.easyconn.carman.music.f
            @Override // net.easyconn.carman.music.SpotifyMusicManager.OnSpotifyConnectedListener
            public final void onSpotifyConnected(SpotifyAppRemote spotifyAppRemote, boolean z6) {
                this.f56260a.lambda$initData$1(spotifyAppRemote, z6);
            }
        });
    }

    private void initView(View view) {
        this.viewPager = (ViewPager2) view.findViewById(R.id.container);
        this.tabTitle = (RadioGroup) view.findViewById(R.id.tab_title);
        initData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleData$2(RadioGroup radioGroup, int i7) {
        int i8;
        if (i7 == R.id.recently) {
            i8 = 0;
        } else {
            i8 = i7 == R.id.inspired ? 1 : 2;
        }
        this.viewPager.setCurrentItem(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$1(SpotifyAppRemote spotifyAppRemote, boolean z6) {
        spotifyAppRemote.getContentApi().getRecommendedContentItems(ContentApi.ContentType.DEFAULT).setResultCallback(new CallResult.ResultCallback() { // from class: net.easyconn.carman.music.e
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public final void onResult(Object obj) {
                this.f56259a.lambda$initData$0((ListItems) obj);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: handleData, reason: merged with bridge method [inline-methods] */
    public void lambda$initData$0(ListItems listItems) {
        for (ListItem listItem : listItems.items) {
            if (RECENTLY_PLAYED.equals(listItem.id)) {
                SpotifySubFragment spotifySubFragment = new SpotifySubFragment();
                spotifySubFragment.setData(listItem);
                spotifySubFragment.setTitle("最近播放");
                this.fragments.add(spotifySubFragment);
            }
            if (INSPIRED_BY_RECENT.equals(listItem.id)) {
                SpotifySubFragment spotifySubFragment2 = new SpotifySubFragment();
                spotifySubFragment2.setData(listItem);
                spotifySubFragment2.setTitle("猜你喜欢");
                this.fragments.add(spotifySubFragment2);
            }
        }
        MyPagerAdapter myPagerAdapter = new MyPagerAdapter();
        this.adapter = myPagerAdapter;
        this.viewPager.setAdapter(myPagerAdapter);
        this.tabTitle.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: net.easyconn.carman.music.g
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i7) {
                this.f56261b.lambda$handleData$2(radioGroup, i7);
            }
        });
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: net.easyconn.carman.music.SpotifyMusicListFragment.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i7) {
                SpotifyMusicListFragment.this.tabTitle.check(SpotifyMusicListFragment.this.tabTitle.getChildAt(i7).getId());
                super.onPageSelected(i7);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = View.inflate(getContext(), R.layout.fragment_spotify_music_list, null);
        initView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
