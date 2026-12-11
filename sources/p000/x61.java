package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x61 extends d71 implements e33, k33, h33, i33, ts4, d33, InterfaceC2731r6, pt3, v71, mj2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ y61 f18739e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(y61 y61Var) {
        super(y61Var);
        this.f18739e = y61Var;
    }

    @Override // p000.v71
    /* JADX INFO: renamed from: a */
    public final void mo7107a(t61 t61Var) {
        this.f18739e.onAttachFragment(t61Var);
    }

    @Override // p000.mj2
    public final void addMenuProvider(fk2 fk2Var) {
        this.f18739e.addMenuProvider(fk2Var);
    }

    @Override // p000.e33
    public final void addOnConfigurationChangedListener(n70 n70Var) {
        this.f18739e.addOnConfigurationChangedListener(n70Var);
    }

    @Override // p000.h33
    public final void addOnMultiWindowModeChangedListener(n70 n70Var) {
        this.f18739e.addOnMultiWindowModeChangedListener(n70Var);
    }

    @Override // p000.i33
    public final void addOnPictureInPictureModeChangedListener(n70 n70Var) {
        this.f18739e.addOnPictureInPictureModeChangedListener(n70Var);
    }

    @Override // p000.k33
    public final void addOnTrimMemoryListener(n70 n70Var) {
        this.f18739e.addOnTrimMemoryListener(n70Var);
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: b */
    public final View mo189b(int i) {
        return this.f18739e.findViewById(i);
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: c */
    public final boolean mo190c() {
        Window window = this.f18739e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000.InterfaceC2731r6
    public final AbstractC2691q6 getActivityResultRegistry() {
        return this.f18739e.getActivityResultRegistry();
    }

    @Override // p000.f72
    public final w62 getLifecycle() {
        return this.f18739e.mFragmentLifecycleRegistry;
    }

    @Override // p000.d33
    public final c33 getOnBackPressedDispatcher() {
        return this.f18739e.getOnBackPressedDispatcher();
    }

    @Override // p000.pt3
    public final kt3 getSavedStateRegistry() {
        return this.f18739e.getSavedStateRegistry();
    }

    @Override // p000.ts4
    public final ss4 getViewModelStore() {
        return this.f18739e.getViewModelStore();
    }

    @Override // p000.mj2
    public final void removeMenuProvider(fk2 fk2Var) {
        this.f18739e.removeMenuProvider(fk2Var);
    }

    @Override // p000.e33
    public final void removeOnConfigurationChangedListener(n70 n70Var) {
        this.f18739e.removeOnConfigurationChangedListener(n70Var);
    }

    @Override // p000.h33
    public final void removeOnMultiWindowModeChangedListener(n70 n70Var) {
        this.f18739e.removeOnMultiWindowModeChangedListener(n70Var);
    }

    @Override // p000.i33
    public final void removeOnPictureInPictureModeChangedListener(n70 n70Var) {
        this.f18739e.removeOnPictureInPictureModeChangedListener(n70Var);
    }

    @Override // p000.k33
    public final void removeOnTrimMemoryListener(n70 n70Var) {
        this.f18739e.removeOnTrimMemoryListener(n70Var);
    }
}
