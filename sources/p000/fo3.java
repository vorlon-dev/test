package p000;

import android.app.Activity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fo3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fh1 f5156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f5157b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo3(fh1 fh1Var, Activity activity) {
        super(0);
        this.f5156a = fh1Var;
        this.f5157b = activity;
    }

    @Override // p000.l91
    public final Object invoke() {
        d50 d50Var;
        C2644p6 c2644p6;
        C2644p6 c2644p7;
        fh1 fh1Var = this.f5156a;
        String str = fh1Var.f5044a;
        Activity activity = this.f5157b;
        activity.getClass();
        if (!((Boolean) fh1Var.f5046c.invoke()).booleanValue() && activity != (d50Var = fh1Var.f5048e) && fh1Var.f5051h && (activity instanceof d50)) {
            boolean z = false;
            if (d50Var != null && d50Var.isChangingConfigurations()) {
                z = true;
            }
            String strM7633i = n32.m7633i("Host activity changed while prompting for ", str, ". Rebinding.");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM7633i, null);
            d50 d50Var2 = (d50) activity;
            if (d50Var2.getActivityResultRegistry() != fh1Var.f5049f && (c2644p7 = fh1Var.f5050g) != null) {
                c2644p7.m8755b();
            }
            fh1Var.m3617a(d50Var2);
            if (!z && (c2644p6 = fh1Var.f5050g) != null) {
                c2644p6.m8754a(str);
            }
        }
        return Unit.INSTANCE;
    }
}
