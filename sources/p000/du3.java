package p000;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class du3 implements eu3 {

    /* JADX INFO: renamed from: a */
    public final ScrollFeedbackProvider f3915a;

    public du3(NestedScrollView nestedScrollView) {
        this.f3915a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // p000.eu3
    /* JADX INFO: renamed from: b */
    public final void mo3196b(boolean z, int i, int i2, int i3) {
        this.f3915a.onScrollLimit(i, i2, i3, z);
    }

    @Override // p000.eu3
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.f3915a.onScrollProgress(i, i2, i3, i4);
    }
}
