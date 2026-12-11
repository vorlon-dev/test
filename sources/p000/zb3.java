package p000;

import android.view.View;
import io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate;
import io.flutter.plugin.platform.PlatformViewsController;
import io.flutter.plugin.platform.PlatformViewsController2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zb3 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20417b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlatformViewsAccessibilityDelegate f20418c;

    public /* synthetic */ zb3(PlatformViewsAccessibilityDelegate platformViewsAccessibilityDelegate, int i, int i2) {
        this.f20416a = i2;
        this.f20418c = platformViewsAccessibilityDelegate;
        this.f20417b = i;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.f20416a;
        int i2 = this.f20417b;
        PlatformViewsAccessibilityDelegate platformViewsAccessibilityDelegate = this.f20418c;
        switch (i) {
            case 0:
                ((PlatformViewsController) platformViewsAccessibilityDelegate).lambda$initializePlatformViewIfNeeded$0(i2, view, z);
                break;
            default:
                ((PlatformViewsController2) platformViewsAccessibilityDelegate).lambda$initializePlatformViewIfNeeded$0(i2, view, z);
                break;
        }
    }
}
