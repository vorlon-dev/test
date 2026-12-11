package p000;

import android.view.View;
import io.flutter.embedding.engine.systemchannels.PlatformViewCreationRequest;
import io.flutter.plugin.platform.PlatformViewsController;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ac3 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f193a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlatformViewsController f194b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlatformViewCreationRequest f195c;

    public /* synthetic */ ac3(PlatformViewsController platformViewsController, PlatformViewCreationRequest platformViewCreationRequest, int i) {
        this.f193a = i;
        this.f194b = platformViewsController;
        this.f195c = platformViewCreationRequest;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.f193a;
        PlatformViewCreationRequest platformViewCreationRequest = this.f195c;
        PlatformViewsController platformViewsController = this.f194b;
        switch (i) {
            case 0:
                platformViewsController.lambda$configureForTextureLayerComposition$0(platformViewCreationRequest, view, z);
                break;
            default:
                platformViewsController.lambda$configureForVirtualDisplay$0(platformViewCreationRequest, view, z);
                break;
        }
    }
}
