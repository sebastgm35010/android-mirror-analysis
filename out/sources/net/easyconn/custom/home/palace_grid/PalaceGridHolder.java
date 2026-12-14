package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public class PalaceGridHolder implements net.easyconn.custom.home.palace_grid.a {
    private static final String TAG = "PalaceGridHolder";

    @NonNull
    private final b mAdapter;

    @Nullable
    private c mLayerActionListener;

    @Nullable
    private Handler mMessageHandler;

    @Nullable
    protected f mPalaceGridClickListener;

    @NonNull
    private final PalaceGridPager pager;

    @NonNull
    private final List<g> palaceGridList = new CopyOnWriteArrayList();

    private class b extends PalaceGridPager.Adapter {
        private b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PalaceGridHolder.this.palaceGridList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i7) {
            return PalaceGridHolder.this.palaceGridList.get(i7);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // android.widget.Adapter
        public View getView(int i7, View view, ViewGroup viewGroup) {
            PalaceGridItem palaceGridItem;
            g gVar = (g) PalaceGridHolder.this.palaceGridList.get(i7);
            if (view != null && (palaceGridItem = (PalaceGridItem) view.getTag(R.id.tag_palace_grid)) != null && palaceGridItem.palaceGrid.equals(gVar)) {
                return view;
            }
            try {
                PalaceGridItem palaceGridItem2 = (PalaceGridItem) gVar.f58540e.getConstructor(Context.class, g.class).newInstance(viewGroup.getContext(), gVar);
                palaceGridItem2.setPalaceGridHolder(PalaceGridHolder.this);
                view = palaceGridItem2.onViewCreate(LayoutInflater.from(viewGroup.getContext()), viewGroup);
                view.setTag(R.id.tag_palace_grid, palaceGridItem2);
                return view;
            } catch (Exception e7) {
                net.easyconn.custom.home.b.f58460a.c(PalaceGridHolder.TAG, e7);
                return view;
            }
        }
    }

    PalaceGridHolder(@NonNull PalaceGridPager palaceGridPager) {
        b bVar = new b();
        this.mAdapter = bVar;
        this.pager = palaceGridPager;
        palaceGridPager.setAdapter(bVar);
    }

    @Override // net.easyconn.custom.home.palace_grid.a
    public void addLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
    }

    public void addPalaceGrid(@NonNull g gVar) {
        addPalaceGrid(this.palaceGridList.size(), gVar);
    }

    public void addPalaceGridList(@NonNull List<g> list) {
        addPalaceGridList(this.palaceGridList.size(), list);
    }

    public int findPositionWithPalaceGrid(@NonNull g gVar) {
        return findPositionWithPalaceGrid(gVar.f58536a);
    }

    public int getCurrentItem() {
        return this.pager.getCurrentItem();
    }

    @Nullable
    Handler getMessageHandler() {
        return this.mMessageHandler;
    }

    public int getPageCount() {
        return this.pager.getPageCount();
    }

    @NonNull
    public List<g> getPalaceGridList() {
        return this.palaceGridList;
    }

    public void movePalaceGrid(@NonNull g gVar, int i7) {
        int iFindPositionWithPalaceGrid = findPositionWithPalaceGrid(gVar);
        if (iFindPositionWithPalaceGrid != -1) {
            movePalaceGrid(iFindPositionWithPalaceGrid, i7);
        }
    }

    public void notifyDataSetChanged() {
    }

    public void release() {
        net.easyconn.custom.home.b.f58460a.a(TAG, "release()");
        this.palaceGridList.clear();
        this.mAdapter.notifyDataSetChanged();
        this.mMessageHandler = null;
    }

    public void removePalaceGrid(@NonNull g gVar) {
        removePalaceGrid(gVar.f58536a);
    }

    @Override // net.easyconn.custom.home.palace_grid.a
    public void replaceAllLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
    }

    @Override // net.easyconn.custom.home.palace_grid.a
    public void replaceLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
    }

    public void sendMessage2AllItem(@NonNull Message message) {
        int childCount = this.pager.getChildCount();
        if (childCount > 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = this.pager.getChildAt(i7);
                if (childAt != null) {
                    Object tag = childAt.getTag(R.id.tag_palace_grid);
                    if (tag instanceof PalaceGridItem) {
                        ((PalaceGridItem) tag).onReceiveMessage(message);
                    }
                }
            }
        }
    }

    public void sendMessage2Item(@NonNull g gVar, @NonNull Message message) {
        sendMessage2Item(gVar.f58536a, message);
    }

    public void setCurrentItem(int i7) {
        this.pager.setCurrentItem(i7);
    }

    public void setHorizontalMinPageOffset(float f7) {
        this.pager.setHorizontalMinPageOffset(f7);
    }

    public void setItemSize(int i7, int i8) {
        setItemSize(i7, i8, 0, 0);
    }

    public void setMessageHandler(@Nullable Handler handler) {
        this.mMessageHandler = handler;
    }

    public void setOnLayerActionListener(@Nullable c cVar) {
    }

    public void setOnLayoutChangedListener(@Nullable d dVar) {
        this.pager.setOnLayoutChangedListener(dVar);
    }

    public void setOnPageChangeListener(@Nullable e eVar) {
        this.pager.setOnPageChangeListener(eVar);
    }

    public void setOnPalaceGridClickListener(@Nullable f fVar) {
    }

    public void addPalaceGrid(int i7, @NonNull g gVar) {
        if (this.palaceGridList.contains(gVar)) {
            return;
        }
        if (i7 < 0 || i7 > this.palaceGridList.size()) {
            net.easyconn.custom.home.b.f58460a.b(TAG, "This position exceeds the length of the PalaceGrid");
        } else {
            this.palaceGridList.add(i7, gVar);
        }
        this.mAdapter.notifyItemInserted(i7);
    }

    public void addPalaceGridList(int i7, @NonNull List<g> list) {
        if (list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (g gVar : list) {
                if (!this.palaceGridList.contains(gVar)) {
                    arrayList.add(gVar);
                }
            }
            if (arrayList.size() > 0) {
                if (i7 < 0 || i7 > this.palaceGridList.size()) {
                    net.easyconn.custom.home.b.f58460a.b(TAG, "This position exceeds the length of the PalaceGrid");
                } else {
                    this.palaceGridList.addAll(i7, arrayList);
                    this.mAdapter.notifyItemRangeInserted(i7, arrayList.size());
                }
            }
        }
    }

    public int findPositionWithPalaceGrid(String str) {
        for (int i7 = 0; i7 < this.palaceGridList.size(); i7++) {
            if (str.equals(this.palaceGridList.get(i7).f58536a)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // net.easyconn.custom.home.palace_grid.a
    public void removePalaceGrid(@NonNull String str) {
        int i7 = 0;
        while (true) {
            if (i7 >= this.palaceGridList.size()) {
                i7 = -1;
                break;
            } else if (this.palaceGridList.get(i7).f58536a.equals(str)) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 != -1) {
            this.palaceGridList.remove(i7);
            this.mAdapter.notifyItemRemoved(i7);
        }
    }

    public void sendMessage2Item(@NonNull String str, @NonNull Message message) {
        View childAt = this.pager.getChildAt(findPositionWithPalaceGrid(str));
        if (childAt != null) {
            Object tag = childAt.getTag(R.id.tag_palace_grid);
            if (tag instanceof PalaceGridItem) {
                ((PalaceGridItem) tag).onReceiveMessage(message);
            }
        }
    }

    public void setItemSize(int i7, int i8, int i9, int i10) {
        this.pager.L(i7, i8, i9, i10);
    }

    public void movePalaceGrid(@NonNull String str, int i7) {
        int iFindPositionWithPalaceGrid = findPositionWithPalaceGrid(str);
        if (iFindPositionWithPalaceGrid != -1) {
            movePalaceGrid(iFindPositionWithPalaceGrid, i7);
        }
    }

    public int findPositionWithPalaceGrid(@NonNull Pattern pattern) {
        for (int i7 = 0; i7 < this.palaceGridList.size(); i7++) {
            if (pattern.matcher(this.palaceGridList.get(i7).f58536a).find()) {
                return i7;
            }
        }
        return -1;
    }

    @Override // net.easyconn.custom.home.palace_grid.a
    public void movePalaceGrid(int i7, int i8) {
        if (i7 != i8) {
            if (i7 >= 0 && i7 < this.palaceGridList.size() && i8 >= 0 && i8 < this.palaceGridList.size()) {
                g gVar = this.palaceGridList.get(i7);
                this.palaceGridList.remove(i7);
                this.palaceGridList.add(i8, gVar);
                this.mAdapter.notifyItemMoved(i7, i8);
                return;
            }
            net.easyconn.custom.home.b.f58460a.b(TAG, "This fromPosition or toPosition exceeds the length of the PalaceGrid");
        }
    }

    public void removePalaceGrid(int i7) {
        if (i7 >= 0 && i7 < this.palaceGridList.size()) {
            this.palaceGridList.remove(i7);
            this.mAdapter.notifyItemRemoved(i7);
        } else {
            net.easyconn.custom.home.b.f58460a.b(TAG, "This position exceeds the length of the PalaceGrid");
        }
    }
}
