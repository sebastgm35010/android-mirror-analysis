package com.carbit.map.sdk.ui.adapter;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.carbit.base.utils.SizeUtilsExtsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/SpinnerArrayAdapter;", "Landroid/widget/ArrayAdapter;", "", "mContext", "Landroid/content/Context;", "mStringArray", "", "(Landroid/content/Context;[Ljava/lang/String;)V", "[Ljava/lang/String;", "getDropDownView", "Landroid/view/View;", "position", "", "convertView", "parent", "Landroid/view/ViewGroup;", "getView", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpinnerArrayAdapter extends ArrayAdapter<String> {

    @NotNull
    private final Context mContext;

    @NotNull
    private final String[] mStringArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpinnerArrayAdapter(@NotNull Context mContext, @NotNull String[] mStringArray) {
        super(mContext, R.layout.simple_spinner_item, mStringArray);
        Intrinsics.j(mContext, "mContext");
        Intrinsics.j(mStringArray, "mStringArray");
        this.mContext = mContext;
        this.mStringArray = mStringArray;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    @NotNull
    public View getDropDownView(int position, @NotNull View convertView, @NotNull ViewGroup parent) {
        Intrinsics.j(convertView, "convertView");
        Intrinsics.j(parent, "parent");
        convertView.setBackgroundColor(-1);
        TextView textView = (TextView) convertView.findViewById(R.id.text1);
        textView.setText(this.mStringArray[position]);
        textView.setTextSize(0, SizeUtilsExtsKt.sp2px(16));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        return convertView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NotNull
    public View getView(int position, @Nullable View convertView, @NotNull ViewGroup parent) {
        Intrinsics.j(parent, "parent");
        if (convertView == null) {
            convertView = LayoutInflater.from(this.mContext).inflate(R.layout.simple_spinner_item, parent, false);
        }
        Intrinsics.g(convertView);
        TextView textView = (TextView) convertView.findViewById(R.id.text1);
        textView.setText(this.mStringArray[position]);
        textView.setTextSize(0, SizeUtilsExtsKt.sp2px(16));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        return convertView;
    }
}
