package p000;

import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iz3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ kz3 f7669a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f7670b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f7671c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz3(kz3 kz3Var, boolean z, long j) {
        super(0);
        this.f7669a = kz3Var;
        this.f7670b = z;
        this.f7671c = j;
    }

    @Override // p000.l91
    public final Object invoke() {
        kz3 kz3Var = this.f7669a;
        qt0 qt0Var = kz3Var.f9558d;
        gc2 gc2Var = gc2.DEBUG;
        StringBuilder sb = new StringBuilder("SessionService.onFocus() - fired from start: ");
        boolean z = this.f7670b;
        sb.append(z);
        qd2.m9187b(gc2Var, sb.toString());
        zy3 zy3Var = kz3Var.f9559e;
        if (zy3Var == null) {
            qd2.m9189d("SessionService.onFocus called before bootstrap; ignoring.");
        } else {
            if (!kz3Var.f9562w) {
                kz3Var.f9562w = true;
                kz3Var.m7012e();
            }
            boolean zIsValid = zy3Var.isValid();
            long j = this.f7671c;
            if (zIsValid) {
                fm2.m3688y(zy3Var, "focusTime", j);
                qt0Var.m9398a(hz3.f6875a);
            } else {
                kz3Var.f9561v = z;
                String string = UUID.randomUUID().toString();
                string.getClass();
                fm2.m3679E(zy3Var, "sessionId", string, 12);
                fm2.m3688y(zy3Var, "startTime", j);
                fm2.m3688y(zy3Var, "focusTime", zy3Var.getStartTime());
                fm2.m3685v(zy3Var, "isValid", true, 12);
                qd2.m9188c(gc2Var, "SessionService: New session started at " + zy3Var.getStartTime(), null);
                qt0Var.m9398a(gz3.f6259a);
            }
        }
        return Unit.INSTANCE;
    }
}
