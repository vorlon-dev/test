package p000;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lj2 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, dk2 {

    /* JADX INFO: renamed from: a */
    public e84 f9983a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC3036y7 f9984b;

    /* JADX INFO: renamed from: c */
    public g82 f9985c;

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public final void mo3127c(kj2 kj2Var, boolean z) {
        DialogInterfaceC3036y7 dialogInterfaceC3036y7;
        if ((z || kj2Var == this.f9983a) && (dialogInterfaceC3036y7 = this.f9984b) != null) {
            dialogInterfaceC3036y7.dismiss();
        }
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public final boolean mo3128g(kj2 kj2Var) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        e84 e84Var = this.f9983a;
        g82 g82Var = this.f9985c;
        if (g82Var.f5691f == null) {
            g82Var.f5691f = new f82(g82Var);
        }
        e84Var.m6837q(g82Var.f5691f.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f9985c.mo1267c(this.f9983a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        e84 e84Var = this.f9983a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f9984b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f9984b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                e84Var.m6831c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return e84Var.performShortcut(i, keyEvent, 0);
    }
}
