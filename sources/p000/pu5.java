package p000;

import com.google.android.gms.measurement.internal.C0538b;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pu5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13698a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13699b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f13700c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f13701d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ iv5 f13702e;

    public /* synthetic */ pu5(iv5 iv5Var, String str, String str2, String str3, int i) {
        this.f13698a = i;
        this.f13699b = str;
        this.f13700c = str2;
        this.f13701d = str3;
        this.f13702e = iv5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f13698a;
        String str = this.f13701d;
        String str2 = this.f13700c;
        String str3 = this.f13699b;
        iv5 iv5Var = this.f13702e;
        switch (i) {
            case 0:
                iv5Var.f7556a.m2076W();
                qj5 qj5Var = iv5Var.f7556a.f2485c;
                C0538b.m2059U(qj5Var);
                return qj5Var.m9242M0(str3, str2, str);
            case 1:
                iv5Var.f7556a.m2076W();
                qj5 qj5Var2 = iv5Var.f7556a.f2485c;
                C0538b.m2059U(qj5Var2);
                return qj5Var2.m9242M0(str3, str2, str);
            case 2:
                iv5Var.f7556a.m2076W();
                qj5 qj5Var3 = iv5Var.f7556a.f2485c;
                C0538b.m2059U(qj5Var3);
                return qj5Var3.m9246Q0(str3, str2, str);
            default:
                iv5Var.f7556a.m2076W();
                qj5 qj5Var4 = iv5Var.f7556a.f2485c;
                C0538b.m2059U(qj5Var4);
                return qj5Var4.m9246Q0(str3, str2, str);
        }
    }
}
