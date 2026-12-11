package p000;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: b9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0463b9 implements Drawable.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1380e9 f1385a;

    public C0463b9(C1380e9 c1380e9) {
        this.f1385a = c1380e9;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f1385a.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.f1385a.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f1385a.unscheduleSelf(runnable);
    }
}
