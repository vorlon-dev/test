package p000;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pm0 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rm0 f13530a;

    public pm0(rm0 rm0Var) {
        this.f13530a = rm0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        rm0 rm0Var = this.f13530a;
        Dialog dialog = rm0Var.f14888y;
        if (dialog != null) {
            rm0Var.onDismiss(dialog);
        }
    }
}
