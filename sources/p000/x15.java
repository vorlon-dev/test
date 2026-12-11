package p000;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x15 {
    public abstract void onFinish();

    public void onLayoutCancelled() {
    }

    public void onStart() {
    }

    public void onWriteCancelled() {
    }

    public void onLayoutFailed(CharSequence charSequence) {
    }

    public void onWriteFailed(CharSequence charSequence) {
    }

    public void onWriteFinished(PageRange[] pageRangeArr) {
    }

    public void onLayoutFinished(PrintDocumentInfo printDocumentInfo, boolean z) {
    }

    public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
    }

    public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
    }
}
