package net.easyconn.carman.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.music.modle.AudioInfo;

/* JADX INFO: loaded from: classes8.dex */
public class VirtualMusicNotice extends RelativeLayout {
    private TextView vName;
    private TextView vSinger;

    public VirtualMusicNotice(@NonNull Context context) {
        this(context, null);
    }

    void setAudioInfo(@NonNull AudioInfo audioInfo) {
        TextView textView = this.vName;
        if (textView != null) {
            textView.setText(audioInfo.getTitle());
        }
        if (this.vSinger != null) {
            String artist = audioInfo.getArtist();
            if (TextUtils.isEmpty(artist)) {
                this.vSinger.setVisibility(8);
            } else {
                this.vSinger.setText(artist);
                this.vSinger.setVisibility(0);
            }
        }
    }

    public VirtualMusicNotice(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VirtualMusicNotice(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layout_virtual_music_notice, this);
        this.vName = (TextView) findViewById(R.id.tv_name);
        this.vSinger = (TextView) findViewById(R.id.tv_singer);
    }
}
