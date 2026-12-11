package p000;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Toolbar f20568b;

    public /* synthetic */ zi4(Toolbar toolbar, int i) {
        this.f20567a = i;
        this.f20568b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f20567a;
        Toolbar toolbar = this.f20568b;
        switch (i) {
            case 0:
                bj4 bj4Var = toolbar.f603e0;
                rj2 rj2Var = bj4Var == null ? null : bj4Var.f1575b;
                if (rj2Var != null) {
                    rj2Var.collapseActionView();
                }
                break;
            default:
                toolbar.m474m();
                break;
        }
    }
}
