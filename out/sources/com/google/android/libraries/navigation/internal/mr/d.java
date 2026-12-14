package com.google.android.libraries.navigation.internal.mr;

import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.libraries.navigation.internal.mk.ax;
import com.google.android.libraries.navigation.internal.mk.bs;
import com.google.android.libraries.navigation.internal.mk.bu;
import com.google.android.libraries.navigation.internal.mk.cf;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.x;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.mk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ax f29034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f29035b = new l();

    public d(ax axVar) {
        this.f29034a = axVar;
    }

    public static void c(RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        recyclerView.setAdapter(adapter);
        m.a(recyclerView).b(adapter);
    }

    private static void d(List list, n nVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nVar.f29042a.f((bu) it.next());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.a, com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        boolean z6 = cwVar instanceof b;
        View view = ckVar.f28817c;
        n nVar = null;
        if (!z6) {
            if (!(cwVar instanceof com.google.android.libraries.navigation.internal.mk.e)) {
                return false;
            }
            int iOrdinal = ((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal();
            if (iOrdinal == 31) {
                if (!(view instanceof RecyclerView) || !(obj instanceof Boolean)) {
                    return false;
                }
                ((RecyclerView) view).setClipToPadding(((Boolean) obj).booleanValue());
                return true;
            }
            if (iOrdinal == 97) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!(layoutParams instanceof Toolbar.LayoutParams) || !(obj instanceof Integer)) {
                    return false;
                }
                ((Toolbar.LayoutParams) layoutParams).gravity = ((Integer) obj).intValue();
                view.setLayoutParams(layoutParams);
                return true;
            }
            if (iOrdinal != 114) {
                if ((iOrdinal == 176 || iOrdinal == 170 || iOrdinal == 171 || iOrdinal == 173 || iOrdinal == 174) && cf.f28811a && (view instanceof CardView)) {
                    throw new IllegalArgumentException("Cannot apply padding to a CardView. Use contentPadding instead. See https://developer.android.com/reference/android/support/v7/widget/CardView.html");
                }
                return false;
            }
            if (!(view instanceof RecyclerView)) {
                return false;
            }
            RecyclerView recyclerView = (RecyclerView) view;
            if (obj instanceof RecyclerView.Adapter) {
                c(recyclerView, (RecyclerView.Adapter) obj);
                if (obj instanceof n) {
                    nVar = (n) obj;
                }
            } else {
                if (!(obj instanceof bs)) {
                    return false;
                }
                cr crVarL = this.f29034a.l();
                bs bsVar = (bs) obj;
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter instanceof n) {
                    nVar = (n) adapter;
                    boolean z7 = bsVar.f28799a;
                    nVar.c();
                    d(bsVar.f28800b, nVar);
                    nVar.notifyDataSetChanged();
                } else {
                    List list = bsVar.f28800b;
                    nVar = new n(crVarL);
                    d(list, nVar);
                    c(recyclerView, nVar);
                }
            }
            if (nVar == null) {
                return true;
            }
            recyclerView.setRecycledViewPool(new i(this.f29034a.l(), nVar));
            return true;
        }
        switch ((b) cwVar) {
            case AUTO_SIZE_CONFIG:
                if (!(view instanceof TextView)) {
                    return false;
                }
                if (obj instanceof com.google.android.libraries.navigation.internal.mt.b) {
                    throw null;
                }
                if (!(obj instanceof com.google.android.libraries.navigation.internal.mt.a)) {
                    return false;
                }
                throw null;
            case BACKGROUND_TINT_LIST:
                ViewCompat.setBackgroundTintList(view, com.google.android.libraries.navigation.internal.mk.m.b(obj, view));
                return true;
            case BUTTON_TINT_LIST:
                if (!(view instanceof CompoundButton)) {
                    return false;
                }
                CompoundButtonCompat.setButtonTintList((CompoundButton) view, com.google.android.libraries.navigation.internal.mk.m.b(obj, view));
                return true;
            case CARD_BACKGROUND_COLOR:
                if (!(view instanceof CardView)) {
                    return false;
                }
                CardView cardView = (CardView) view;
                if (obj == null) {
                    cardView.setCardBackgroundColor(0);
                    return true;
                }
                if (obj instanceof x) {
                    cardView.setCardBackgroundColor(((x) obj).c(view.getContext()));
                    return true;
                }
                if (!(obj instanceof Integer)) {
                    return false;
                }
                cardView.setCardBackgroundColor(((Integer) obj).intValue());
                return true;
            case CARD_CORNER_RADIUS:
                if (!(obj instanceof ap) || !(view instanceof CardView)) {
                    return false;
                }
                ((CardView) view).setRadius(((ap) obj).a(view.getContext()));
                return true;
            case CARD_ELEVATION:
                if (!(obj instanceof ap) || !(view instanceof CardView)) {
                    return false;
                }
                ((CardView) view).setCardElevation(((ap) obj).a(view.getContext()));
                return true;
            case CONTENT_PADDING:
                if (!(view instanceof CardView)) {
                    return false;
                }
                int iA = com.google.android.libraries.navigation.internal.mk.m.a(obj, view);
                ((CardView) view).setContentPadding(iA, iA, iA, iA);
                return true;
            case CONTENT_PADDING_BOTTOM:
                if (!(view instanceof CardView)) {
                    return false;
                }
                int iA2 = com.google.android.libraries.navigation.internal.mk.m.a(obj, view);
                CardView cardView2 = (CardView) view;
                cardView2.setContentPadding(cardView2.getContentPaddingLeft(), cardView2.getContentPaddingTop(), cardView2.getContentPaddingRight(), iA2);
                return true;
            case CONTENT_PADDING_LEFT:
                if (!(view instanceof CardView)) {
                    return false;
                }
                int iA3 = com.google.android.libraries.navigation.internal.mk.m.a(obj, view);
                CardView cardView3 = (CardView) view;
                cardView3.setContentPadding(iA3, cardView3.getContentPaddingTop(), cardView3.getContentPaddingRight(), cardView3.getContentPaddingBottom());
                return true;
            case CONTENT_PADDING_RIGHT:
                if (!(view instanceof CardView)) {
                    return false;
                }
                int iA4 = com.google.android.libraries.navigation.internal.mk.m.a(obj, view);
                CardView cardView4 = (CardView) view;
                cardView4.setContentPadding(cardView4.getContentPaddingLeft(), cardView4.getContentPaddingTop(), iA4, cardView4.getContentPaddingBottom());
                return true;
            case CONTENT_PADDING_TOP:
                if (!(view instanceof CardView)) {
                    return false;
                }
                int iA5 = com.google.android.libraries.navigation.internal.mk.m.a(obj, view);
                CardView cardView5 = (CardView) view;
                cardView5.setContentPadding(cardView5.getContentPaddingLeft(), iA5, cardView5.getContentPaddingRight(), cardView5.getContentPaddingBottom());
                return true;
            case HAS_FIXED_SIZE:
                if (!(obj instanceof Boolean) || !(view instanceof RecyclerView)) {
                    return false;
                }
                ((RecyclerView) view).setHasFixedSize(((Boolean) obj).booleanValue());
                return true;
            case ITEM_ANIMATOR:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof RecyclerView.ItemAnimator)) {
                    return false;
                }
                ((RecyclerView) view).setItemAnimator((RecyclerView.ItemAnimator) obj);
                return true;
            case ITEM_DECORATION:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof RecyclerView.ItemDecoration)) {
                    return false;
                }
                RecyclerView.ItemDecoration itemDecoration = (RecyclerView.ItemDecoration) view.getTag(2131361933);
                RecyclerView.ItemDecoration itemDecoration2 = (RecyclerView.ItemDecoration) obj;
                if (itemDecoration != null) {
                    ((RecyclerView) view).removeItemDecoration(itemDecoration);
                }
                if (itemDecoration2 != null) {
                    ((RecyclerView) view).addItemDecoration(itemDecoration2);
                }
                view.setTag(2131361933, itemDecoration2);
                return true;
            case ITEM_TOUCH_HELPER:
                if (!(view instanceof RecyclerView) || !(obj instanceof ItemTouchHelper)) {
                    return false;
                }
                ((ItemTouchHelper) obj).attachToRecyclerView((RecyclerView) view);
                return true;
            case LAYOUT_MANAGER:
                if (!(obj instanceof h) || !(view instanceof RecyclerView)) {
                    return false;
                }
                Object obj2 = (Integer) view.getTag(2131361934);
                Object objValueOf = Integer.valueOf(obj.hashCode());
                if (objValueOf.equals(obj2)) {
                    return true;
                }
                view.setTag(2131361934, objValueOf);
                ((RecyclerView) view).setLayoutManager(((h) obj).a(view.getContext()));
                return true;
            case MAX_CARD_ELEVATION:
                if (!(obj instanceof ap) || !(view instanceof CardView)) {
                    return false;
                }
                ((CardView) view).setMaxCardElevation(((ap) obj).a(view.getContext()));
                return true;
            case ON_ITEM_TOUCH_LISTENER:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof RecyclerView.OnItemTouchListener)) {
                    return false;
                }
                m mVarA = m.a((RecyclerView) view);
                RecyclerView.OnItemTouchListener onItemTouchListener = (RecyclerView.OnItemTouchListener) obj;
                RecyclerView.OnItemTouchListener onItemTouchListener2 = mVarA.f29039b;
                if (onItemTouchListener2 != null) {
                    mVarA.f29038a.removeOnItemTouchListener(onItemTouchListener2);
                }
                if (onItemTouchListener != null) {
                    mVarA.f29038a.addOnItemTouchListener(onItemTouchListener);
                }
                mVarA.f29039b = onItemTouchListener;
                return true;
            case ON_SCROLL_LISTENER:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof RecyclerView.OnScrollListener)) {
                    return false;
                }
                ((RecyclerView) view).setOnScrollListener((RecyclerView.OnScrollListener) obj);
                return true;
            case ON_VIEW_ATTACHED_TO_WINDOW:
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof m)) {
                    return false;
                }
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                m.a((RecyclerView) view).f29040c = (m) obj;
                return true;
            case ON_VIEW_DETACHED_FROM_WINDOW:
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof m)) {
                    return false;
                }
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                m.a((RecyclerView) view).f29041d = (m) obj;
                return true;
            case ORIENTATION:
                if (!(obj instanceof Integer) || !(view instanceof RecyclerView)) {
                    return false;
                }
                RecyclerView.LayoutManager layoutManager = ((RecyclerView) view).getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager)) {
                    return false;
                }
                ((LinearLayoutManager) layoutManager).setOrientation(((Integer) obj).intValue());
                return true;
            case PREVENT_CORNER_OVERLAP:
                if (!(obj instanceof Boolean) || !(view instanceof CardView)) {
                    return false;
                }
                ((CardView) view).setPreventCornerOverlap(((Boolean) obj).booleanValue());
                return true;
            case RECYCLER_LISTENER:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                } else if (!(obj instanceof RecyclerView.RecyclerListener)) {
                    return false;
                }
                ((RecyclerView) view).setRecyclerListener((RecyclerView.RecyclerListener) obj);
                return true;
            case RECYCLER_VIEW_SCROLL_POSITION:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                if (obj == null) {
                    return true;
                }
                if (!(obj instanceof com.google.android.libraries.navigation.internal.ms.a)) {
                    return false;
                }
                RecyclerView recyclerView2 = (RecyclerView) view;
                com.google.android.libraries.navigation.internal.ms.a aVar = (com.google.android.libraries.navigation.internal.ms.a) obj;
                if (!(recyclerView2.getLayoutManager() instanceof LinearLayoutManager)) {
                    throw new IllegalArgumentException("Invalid LayoutManager type. Expected LinearLayoutManager, found ".concat(String.valueOf(recyclerView2.getLayoutManager())));
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iA6 = aVar.a();
                if (iFindFirstVisibleItemPosition == iA6) {
                    return true;
                }
                if (Math.abs(iFindFirstVisibleItemPosition - iA6) > aVar.b()) {
                    linearLayoutManager.scrollToPositionWithOffset(((-Integer.signum(iA6 - iFindFirstVisibleItemPosition)) * aVar.b()) + iA6, 0);
                }
                c cVar = new c(recyclerView2.getContext());
                cVar.setTargetPosition(iA6);
                recyclerView2.getLayoutManager().startSmoothScroll(cVar);
                return true;
            case SNAP_HELPER:
                if (!(obj instanceof k) || !(view instanceof RecyclerView)) {
                    return false;
                }
                RecyclerView recyclerView3 = (RecyclerView) view;
                view.getContext();
                SnapHelper snapHelperA = ((k) obj).a();
                Object tag = recyclerView3.getTag(2131361936);
                SnapHelper snapHelper = tag instanceof SnapHelper ? (SnapHelper) tag : null;
                if (snapHelper != null) {
                    snapHelper.attachToRecyclerView(null);
                }
                if (snapHelperA != null) {
                    snapHelperA.attachToRecyclerView(recyclerView3);
                }
                recyclerView3.setTag(2131361936, snapHelperA);
                return true;
            case SPAN_COUNT:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                RecyclerView.LayoutManager layoutManager2 = ((RecyclerView) view).getLayoutManager();
                if (!(layoutManager2 instanceof GridLayoutManager)) {
                    return false;
                }
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager2;
                if (!(obj instanceof Integer)) {
                    return false;
                }
                Integer num = (Integer) obj;
                if (num.intValue() <= 0) {
                    num = 1;
                }
                gridLayoutManager.setSpanCount(num.intValue());
                return true;
            case SPAN_SIZE_LOOKUP:
                if (!(view instanceof RecyclerView)) {
                    return false;
                }
                RecyclerView.LayoutManager layoutManager3 = ((RecyclerView) view).getLayoutManager();
                if (!(layoutManager3 instanceof GridLayoutManager)) {
                    return false;
                }
                GridLayoutManager gridLayoutManager2 = (GridLayoutManager) layoutManager3;
                if (!(obj instanceof GridLayoutManager.SpanSizeLookup)) {
                    return false;
                }
                gridLayoutManager2.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) obj);
                return true;
            case THUMB_DRAWABLE:
                if (!(view instanceof SwitchCompat)) {
                    return false;
                }
                SwitchCompat switchCompat = (SwitchCompat) view;
                if (obj == null) {
                    switchCompat.setThumbDrawable(null);
                    return true;
                }
                if (!(obj instanceof ah)) {
                    return false;
                }
                switchCompat.setThumbDrawable(((ah) obj).a(switchCompat.getContext()));
                return true;
            case THUMB_TINT_LIST:
                if (!(view instanceof SwitchCompat)) {
                    return false;
                }
                ((SwitchCompat) view).setThumbTintList(obj != null ? com.google.android.libraries.navigation.internal.mk.m.b(obj, view) : null);
                return true;
            case THUMB_TINT_MODE:
                if (!(view instanceof SwitchCompat)) {
                    return false;
                }
                SwitchCompat switchCompat2 = (SwitchCompat) view;
                if (obj == null) {
                    switchCompat2.setThumbTintMode(null);
                    return true;
                }
                if (!(obj instanceof PorterDuff.Mode)) {
                    return false;
                }
                switchCompat2.setThumbTintMode((PorterDuff.Mode) obj);
                return true;
            case TRACK_TINT_LIST:
                if (!(view instanceof SwitchCompat)) {
                    return false;
                }
                ((SwitchCompat) view).setTrackTintList(obj != null ? com.google.android.libraries.navigation.internal.mk.m.b(obj, view) : null);
                return true;
            case TRACK_TINT_MODE:
                if (!(view instanceof SwitchCompat)) {
                    return false;
                }
                SwitchCompat switchCompat3 = (SwitchCompat) view;
                if (obj == null) {
                    switchCompat3.setTrackTintMode(null);
                    return true;
                }
                if (!(obj instanceof PorterDuff.Mode)) {
                    return false;
                }
                switchCompat3.setTrackTintMode((PorterDuff.Mode) obj);
                return true;
            case USE_COMPAT_PADDING:
                if (!(obj instanceof Boolean) || !(view instanceof CardView)) {
                    return false;
                }
                ((CardView) view).setUseCompatPadding(((Boolean) obj).booleanValue());
                return true;
            case SET_FULL_SPAN:
                if (!(obj instanceof Boolean) || !(view.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams)) {
                    return false;
                }
                ((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).setFullSpan(((Boolean) obj).booleanValue());
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.a, com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        boolean z6 = cwVar instanceof com.google.android.libraries.navigation.internal.mk.e;
        View view = ckVar.f28817c;
        if (z6) {
            if (((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal() != 114 || !(view instanceof RecyclerView)) {
                return false;
            }
            RecyclerView recyclerView = (RecyclerView) view;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (!(adapter instanceof n)) {
                return false;
            }
            recyclerView.setAdapter(null);
            ((n) adapter).c();
            return true;
        }
        if (!(cwVar instanceof b) || !(view instanceof RecyclerView)) {
            return false;
        }
        int iOrdinal = ((b) cwVar).ordinal();
        if (iOrdinal == 12) {
            RecyclerView recyclerView2 = (RecyclerView) view;
            if (recyclerView2.getItemAnimator() == null) {
                return false;
            }
            recyclerView2.setItemAnimator(null);
            return true;
        }
        if (iOrdinal == 13) {
            RecyclerView recyclerView3 = (RecyclerView) view;
            RecyclerView.ItemDecoration itemDecoration = (RecyclerView.ItemDecoration) recyclerView3.getTag(2131361933);
            if (itemDecoration == null) {
                return false;
            }
            recyclerView3.removeItemDecoration(itemDecoration);
            recyclerView3.setTag(2131361933, null);
            return true;
        }
        if (iOrdinal != 15) {
            if (iOrdinal != 18) {
                return false;
            }
            ((RecyclerView) view).setOnScrollListener(null);
            return true;
        }
        RecyclerView recyclerView4 = (RecyclerView) view;
        if (recyclerView4.getLayoutManager() == null) {
            return false;
        }
        recyclerView4.setLayoutManager(null);
        recyclerView4.setTag(2131361934, null);
        return true;
    }
}
