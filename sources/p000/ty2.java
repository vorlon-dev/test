package p000;

import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ty2 extends C0019ad {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iy2 f16599a;

    public ty2(iy2 iy2Var) {
        this.f16599a = iy2Var;
    }

    @Override // p000.C0019ad, p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) throws Exception {
        if (z) {
            return;
        }
        iy2 iy2Var = this.f16599a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) iy2Var.f7621c).f3043b.m9400e(this);
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        ck1 ck1Var = iy2Var.f7621c;
        androidUtils.getClass();
        iy2Var.m5807i(AndroidUtils.m2595e("android.permission.POST_NOTIFICATIONS", true, ck1Var));
    }
}
