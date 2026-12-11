package p000;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.C0042a;
import android.print.C0043b;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y15 extends PrintDocumentAdapter {

    /* JADX INFO: renamed from: a */
    public final PrintDocumentAdapter f19331a;

    /* JADX INFO: renamed from: b */
    public final x15 f19332b;

    public y15(PrintDocumentAdapter printDocumentAdapter, x15 x15Var) {
        this.f19331a = printDocumentAdapter;
        this.f19332b = x15Var;
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onFinish() {
        this.f19331a.onFinish();
        x15 x15Var = this.f19332b;
        if (x15Var != null) {
            x15Var.onFinish();
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        this.f19331a.onLayout(printAttributes, printAttributes2, cancellationSignal, new C0042a(this, layoutResultCallback), bundle);
        x15 x15Var = this.f19332b;
        if (x15Var != null) {
            x15Var.onLayout(printAttributes, printAttributes2, cancellationSignal, layoutResultCallback, bundle);
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onStart() {
        this.f19331a.onStart();
        x15 x15Var = this.f19332b;
        if (x15Var != null) {
            x15Var.onStart();
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        this.f19331a.onWrite(pageRangeArr, parcelFileDescriptor, cancellationSignal, new C0043b(this, writeResultCallback));
        x15 x15Var = this.f19332b;
        if (x15Var != null) {
            x15Var.onWrite(pageRangeArr, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }
}
