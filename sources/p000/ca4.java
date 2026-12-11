package p000;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ca4 extends rm0 {

    /* JADX INFO: renamed from: D */
    public Dialog f2142D;

    /* JADX INFO: renamed from: E */
    public DialogInterface.OnCancelListener f2143E;

    /* JADX INFO: renamed from: F */
    public AlertDialog f2144F;

    @Override // p000.rm0
    /* JADX INFO: renamed from: i */
    public final Dialog mo1892i() {
        Dialog dialog = this.f2142D;
        if (dialog != null) {
            return dialog;
        }
        this.f14884f = false;
        if (this.f2144F == null) {
            Context context = getContext();
            lh0.m7228k(context);
            this.f2144F = new AlertDialog.Builder(context).create();
        }
        return this.f2144F;
    }

    @Override // p000.rm0, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f2143E;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
