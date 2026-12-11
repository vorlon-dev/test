package p000;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class om0 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rm0 f12780a;

    public om0(rm0 rm0Var) {
        this.f12780a = rm0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rm0 rm0Var = this.f12780a;
        Dialog dialog = rm0Var.f14888y;
        if (dialog != null) {
            rm0Var.onCancel(dialog);
        }
    }
}
