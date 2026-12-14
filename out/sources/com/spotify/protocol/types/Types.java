package com.spotify.protocol.types;

import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public interface Types {

    public static class RequestId {
        public static final RequestId NONE = new RequestId(-1);
        private final int mValue;

        private RequestId(int i7) {
            this.mValue = i7;
        }

        public static RequestId from(int i7) {
            return new RequestId(i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RequestId) && this.mValue == ((RequestId) obj).mValue;
        }

        public int getRaw() {
            return this.mValue;
        }

        public int hashCode() {
            return this.mValue;
        }

        public String toString() {
            return String.format(Locale.US, "RequestId{%d}", Integer.valueOf(this.mValue));
        }
    }

    public static class SubscriptionId {
        public static final SubscriptionId NONE = new SubscriptionId(-1);
        private final int mValue;

        private SubscriptionId(int i7) {
            this.mValue = i7;
        }

        public static SubscriptionId from(int i7) {
            return new SubscriptionId(i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SubscriptionId) && this.mValue == ((SubscriptionId) obj).mValue;
        }

        public int getRaw() {
            return this.mValue;
        }

        public int hashCode() {
            return this.mValue;
        }

        public String toString() {
            return String.format(Locale.US, "SubscriptionId{%d}", Integer.valueOf(this.mValue));
        }
    }
}
