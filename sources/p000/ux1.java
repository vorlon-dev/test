package p000;

import androidx.media3.common.C0104C;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ux1 implements vx1 {

    /* JADX INFO: renamed from: a */
    public final long f17328a;

    /* JADX INFO: renamed from: b */
    public final int f17329b;

    public ux1(long j, int i) {
        this.f17328a = j;
        this.f17329b = i;
    }

    @Override // p000.vx1
    public final qx1 toInstant() {
        px1 px1Var = qx1.Companion;
        px1Var.getClass();
        qx1 qx1Var = qx1.f14435c;
        long j = qx1Var.f14437a;
        long j2 = this.f17328a;
        if (j2 >= j) {
            px1Var.getClass();
            qx1 qx1Var2 = qx1.f14436d;
            if (j2 <= qx1Var2.f14437a) {
                px1Var.getClass();
                long j3 = this.f17329b;
                long j4 = j3 / C0104C.NANOS_PER_SECOND;
                if ((j3 ^ C0104C.NANOS_PER_SECOND) < 0 && j4 * C0104C.NANOS_PER_SECOND != j3) {
                    j4--;
                }
                long j5 = j2 + j4;
                if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                    px1Var.getClass();
                    return j2 > 0 ? qx1Var2 : qx1Var;
                }
                if (j5 < -31557014167219200L) {
                    return qx1Var;
                }
                if (j5 > 31556889864403199L) {
                    return qx1Var2;
                }
                long j6 = j3 % C0104C.NANOS_PER_SECOND;
                return new qx1(j5, (int) (j6 + ((((j6 ^ C0104C.NANOS_PER_SECOND) & ((-j6) | j6)) >> 63) & C0104C.NANOS_PER_SECOND)));
            }
        }
        throw new sx1("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }
}
