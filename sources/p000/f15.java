package p000;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f15 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4736a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bm3 f4737b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ll3 f4738c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ bm3 f4739d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bm3 f4740e;

    public /* synthetic */ f15(ll3 ll3Var, bm3 bm3Var, bm3 bm3Var2, bm3 bm3Var3) {
        this.f4738c = ll3Var;
        this.f4737b = bm3Var;
        this.f4739d = bm3Var2;
        this.f4740e = bm3Var3;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i = this.f4736a;
        bm3 bm3Var = this.f4740e;
        bm3 bm3Var2 = this.f4739d;
        ll3 ll3Var = this.f4738c;
        bm3 bm3Var3 = this.f4737b;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        gu0.m4318i("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    byte b = ll3Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue < j) {
                        gu0.m4318i("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    if (z) {
                        bm3Var3.f1638a = Integer.valueOf(ll3Var.m7266i());
                    }
                    if (z2) {
                        bm3Var2.f1638a = Integer.valueOf(ll3Var.m7266i());
                    }
                    if (z3) {
                        bm3Var.f1638a = Integer.valueOf(ll3Var.m7266i());
                    }
                }
                return Unit.INSTANCE;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 1) {
                    if (bm3Var3.f1638a != null) {
                        gu0.m4318i("bad zip: NTFS extra attribute tag 0x0001 repeated");
                        return null;
                    }
                    if (jLongValue2 != 24) {
                        gu0.m4318i("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                        return null;
                    }
                    bm3Var3.f1638a = Long.valueOf(ll3Var.m7267o());
                    bm3Var2.f1638a = Long.valueOf(ll3Var.m7267o());
                    bm3Var.f1638a = Long.valueOf(ll3Var.m7267o());
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ f15(bm3 bm3Var, ll3 ll3Var, bm3 bm3Var2, bm3 bm3Var3) {
        this.f4737b = bm3Var;
        this.f4738c = ll3Var;
        this.f4739d = bm3Var2;
        this.f4740e = bm3Var3;
    }
}
