package p000;

import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class va2 extends C0019ad {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pa2 f17558a;

    public va2(pa2 pa2Var) {
        this.f17558a = pa2Var;
    }

    @Override // p000.C0019ad, p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) throws Exception {
        if (z) {
            return;
        }
        pa2 pa2Var = this.f17558a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) pa2Var.f13282b).f3043b.m9400e(this);
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        String str = pa2Var.f13286f;
        ck1 ck1Var = pa2Var.f13282b;
        androidUtils.getClass();
        boolean zM2595e = AndroidUtils.m2595e(str, true, ck1Var);
        pa2Var.f13283c.m8987a(Boolean.valueOf(zM2595e));
        pa2Var.f13285e.m9398a(new ua2(zM2595e));
    }
}
