package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tl4 implements ul4 {

    /* JADX INFO: renamed from: a */
    public final boolean f16260a;

    /* JADX INFO: renamed from: b */
    public final int f16261b;

    public tl4(boolean z, int i) {
        this.f16260a = z;
        this.f16261b = i;
    }

    @Override // p000.ul4
    /* JADX INFO: renamed from: c */
    public final Bundle mo9866c() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
        bundle.putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", this.f16260a);
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", this.f16261b);
        return bundle;
    }
}
