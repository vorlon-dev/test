package p000;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ev4 extends q65 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f4614e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ gv4 f4615f;

    public /* synthetic */ ev4(gv4 gv4Var, int i) {
        this.f4614e = i;
        this.f4615f = gv4Var;
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: c */
    public final void mo3260c() {
        View view;
        int i = this.f4614e;
        gv4 gv4Var = this.f4615f;
        switch (i) {
            case 0:
                if (gv4Var.f6195o && (view = gv4Var.f6187g) != null) {
                    view.setTranslationY(0.0f);
                    gv4Var.f6184d.setTranslationY(0.0f);
                }
                gv4Var.f6184d.setVisibility(8);
                gv4Var.f6184d.setTransitioning(false);
                gv4Var.f6200t = null;
                kx4 kx4Var = gv4Var.f6191k;
                if (kx4Var != null) {
                    kx4Var.mo6988e(gv4Var.f6190j);
                    gv4Var.f6190j = null;
                    gv4Var.f6191k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = gv4Var.f6183c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = cs4.f3237a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                gv4Var.f6200t = null;
                gv4Var.f6184d.requestLayout();
                break;
        }
    }
}
