package androidx.webkit;

import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SpeculativeLoadingConfig {
    private final int mMaxPrefetches;
    private final int mMaxPrerenders;
    private final int mPrefetchTTLSeconds;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
        private int mMaxPrefetches;
        private int mMaxPrerenders;
        private int mPrefetchTTLSeconds;

        public SpeculativeLoadingConfig build() {
            return new SpeculativeLoadingConfig(this.mPrefetchTTLSeconds, this.mMaxPrefetches, this.mMaxPrerenders);
        }

        public Builder setMaxPrefetches(int i) {
            if (i >= 1) {
                this.mMaxPrefetches = i;
                return this;
            }
            C0522cg.m1952l("Max prefetches must be greater than 0");
            return null;
        }

        public Builder setMaxPrerenders(int i) {
            if (i >= 1) {
                this.mMaxPrerenders = i;
                return this;
            }
            C0522cg.m1952l("Max prerenders must be greater than 0");
            return null;
        }

        public Builder setPrefetchTtlSeconds(int i) {
            if (i > 0) {
                this.mPrefetchTTLSeconds = i;
                return this;
            }
            C0522cg.m1952l("Prefetch TTL must be greater than 0");
            return null;
        }
    }

    private SpeculativeLoadingConfig(int i, int i2, int i3) {
        this.mPrefetchTTLSeconds = i;
        this.mMaxPrefetches = i2;
        this.mMaxPrerenders = i3;
    }

    public int getMaxPrefetches() {
        return this.mMaxPrefetches;
    }

    public int getMaxPrerenders() {
        return this.mMaxPrerenders;
    }

    public int getPrefetchTtlSeconds() {
        return this.mPrefetchTTLSeconds;
    }
}
