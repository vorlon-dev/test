package p000;

import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou4 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ i13 f12947a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou4(i13 i13Var) {
        super(0);
        this.f12947a = i13Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        i13 i13Var = this.f12947a;
        try {
            ViewParent parent = i13Var.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(i13Var);
            }
            i13Var.stopLoading();
            i13Var.removeAllViews();
            i13Var.destroy();
        } catch (RuntimeException e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "Error destroying IAM WebView", e);
        }
        return Unit.INSTANCE;
    }
}
