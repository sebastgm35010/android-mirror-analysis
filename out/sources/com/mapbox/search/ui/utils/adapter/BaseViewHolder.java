package com.mapbox.search.ui.utils.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u0002H\u0001\"\b\b\u0001\u0010\u0001*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0006H\u0004¢\u0006\u0002\u0010\u0017R\u0014\u0010\b\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/ui/utils/adapter/BaseViewHolder;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutRes", "", "(Landroid/view/ViewGroup;I)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "resources", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "bind", "", "item", "(Ljava/lang/Object;)V", "findViewById", "Landroid/view/View;", "idRes", "(I)Landroid/view/View;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseViewHolder<T> extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(@NotNull ViewGroup parent, @LayoutRes int i7) {
        super(LayoutInflater.from(parent.getContext()).inflate(i7, parent, false));
        Intrinsics.j(parent, "parent");
    }

    public abstract void bind(T item);

    /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(I)TT; */
    @NotNull
    protected final View findViewById(@IdRes int idRes) {
        View viewFindViewById = this.itemView.findViewById(idRes);
        Intrinsics.i(viewFindViewById, "itemView.findViewById(idRes)");
        return viewFindViewById;
    }

    @NotNull
    protected final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.i(context, "itemView.context");
        return context;
    }

    @NotNull
    protected final Resources getResources() {
        Resources resources = getContext().getResources();
        Intrinsics.i(resources, "context.resources");
        return resources;
    }
}
