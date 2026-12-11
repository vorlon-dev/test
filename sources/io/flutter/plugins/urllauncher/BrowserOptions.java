package io.flutter.plugins.urllauncher;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BrowserOptions {
    public static final Companion Companion = new Companion(null);
    private final boolean showTitle;

    public BrowserOptions(boolean z) {
        this.showTitle = z;
    }

    public static /* synthetic */ BrowserOptions copy$default(BrowserOptions browserOptions, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = browserOptions.showTitle;
        }
        return browserOptions.copy(z);
    }

    public final boolean component1() {
        return this.showTitle;
    }

    public final BrowserOptions copy(boolean z) {
        return new BrowserOptions(z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(BrowserOptions.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Boolean.valueOf(this.showTitle), Boolean.valueOf(((BrowserOptions) obj).showTitle));
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public int hashCode() {
        return (BrowserOptions.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Boolean.valueOf(this.showTitle));
    }

    public final List<Object> toList() {
        return jd1.m6413S(Boolean.valueOf(this.showTitle));
    }

    public String toString() {
        return "BrowserOptions(showTitle=" + this.showTitle + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final BrowserOptions fromList(List<? extends Object> list) {
            return new BrowserOptions(((Boolean) ba0.m1368g(0, list)).booleanValue());
        }

        private Companion() {
        }
    }
}
