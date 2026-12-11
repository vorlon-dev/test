package android.print;

import p000.x15;
import p000.y15;

/* JADX INFO: renamed from: android.print.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0042a extends PrintDocumentAdapter.LayoutResultCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback f447a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y15 f448b;

    public C0042a(y15 y15Var, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
        this.f448b = y15Var;
        this.f447a = layoutResultCallback;
    }

    @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
    public final void onLayoutCancelled() {
        this.f447a.onLayoutCancelled();
        x15 x15Var = this.f448b.f19332b;
        if (x15Var != null) {
            x15Var.onLayoutCancelled();
        }
    }

    @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
    public final void onLayoutFailed(CharSequence charSequence) {
        this.f447a.onLayoutFailed(charSequence);
        x15 x15Var = this.f448b.f19332b;
        if (x15Var != null) {
            x15Var.onLayoutFailed(charSequence);
        }
    }

    @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
    public final void onLayoutFinished(PrintDocumentInfo printDocumentInfo, boolean z) {
        this.f447a.onLayoutFinished(printDocumentInfo, z);
        x15 x15Var = this.f448b.f19332b;
        if (x15Var != null) {
            x15Var.onLayoutFinished(printDocumentInfo, z);
        }
    }
}
