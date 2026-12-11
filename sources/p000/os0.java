package p000;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class os0 extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public Dialog f12883a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f12884b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f12885c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f12884b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f12883a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f12885c == null) {
            Activity activity = getActivity();
            lh0.m7228k(activity);
            this.f12885c = new AlertDialog.Builder(activity).create();
        }
        return this.f12885c;
    }
}
