package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yi3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ri3 f19704a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi3(ri3 ri3Var) {
        super(0);
        this.f19704a = ri3Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f19704a.f14782d).f3046e;
        context.getClass();
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return Integer.valueOf(i);
    }
}
