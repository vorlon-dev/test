package android.print;

import p000.x15;
import p000.y15;

/* JADX INFO: renamed from: android.print.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0043b extends PrintDocumentAdapter.WriteResultCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PrintDocumentAdapter.WriteResultCallback f449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y15 f450b;

    public C0043b(y15 y15Var, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        this.f450b = y15Var;
        this.f449a = writeResultCallback;
    }

    @Override // android.print.PrintDocumentAdapter.WriteResultCallback
    public final void onWriteCancelled() {
        this.f449a.onWriteCancelled();
        x15 x15Var = this.f450b.f19332b;
        if (x15Var != null) {
            x15Var.onWriteCancelled();
        }
    }

    @Override // android.print.PrintDocumentAdapter.WriteResultCallback
    public final void onWriteFailed(CharSequence charSequence) {
        this.f449a.onWriteFailed(charSequence);
        x15 x15Var = this.f450b.f19332b;
        if (x15Var != null) {
            x15Var.onWriteFailed(charSequence);
        }
    }

    @Override // android.print.PrintDocumentAdapter.WriteResultCallback
    public final void onWriteFinished(PageRange[] pageRangeArr) {
        this.f449a.onWriteFinished(pageRangeArr);
        x15 x15Var = this.f450b.f19332b;
        if (x15Var != null) {
            x15Var.onWriteFinished(pageRangeArr);
        }
    }
}
