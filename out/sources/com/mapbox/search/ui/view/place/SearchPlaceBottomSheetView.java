package com.mapbox.search.ui.view.place;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.geojson.Point;
import com.mapbox.search.ServiceProvider;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.record.FavoriteRecord;
import com.mapbox.search.record.FavoritesDataProvider;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResultType;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.adapter.engines.SearchEntityPresentation;
import com.mapbox.search.ui.utils.SearchBottomSheetBehavior;
import com.mapbox.search.ui.utils.ThemePatcherKt;
import com.mapbox.search.ui.utils.extenstion.BottomSheetBehaviorKt;
import com.mapbox.search.ui.utils.extenstion.TextViewKt;
import com.mapbox.search.ui.utils.format.DistanceFormatter;
import com.mapbox.search.ui.view.CommonSearchViewConfiguration;
import com.mapbox.search.ui.view.SearchSdkFrameLayout;
import com.mapbox.search.ui.view.common.MapboxSdkButtonWithIcon;
import com.umeng.analytics.pro.bc;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u0000 o2\u00020\u00012\u00020\u0002:\tnopqrstuvB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u000e\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000200J\u000e\u0010E\u001a\u00020C2\u0006\u0010D\u001a\u000202J\u000e\u0010F\u001a\u00020C2\u0006\u0010D\u001a\u000204J\u000e\u0010G\u001a\u00020C2\u0006\u0010D\u001a\u000206J\u000e\u0010H\u001a\u00020C2\u0006\u0010D\u001a\u000208J\u000e\u0010I\u001a\u00020C2\u0006\u0010D\u001a\u00020:J\b\u0010J\u001a\u00020CH\u0002J\f\u0010K\u001a\u0006\u0012\u0002\b\u00030LH\u0016J\u0006\u0010M\u001a\u00020CJ\u000e\u0010N\u001a\u00020C2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010O\u001a\u00020 J\b\u0010P\u001a\u00020CH\u0014J0\u0010Q\u001a\u00020C2\u0006\u0010R\u001a\u00020 2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\bH\u0014J\u0012\u0010W\u001a\u00020C2\b\u0010?\u001a\u0004\u0018\u00010XH\u0014J\b\u0010Y\u001a\u00020XH\u0014J\u000e\u0010Z\u001a\u00020C2\u0006\u0010[\u001a\u00020+J<\u0010\\\u001a\u00020C2\u0006\u0010[\u001a\u00020+2\b\b\u0002\u0010]\u001a\u00020 2\b\b\u0002\u0010^\u001a\u00020 2\u0016\b\u0002\u0010_\u001a\u0010\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020C\u0018\u00010`H\u0002J\u000e\u0010b\u001a\u00020C2\u0006\u0010D\u001a\u000200J\u000e\u0010c\u001a\u00020C2\u0006\u0010D\u001a\u000202J\u000e\u0010d\u001a\u00020C2\u0006\u0010D\u001a\u000204J\u000e\u0010e\u001a\u00020C2\u0006\u0010D\u001a\u000206J\u000e\u0010f\u001a\u00020C2\u0006\u0010D\u001a\u000208J\u000e\u0010g\u001a\u00020C2\u0006\u0010D\u001a\u00020:J\u0010\u0010h\u001a\u00020C2\u0006\u0010[\u001a\u00020+H\u0002J\u000e\u0010i\u001a\u00020 2\u0006\u0010j\u001a\u00020kJ\u0017\u0010l\u001a\u00020C2\b\u0010j\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0002\u0010mR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R$\u0010(\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002060/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u0002080/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020:0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010?\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006w"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView;", "Lcom/mapbox/search/ui/view/SearchSdkFrameLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$AttachedBehavior;", "outerContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "addFavoriteTask", "Lcom/mapbox/search/common/AsyncOperationTask;", "addressText", "Landroid/widget/TextView;", "behavior", "Lcom/mapbox/search/ui/utils/SearchBottomSheetBehavior;", "Landroid/view/View;", "categoryText", "commonSearchViewConfiguration", "Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "distanceFormatter", "Lcom/mapbox/search/ui/utils/format/DistanceFormatter;", "distanceText", "favoriteButton", "Lcom/mapbox/search/ui/view/common/MapboxSdkButtonWithIcon;", "favoriteButtonGroup", "favoritesDataProvider", "Lcom/mapbox/search/record/FavoritesDataProvider;", "feedbackButton", "feedbackButtonGroup", EasyDriveProp.VALUE, "", "isFavoriteButtonVisible", "()Z", "setFavoriteButtonVisible", "(Z)V", "isInitialized", "isNavigateButtonVisible", "setNavigateButtonVisible", "isShareButtonVisible", "setShareButtonVisible", "latestSearchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "name", "navigateButton", "onBottomSheetStateChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnBottomSheetStateChangedListener;", "onCloseClickListeners", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnCloseClickListener;", "onFeedbackClickListeners", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnFeedbackClickListener;", "onNavigateClickListeners", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnNavigateClickListener;", "onSearchPlaceAddedToFavoritesListeners", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnSearchPlaceAddedToFavoritesListener;", "onShareClickListeners", "Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnShareClickListener;", "searchEntityPresentation", "Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;", "shareButton", "shareButtonGroup", "state", "getState", "()I", "addOnBottomSheetStateChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnCloseClickListener", "addOnFeedbackClickListener", "addOnNavigateClickListener", "addOnSearchPlaceAddedToFavoritesListener", "addOnShareClickListener", "checkInitialized", "getBehavior", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "hide", "initialize", "isHidden", "onDetachedFromWindow", "onLayout", "changed", "l", bc.aO, "r", "b", "onRestoreInstanceState", "Landroid/os/Parcelable;", "onSaveInstanceState", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "searchPlace", "populateFavoriteButtonInfo", "overriddenAddedToFavorite", "animate", "onFavoriteAdded", "Lkotlin/Function1;", "Lcom/mapbox/search/record/FavoriteRecord;", "removeOnBottomSheetStateChangedListener", "removeOnCloseClickListener", "removeOnFeedbackClickListener", "removeOnNavigateClickListener", "removeOnSearchPlaceAddedToFavoritesListener", "removeOnShareClickListener", "setSearchPlace", "updateDistance", "distanceMeters", "", "updateDistanceUi", "(Ljava/lang/Double;)V", "BottomSheetState", "Companion", "OnBottomSheetStateChangedListener", "OnCloseClickListener", "OnFeedbackClickListener", "OnNavigateClickListener", "OnSearchPlaceAddedToFavoritesListener", "OnShareClickListener", "SavedState", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchPlaceBottomSheetView extends SearchSdkFrameLayout implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DRAGGING = 3;
    public static final int HIDDEN = 1;
    public static final int OPEN = 2;
    public static final int SETTLING = 4;

    @Nullable
    private AsyncOperationTask addFavoriteTask;

    @NotNull
    private final TextView addressText;

    @NotNull
    private final SearchBottomSheetBehavior<View> behavior;

    @NotNull
    private final TextView categoryText;

    @NotNull
    private CommonSearchViewConfiguration commonSearchViewConfiguration;

    @NotNull
    private final DistanceFormatter distanceFormatter;

    @NotNull
    private final TextView distanceText;

    @NotNull
    private final MapboxSdkButtonWithIcon favoriteButton;

    @NotNull
    private final View favoriteButtonGroup;

    @NotNull
    private final FavoritesDataProvider favoritesDataProvider;

    @NotNull
    private final View feedbackButton;

    @NotNull
    private final View feedbackButtonGroup;
    private boolean isFavoriteButtonVisible;
    private boolean isInitialized;
    private boolean isNavigateButtonVisible;
    private boolean isShareButtonVisible;

    @Nullable
    private SearchPlace latestSearchPlace;

    @NotNull
    private final TextView name;

    @NotNull
    private final View navigateButton;

    @NotNull
    private final CopyOnWriteArrayList<OnBottomSheetStateChangedListener> onBottomSheetStateChangedListeners;

    @NotNull
    private final CopyOnWriteArrayList<OnCloseClickListener> onCloseClickListeners;

    @NotNull
    private final CopyOnWriteArrayList<OnFeedbackClickListener> onFeedbackClickListeners;

    @NotNull
    private final CopyOnWriteArrayList<OnNavigateClickListener> onNavigateClickListeners;

    @NotNull
    private final CopyOnWriteArrayList<OnSearchPlaceAddedToFavoritesListener> onSearchPlaceAddedToFavoritesListeners;

    @NotNull
    private final CopyOnWriteArrayList<OnShareClickListener> onShareClickListeners;

    @NotNull
    private final SearchEntityPresentation searchEntityPresentation;

    @NotNull
    private final View shareButton;

    @NotNull
    private final View shareButtonGroup;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$BottomSheetState;", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface BottomSheetState {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\nJ\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$Companion;", "", "()V", "DRAGGING", "", "HIDDEN", "OPEN", "SETTLING", "fromBottomSheetState", "state", "fromBottomSheetState$mapbox_search_android_ui_ndk27_release", "toUserFavorite", "Lcom/mapbox/search/record/FavoriteRecord;", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final FavoriteRecord toUserFavorite(SearchPlace searchPlace) {
            if (searchPlace.getRecord() instanceof FavoriteRecord) {
                return (FavoriteRecord) searchPlace.getRecord();
            }
            String id = searchPlace.getId();
            String name = searchPlace.getName();
            Point coordinate = searchPlace.getCoordinate();
            String descriptionText = searchPlace.getDescriptionText();
            SearchAddress address = searchPlace.getAddress();
            SearchResultType searchResultType = (SearchResultType) CollectionsKt___CollectionsKt.g0(searchPlace.getResultTypes());
            String makiIcon = searchPlace.getMakiIcon();
            return new FavoriteRecord(id, name, descriptionText, address, searchPlace.getRoutablePoints(), searchPlace.getCategories(), makiIcon, coordinate, searchResultType, searchPlace.getMetadata());
        }

        public final /* synthetic */ int fromBottomSheetState$mapbox_search_android_ui_ndk27_release(int state) {
            switch (state) {
                case 1:
                    return 3;
                case 2:
                    return 4;
                case 3:
                case 4:
                case 6:
                    return 2;
                case 5:
                    return 1;
                default:
                    throw new IllegalStateException(Intrinsics.s("Unprocessed state: ", Integer.valueOf(state)));
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnBottomSheetStateChangedListener;", "", "onStateChanged", "", "newState", "", "fromUser", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnBottomSheetStateChangedListener {
        void onStateChanged(int newState, boolean fromUser);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnCloseClickListener;", "", "onCloseClick", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnCloseClickListener {
        void onCloseClick();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnFeedbackClickListener;", "", "onFeedbackClick", "", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "feedback", "Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnFeedbackClickListener {
        void onFeedbackClick(@NotNull SearchPlace searchPlace, @NotNull IncorrectSearchPlaceFeedback feedback);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnNavigateClickListener;", "", "onNavigateClick", "", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnNavigateClickListener {
        void onNavigateClick(@NotNull SearchPlace searchPlace);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnSearchPlaceAddedToFavoritesListener;", "", "onSearchPlaceAddedToFavorites", "", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "favorite", "Lcom/mapbox/search/record/FavoriteRecord;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnSearchPlaceAddedToFavoritesListener {
        void onSearchPlaceAddedToFavorites(@NotNull SearchPlace searchPlace, @NotNull FavoriteRecord favorite);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$OnShareClickListener;", "", "onShareClick", "", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnShareClickListener {
        void onShareClick(@NotNull SearchPlace searchPlace);
    }

    @Parcelize
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/ui/view/place/SearchPlaceBottomSheetView$SavedState;", "Landroid/view/View$BaseSavedState;", "cardState", "", "peekHeight", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "configuration", "Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "baseState", "Landroid/os/Parcelable;", "(IILcom/mapbox/search/ui/view/place/SearchPlace;Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;Landroid/os/Parcelable;)V", "getCardState", "()I", "getConfiguration", "()Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "getPeekHeight", "getSearchPlace", "()Lcom/mapbox/search/ui/view/place/SearchPlace;", "describeContents", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class SavedState extends View.BaseSavedState {

        @NotNull
        public static final Parcelable.Creator<SavedState> CREATOR = new Creator();

        @Nullable
        private final Parcelable baseState;
        private final int cardState;

        @NotNull
        private final CommonSearchViewConfiguration configuration;
        private final int peekHeight;

        @Nullable
        private final SearchPlace searchPlace;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SavedState createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new SavedState(parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : SearchPlace.CREATOR.createFromParcel(parcel), CommonSearchViewConfiguration.CREATOR.createFromParcel(parcel), parcel.readParcelable(SavedState.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(int i7, int i8, @Nullable SearchPlace searchPlace, @NotNull CommonSearchViewConfiguration configuration, @Nullable Parcelable parcelable) {
            super(parcelable);
            Intrinsics.j(configuration, "configuration");
            this.cardState = i7;
            this.peekHeight = i8;
            this.searchPlace = searchPlace;
            this.configuration = configuration;
            this.baseState = parcelable;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final int getCardState() {
            return this.cardState;
        }

        @NotNull
        public final CommonSearchViewConfiguration getConfiguration() {
            return this.configuration;
        }

        public final int getPeekHeight() {
            return this.peekHeight;
        }

        @Nullable
        public final SearchPlace getSearchPlace() {
            return this.searchPlace;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeInt(this.cardState);
            parcel.writeInt(this.peekHeight);
            SearchPlace searchPlace = this.searchPlace;
            if (searchPlace == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                searchPlace.writeToParcel(parcel, flags);
            }
            this.configuration.writeToParcel(parcel, flags);
            parcel.writeParcelable(this.baseState, flags);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchPlaceBottomSheetView(@NotNull Context outerContext) {
        this(outerContext, null, 0, 0, 14, null);
        Intrinsics.j(outerContext, "outerContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m2435_init_$lambda2(SearchPlaceBottomSheetView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Iterator<T> it = this$0.onCloseClickListeners.iterator();
        while (it.hasNext()) {
            ((OnCloseClickListener) it.next()).onCloseClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m2436_init_$lambda4(SearchPlaceBottomSheetView this$0, int i7, boolean z6) {
        Intrinsics.j(this$0, "this$0");
        int iFromBottomSheetState$mapbox_search_android_ui_ndk27_release = INSTANCE.fromBottomSheetState$mapbox_search_android_ui_ndk27_release(i7);
        Iterator<T> it = this$0.onBottomSheetStateChangedListeners.iterator();
        while (it.hasNext()) {
            ((OnBottomSheetStateChangedListener) it.next()).onStateChanged(iFromBottomSheetState$mapbox_search_android_ui_ndk27_release, z6);
        }
    }

    private final void checkInitialized() {
        if (!this.isInitialized) {
            throw new IllegalStateException("Initialize this view first".toString());
        }
    }

    private final void populateFavoriteButtonInfo(final SearchPlace searchPlace, boolean overriddenAddedToFavorite, boolean animate, final Function1<? super FavoriteRecord, Unit> onFavoriteAdded) {
        Triple triple;
        if (overriddenAddedToFavorite) {
            triple = new Triple(Integer.valueOf(R.string.mapbox_search_sdk_place_card_added_to_favorites), Integer.valueOf(R.drawable.mapbox_search_sdk_ic_added_to_favorites), null);
        } else {
            triple = new Triple(Integer.valueOf(R.string.mapbox_search_sdk_place_card_add_to_favorites), Integer.valueOf(R.drawable.mapbox_search_sdk_ic_add_favorite), new Function1<View, Unit>() { // from class: com.mapbox.search.ui.view.place.SearchPlaceBottomSheetView$populateFavoriteButtonInfo$listener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull View it) {
                    AsyncOperationTask asyncOperationTask;
                    Intrinsics.j(it, "it");
                    if (this.this$0.addFavoriteTask == null || ((asyncOperationTask = this.this$0.addFavoriteTask) != null && asyncOperationTask.isCancelled())) {
                        final FavoriteRecord userFavorite = SearchPlaceBottomSheetView.INSTANCE.toUserFavorite(searchPlace);
                        SearchPlaceBottomSheetView searchPlaceBottomSheetView = this.this$0;
                        FavoritesDataProvider favoritesDataProvider = searchPlaceBottomSheetView.favoritesDataProvider;
                        final Function1<FavoriteRecord, Unit> function1 = onFavoriteAdded;
                        final SearchPlaceBottomSheetView searchPlaceBottomSheetView2 = this.this$0;
                        final SearchPlace searchPlace2 = searchPlace;
                        searchPlaceBottomSheetView.addFavoriteTask = favoritesDataProvider.upsert(userFavorite, new CompletionCallback<Unit>() { // from class: com.mapbox.search.ui.view.place.SearchPlaceBottomSheetView$populateFavoriteButtonInfo$listener$1.1
                            @Override // com.mapbox.search.common.CompletionCallback
                            public void onError(@NotNull Exception e7) {
                                Intrinsics.j(e7, "e");
                                new IllegalStateException(Intrinsics.s("Unable to add favorite: ", e7.getMessage()).toString(), e7);
                                LogKt.loge$default(Intrinsics.s("Unable to add favorite: ", e7.getMessage()).toString(), null, 2, null);
                            }

                            @Override // com.mapbox.search.common.CompletionCallback
                            public void onComplete(@NotNull Unit result) {
                                Intrinsics.j(result, "result");
                                Function1<FavoriteRecord, Unit> function2 = function1;
                                if (function2 != null) {
                                    function2.invoke(userFavorite);
                                }
                                CopyOnWriteArrayList copyOnWriteArrayList = searchPlaceBottomSheetView2.onSearchPlaceAddedToFavoritesListeners;
                                SearchPlace searchPlace3 = searchPlace2;
                                FavoriteRecord favoriteRecord = userFavorite;
                                Iterator it2 = copyOnWriteArrayList.iterator();
                                while (it2.hasNext()) {
                                    ((SearchPlaceBottomSheetView.OnSearchPlaceAddedToFavoritesListener) it2.next()).onSearchPlaceAddedToFavorites(searchPlace3, favoriteRecord);
                                }
                            }
                        });
                    }
                }
            });
        }
        int iIntValue = ((Number) triple.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
        int iIntValue2 = ((Number) triple.getSecond()).intValue();
        final Function1 function1 = (Function1) triple.getThird();
        this.favoriteButton.setText(iIntValue, animate);
        this.favoriteButton.setIcon(iIntValue2, animate);
        this.favoriteButton.setOnClickListener(function1 != null ? new View.OnClickListener() { // from class: com.mapbox.search.ui.view.place.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(view);
            }
        } : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void populateFavoriteButtonInfo$default(SearchPlaceBottomSheetView searchPlaceBottomSheetView, SearchPlace searchPlace, boolean z6, boolean z7, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = searchPlace.getRecord() instanceof FavoriteRecord;
        }
        if ((i7 & 4) != 0) {
            z7 = false;
        }
        if ((i7 & 8) != 0) {
            function1 = null;
        }
        searchPlaceBottomSheetView.populateFavoriteButtonInfo(searchPlace, z6, z7, function1);
    }

    private final void setSearchPlace(final SearchPlace searchPlace) {
        AsyncOperationTask asyncOperationTask = this.addFavoriteTask;
        if (asyncOperationTask != null) {
            asyncOperationTask.cancel();
        }
        this.addFavoriteTask = null;
        this.latestSearchPlace = searchPlace;
        this.name.setText(searchPlace.getName());
        TextView textView = this.categoryText;
        SearchEntityPresentation searchEntityPresentation = this.searchEntityPresentation;
        Context context = getContext();
        Intrinsics.i(context, "context");
        TextViewKt.setTextAndHideIfBlank(textView, searchEntityPresentation.firstCategoryName(context, searchPlace.getCategories()));
        this.addressText.setText(this.searchEntityPresentation.getAddressOrResultType(searchPlace));
        this.feedbackButtonGroup.setVisibility(searchPlace.getFeedback() != null ? 0 : 8);
        updateDistanceUi(searchPlace.getDistanceMeters());
        populateFavoriteButtonInfo$default(this, searchPlace, false, false, new Function1<FavoriteRecord, Unit>() { // from class: com.mapbox.search.ui.view.place.SearchPlaceBottomSheetView.setSearchPlace.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FavoriteRecord) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull FavoriteRecord newFavorite) {
                Intrinsics.j(newFavorite, "newFavorite");
                SearchPlaceBottomSheetView searchPlaceBottomSheetView = SearchPlaceBottomSheetView.this;
                SearchPlace searchPlace2 = searchPlaceBottomSheetView.latestSearchPlace;
                searchPlaceBottomSheetView.latestSearchPlace = searchPlace2 == null ? null : searchPlace2.copy((8159 & 1) != 0 ? searchPlace2.id : null, (8159 & 2) != 0 ? searchPlace2.name : null, (8159 & 4) != 0 ? searchPlace2.descriptionText : null, (8159 & 8) != 0 ? searchPlace2.address : null, (8159 & 16) != 0 ? searchPlace2.resultTypes : null, (8159 & 32) != 0 ? searchPlace2.record : newFavorite, (8159 & 64) != 0 ? searchPlace2.coordinate : null, (8159 & 128) != 0 ? searchPlace2.routablePoints : null, (8159 & 256) != 0 ? searchPlace2.categories : null, (8159 & 512) != 0 ? searchPlace2.makiIcon : null, (8159 & 1024) != 0 ? searchPlace2.metadata : null, (8159 & 2048) != 0 ? searchPlace2.distanceMeters : null, (8159 & 4096) != 0 ? searchPlace2.feedback : null);
                SearchPlace searchPlace3 = SearchPlaceBottomSheetView.this.latestSearchPlace;
                if (searchPlace3 == null) {
                    return;
                }
                SearchPlaceBottomSheetView.populateFavoriteButtonInfo$default(SearchPlaceBottomSheetView.this, searchPlace3, false, true, null, 10, null);
            }
        }, 6, null);
        this.navigateButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.place.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchPlaceBottomSheetView.m2440setSearchPlace$lambda8(this.f45752b, searchPlace, view);
            }
        });
        this.shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.place.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchPlaceBottomSheetView.m2438setSearchPlace$lambda10(this.f45754b, searchPlace, view);
            }
        });
        this.feedbackButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.place.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchPlaceBottomSheetView.m2439setSearchPlace$lambda13(searchPlace, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSearchPlace$lambda-10, reason: not valid java name */
    public static final void m2438setSearchPlace$lambda10(SearchPlaceBottomSheetView this$0, SearchPlace searchPlace, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(searchPlace, "$searchPlace");
        Iterator<T> it = this$0.onShareClickListeners.iterator();
        while (it.hasNext()) {
            ((OnShareClickListener) it.next()).onShareClick(searchPlace);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSearchPlace$lambda-13, reason: not valid java name */
    public static final void m2439setSearchPlace$lambda13(SearchPlace searchPlace, SearchPlaceBottomSheetView this$0, View view) {
        Intrinsics.j(searchPlace, "$searchPlace");
        Intrinsics.j(this$0, "this$0");
        IncorrectSearchPlaceFeedback feedback = searchPlace.getFeedback();
        if (feedback == null) {
            new IllegalStateException("`Feedback` button clicked for a SearchPlace without feedback info".toString(), null);
            LogKt.logw$default("`Feedback` button clicked for a SearchPlace without feedback info".toString(), null, 2, null);
        } else {
            Iterator<T> it = this$0.onFeedbackClickListeners.iterator();
            while (it.hasNext()) {
                ((OnFeedbackClickListener) it.next()).onFeedbackClick(searchPlace, feedback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSearchPlace$lambda-8, reason: not valid java name */
    public static final void m2440setSearchPlace$lambda8(SearchPlaceBottomSheetView this$0, SearchPlace searchPlace, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(searchPlace, "$searchPlace");
        Iterator<T> it = this$0.onNavigateClickListeners.iterator();
        while (it.hasNext()) {
            ((OnNavigateClickListener) it.next()).onNavigateClick(searchPlace);
        }
    }

    private final void updateDistanceUi(Double distanceMeters) {
        TextViewKt.setTextAndHideIfBlank(this.distanceText, distanceMeters != null ? this.distanceFormatter.format(distanceMeters.doubleValue(), this.commonSearchViewConfiguration.getDistanceUnitType()) : null);
    }

    public final void addOnBottomSheetStateChangedListener(@NotNull OnBottomSheetStateChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onBottomSheetStateChangedListeners.add(listener);
    }

    public final void addOnCloseClickListener(@NotNull OnCloseClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onCloseClickListeners.add(listener);
    }

    public final void addOnFeedbackClickListener(@NotNull OnFeedbackClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onFeedbackClickListeners.add(listener);
    }

    public final void addOnNavigateClickListener(@NotNull OnNavigateClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onNavigateClickListeners.add(listener);
    }

    public final void addOnSearchPlaceAddedToFavoritesListener(@NotNull OnSearchPlaceAddedToFavoritesListener listener) {
        Intrinsics.j(listener, "listener");
        this.onSearchPlaceAddedToFavoritesListeners.add(listener);
    }

    public final void addOnShareClickListener(@NotNull OnShareClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onShareClickListeners.add(listener);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NotNull
    public CoordinatorLayout.Behavior<?> getBehavior() {
        return this.behavior;
    }

    public final int getState() {
        return INSTANCE.fromBottomSheetState$mapbox_search_android_ui_ndk27_release(this.behavior.getState());
    }

    public final void hide() {
        checkInitialized();
        BottomSheetBehaviorKt.hide(this.behavior);
    }

    public final void initialize(@NotNull CommonSearchViewConfiguration commonSearchViewConfiguration) {
        Intrinsics.j(commonSearchViewConfiguration, "commonSearchViewConfiguration");
        if (!(!this.isInitialized)) {
            throw new IllegalStateException("Already initialized".toString());
        }
        this.isInitialized = true;
        this.commonSearchViewConfiguration = commonSearchViewConfiguration;
    }

    /* JADX INFO: renamed from: isFavoriteButtonVisible, reason: from getter */
    public final boolean getIsFavoriteButtonVisible() {
        return this.isFavoriteButtonVisible;
    }

    public final boolean isHidden() {
        checkInitialized();
        return BottomSheetBehaviorKt.isHidden(this.behavior);
    }

    /* JADX INFO: renamed from: isNavigateButtonVisible, reason: from getter */
    public final boolean getIsNavigateButtonVisible() {
        return this.isNavigateButtonVisible;
    }

    /* JADX INFO: renamed from: isShareButtonVisible, reason: from getter */
    public final boolean getIsShareButtonVisible() {
        return this.isShareButtonVisible;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        AsyncOperationTask asyncOperationTask = this.addFavoriteTask;
        if (asyncOperationTask != null) {
            asyncOperationTask.cancel();
        }
        this.addFavoriteTask = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l6, int t6, int r6, int b7) {
        super.onLayout(changed, l6, t6, r6, b7);
        this.behavior.setPeekHeight(getHeight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@Nullable Parcelable state) {
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        super.onRestoreInstanceState(savedState != null ? savedState.getSuperState() : null);
        if (savedState == null) {
            return;
        }
        this.behavior.setState(savedState.getCardState());
        this.behavior.setPeekHeight(savedState.getPeekHeight());
        this.commonSearchViewConfiguration = savedState.getConfiguration();
        if (savedState.getSearchPlace() == null || this.latestSearchPlace != null) {
            return;
        }
        setSearchPlace(savedState.getSearchPlace());
    }

    @Override // android.view.View
    @NotNull
    protected Parcelable onSaveInstanceState() {
        return new SavedState(this.behavior.getState(), this.behavior.getPeekHeight(), this.latestSearchPlace, this.commonSearchViewConfiguration, super.onSaveInstanceState());
    }

    public final void open(@NotNull SearchPlace searchPlace) {
        Intrinsics.j(searchPlace, "searchPlace");
        checkInitialized();
        setSearchPlace(searchPlace);
        BottomSheetBehaviorKt.expand(this.behavior);
    }

    public final void removeOnBottomSheetStateChangedListener(@NotNull OnBottomSheetStateChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onBottomSheetStateChangedListeners.remove(listener);
    }

    public final void removeOnCloseClickListener(@NotNull OnCloseClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onCloseClickListeners.remove(listener);
    }

    public final void removeOnFeedbackClickListener(@NotNull OnFeedbackClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onFeedbackClickListeners.remove(listener);
    }

    public final void removeOnNavigateClickListener(@NotNull OnNavigateClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onNavigateClickListeners.remove(listener);
    }

    public final void removeOnSearchPlaceAddedToFavoritesListener(@NotNull OnSearchPlaceAddedToFavoritesListener listener) {
        Intrinsics.j(listener, "listener");
        this.onSearchPlaceAddedToFavoritesListeners.remove(listener);
    }

    public final void removeOnShareClickListener(@NotNull OnShareClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.onShareClickListeners.remove(listener);
    }

    public final void setFavoriteButtonVisible(boolean z6) {
        this.isFavoriteButtonVisible = z6;
        this.favoriteButtonGroup.setVisibility(z6 ? 0 : 8);
    }

    public final void setNavigateButtonVisible(boolean z6) {
        this.isNavigateButtonVisible = z6;
        this.navigateButton.setVisibility(z6 ? 0 : 8);
    }

    public final void setShareButtonVisible(boolean z6) {
        this.isShareButtonVisible = z6;
        this.shareButtonGroup.setVisibility(z6 ? 0 : 8);
    }

    public final boolean updateDistance(double distanceMeters) {
        checkInitialized();
        SearchPlace searchPlace = this.latestSearchPlace;
        if (searchPlace != null) {
            SearchPlace searchPlaceCopy = searchPlace == null ? null : searchPlace.copy((8159 & 1) != 0 ? searchPlace.id : null, (8159 & 2) != 0 ? searchPlace.name : null, (8159 & 4) != 0 ? searchPlace.descriptionText : null, (8159 & 8) != 0 ? searchPlace.address : null, (8159 & 16) != 0 ? searchPlace.resultTypes : null, (8159 & 32) != 0 ? searchPlace.record : null, (8159 & 64) != 0 ? searchPlace.coordinate : null, (8159 & 128) != 0 ? searchPlace.routablePoints : null, (8159 & 256) != 0 ? searchPlace.categories : null, (8159 & 512) != 0 ? searchPlace.makiIcon : null, (8159 & 1024) != 0 ? searchPlace.metadata : null, (8159 & 2048) != 0 ? searchPlace.distanceMeters : Double.valueOf(distanceMeters), (8159 & 4096) != 0 ? searchPlace.feedback : null);
            this.latestSearchPlace = searchPlaceCopy;
            updateDistanceUi(searchPlaceCopy != null ? searchPlaceCopy.getDistanceMeters() : null);
        }
        return this.latestSearchPlace != null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchPlaceBottomSheetView(@NotNull Context outerContext, @Nullable AttributeSet attributeSet) {
        this(outerContext, attributeSet, 0, 0, 12, null);
        Intrinsics.j(outerContext, "outerContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchPlaceBottomSheetView(@NotNull Context outerContext, @Nullable AttributeSet attributeSet, int i7) {
        this(outerContext, attributeSet, i7, 0, 8, null);
        Intrinsics.j(outerContext, "outerContext");
    }

    public /* synthetic */ SearchPlaceBottomSheetView(Context context, AttributeSet attributeSet, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? 0 : i8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchPlaceBottomSheetView(@NotNull Context outerContext, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(ThemePatcherKt.wrapWithSearchTheme(outerContext), attributeSet, i7, i8);
        Intrinsics.j(outerContext, "outerContext");
        this.favoritesDataProvider = ServiceProvider.INSTANCE.getInstance().getFavoritesDataProvider();
        SearchBottomSheetBehavior<View> searchBottomSheetBehavior = new SearchBottomSheetBehavior<>();
        searchBottomSheetBehavior.setHideable(true);
        searchBottomSheetBehavior.setState(5);
        Unit unit = Unit.f48771a;
        this.behavior = searchBottomSheetBehavior;
        Context context = getContext();
        Intrinsics.i(context, "context");
        this.distanceFormatter = new DistanceFormatter(context);
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        this.searchEntityPresentation = new SearchEntityPresentation(context2, 0, null, 6, null);
        this.commonSearchViewConfiguration = new CommonSearchViewConfiguration(null, 1, null);
        this.onBottomSheetStateChangedListeners = new CopyOnWriteArrayList<>();
        this.onCloseClickListeners = new CopyOnWriteArrayList<>();
        this.onNavigateClickListeners = new CopyOnWriteArrayList<>();
        this.onShareClickListeners = new CopyOnWriteArrayList<>();
        this.onFeedbackClickListeners = new CopyOnWriteArrayList<>();
        this.onSearchPlaceAddedToFavoritesListeners = new CopyOnWriteArrayList<>();
        this.isNavigateButtonVisible = true;
        this.isShareButtonVisible = true;
        this.isFavoriteButtonVisible = true;
        LayoutInflater.from(getContext()).inflate(R.layout.mapbox_search_sdk_place_card_bottom_sheet, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.search_result_name);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.search_result_name)");
        this.name = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.search_result_category);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.search_result_category)");
        this.categoryText = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.search_result_address);
        Intrinsics.i(viewFindViewById3, "findViewById(R.id.search_result_address)");
        this.addressText = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.search_result_distance);
        Intrinsics.i(viewFindViewById4, "findViewById(R.id.search_result_distance)");
        this.distanceText = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.search_result_button_navigate);
        Intrinsics.i(viewFindViewById5, "findViewById(R.id.search_result_button_navigate)");
        this.navigateButton = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.search_result_button_share);
        Intrinsics.i(viewFindViewById6, "findViewById(R.id.search_result_button_share)");
        this.shareButton = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.share_button_group);
        Intrinsics.i(viewFindViewById7, "findViewById(R.id.share_button_group)");
        this.shareButtonGroup = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.search_result_button_favorite);
        Intrinsics.i(viewFindViewById8, "findViewById(R.id.search_result_button_favorite)");
        this.favoriteButton = (MapboxSdkButtonWithIcon) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.favorite_button_group);
        Intrinsics.i(viewFindViewById9, "findViewById(R.id.favorite_button_group)");
        this.favoriteButtonGroup = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.search_result_button_feedback);
        Intrinsics.i(viewFindViewById10, "findViewById(R.id.search_result_button_feedback)");
        this.feedbackButton = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.feedback_button_group);
        Intrinsics.i(viewFindViewById11, "findViewById(R.id.feedback_button_group)");
        this.feedbackButtonGroup = viewFindViewById11;
        findViewById(R.id.card_close_button).setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.place.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchPlaceBottomSheetView.m2435_init_$lambda2(this.f45759b, view);
            }
        });
        searchBottomSheetBehavior.addOnStateChangedListener(new SearchBottomSheetBehavior.OnStateChangedListener() { // from class: com.mapbox.search.ui.view.place.f
            @Override // com.mapbox.search.ui.utils.SearchBottomSheetBehavior.OnStateChangedListener
            public final void onStateChanged(int i9, boolean z6) {
                SearchPlaceBottomSheetView.m2436_init_$lambda4(this.f45760a, i9, z6);
            }
        });
    }
}
