package p000;

import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n06 {

    /* JADX INFO: renamed from: c */
    public static final n06 f10917c = new n06(b06.f1241b, wz5.m11139A());

    /* JADX INFO: renamed from: a */
    public final b06 f10918a;

    /* JADX INFO: renamed from: b */
    public final wz5 f10919b;

    public n06(b06 b06Var, wz5 wz5Var) {
        b06Var.getClass();
        this.f10918a = b06Var;
        this.f10919b = wz5Var;
    }

    /* JADX INFO: renamed from: a */
    public static n06 m7607a(y85 y85Var, boolean z) throws pa5 {
        b06 b06VarM1307a;
        int iMo10865V = y85Var.mo10865V();
        int i = 1;
        if (iMo10865V > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iMo10865V).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(iMo10865V);
            sb.append(". Current version is: 1");
            throw new pa5(sb.toString());
        }
        y85Var.mo10865V();
        int iMo10868a = y85Var.mo10868a(y85Var.mo10863R());
        o95 o95Var = o95.f11676a;
        int i2 = q85.f13994a;
        wz5 wz5VarM11140z = wz5.m11140z(y85Var, o95.f11677b);
        y85Var.mo10870b(iMo10868a);
        zz5 zz5Var = new zz5();
        Inflater inflater = zz5Var.f20870a;
        try {
            if (z) {
                int iMo10868a2 = y85Var.mo10868a(y85Var.mo10863R());
                int iMo10871c = y85Var.mo10871c();
                try {
                    b06VarM1307a = b06.m1307a(y85.m11534h(new InflaterInputStream(new C2671ps(zz5Var, y85Var), inflater, iMo10871c < 0 ? 4096 : Math.min(iMo10871c, 4096)), 4096));
                    inflater.reset();
                    if (y85Var.mo10871c() != 0) {
                        throw new pa5("Unexpected bytes remaining after FlagsBlob parsing.");
                    }
                    y85Var.mo10870b(iMo10868a2);
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            } else {
                inflater.setInput(y85Var.mo10862Q());
                try {
                    b06VarM1307a = b06.m1307a(y85.m11534h(new C2671ps(zz5Var, i), 4096));
                    inflater.reset();
                } catch (Throwable th2) {
                    inflater.reset();
                    throw th2;
                }
            }
            zz5Var.close();
            return new n06(b06VarM1307a, wz5VarM11140z);
        } catch (Throwable th3) {
            try {
                zz5Var.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
