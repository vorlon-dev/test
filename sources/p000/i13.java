package p000;

import android.content.Context;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i13 extends WebView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i13(Context context) {
        super(context);
        context.getClass();
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
    }
}
