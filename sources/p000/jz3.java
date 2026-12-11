package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jz3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ kz3 f8813a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f8814b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz3(kz3 kz3Var, long j) {
        super(0);
        this.f8813a = kz3Var;
        this.f8814b = j;
    }

    @Override // p000.l91
    public final Object invoke() {
        zy3 zy3Var = this.f8813a.f9559e;
        if (zy3Var == null) {
            qd2.m9189d("SessionService.onUnfocused called before bootstrap; ignoring.");
        } else {
            long focusTime = this.f8814b - zy3Var.getFocusTime();
            fm2.m3688y(zy3Var, "activeDuration", zy3Var.getActiveDuration() + focusTime);
            gc2 gc2Var = gc2.DEBUG;
            StringBuilder sbM7640p = n32.m7640p(focusTime, "SessionService.onUnfocused adding time ", " for total: ");
            sbM7640p.append(zy3Var.getActiveDuration());
            qd2.m9187b(gc2Var, sbM7640p.toString());
        }
        return Unit.INSTANCE;
    }
}
