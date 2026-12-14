package com.spotify.protocol.types;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Image implements Item {

    @SerializedName("height")
    @JsonProperty("height")
    public final int height;

    @SerializedName("image_data")
    @JsonProperty("image_data")
    public final byte[] imageData;

    @SerializedName("width")
    @JsonProperty("width")
    public final int width;

    public enum Dimension {
        LARGE(720),
        MEDIUM(480),
        SMALL(360),
        X_SMALL(PsExtractor.VIDEO_STREAM_MASK),
        THUMBNAIL(144);

        private final int mValue;

        Dimension(int i7) {
            this.mValue = i7;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    private Image() {
        this(null, 0, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        if (this.width == image.width && this.height == image.height) {
            return Arrays.equals(this.imageData, image.imageData);
        }
        return false;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.imageData) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        return "Image{imageData=" + Arrays.toString(this.imageData) + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public Image(byte[] bArr, int i7, int i8) {
        this.imageData = bArr;
        this.width = i7;
        this.height = i8;
    }
}
