package p000;

import android.content.Context;
import java.io.File;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g91 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5701b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g91(Object obj, int i) {
        super(0);
        this.f5700a = i;
        this.f5701b = obj;
    }

    @Override // p000.l91
    public final Object invoke() {
        f91 f91Var;
        int i = this.f5700a;
        Object obj = this.f5701b;
        switch (i) {
            case 0:
                h91 h91Var = (h91) obj;
                Context context = h91Var.f6432a;
                String str = h91Var.f6433b;
                if (str == null || !h91Var.f6435d) {
                    f91Var = new f91(context, h91Var.f6433b, new gr3(12, (byte) 0), h91Var.f6434c, h91Var.f6436e);
                } else {
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    f91Var = new f91(context, new File(noBackupFilesDir, str).getAbsolutePath(), new gr3(12, (byte) 0), h91Var.f6434c, h91Var.f6436e);
                }
                f91Var.setWriteAheadLoggingEnabled(h91Var.f6438v);
                return f91Var;
            case 1:
                s14 s14Var = (s14) obj;
                String strMo401b = s14Var.mo401b();
                br3 br3Var = s14Var.f15122a;
                br3Var.getClass();
                br3Var.m1614a();
                br3Var.m1615b();
                return br3Var.m1617g().getWritableDatabase().m232o(strMo401b);
            default:
                gr4 gr4Var = (gr4) obj;
                return BigInteger.valueOf(gr4Var.f6101a).shiftLeft(32).or(BigInteger.valueOf(gr4Var.f6102b)).shiftLeft(32).or(BigInteger.valueOf(gr4Var.f6103c));
        }
    }
}
