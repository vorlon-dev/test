package p000;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lu5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f10195d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f10196e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f10197f;

    public lu5(zy5 zy5Var, Bundle bundle, oy5 oy5Var, oy5 oy5Var2, long j) {
        this.f10192a = 2;
        this.f10193b = bundle;
        this.f10194c = oy5Var;
        this.f10196e = oy5Var2;
        this.f10195d = j;
        Objects.requireNonNull(zy5Var);
        this.f10197f = zy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10192a;
        Object obj = this.f10196e;
        Object obj2 = this.f10194c;
        Object obj3 = this.f10197f;
        Object obj4 = this.f10193b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                iv5 iv5Var = (iv5) obj3;
                String str2 = (String) obj4;
                if (str2 != null) {
                    oy5 oy5Var = new oy5(this.f10195d, (String) obj, str2);
                    C0538b c0538b = iv5Var.f7556a;
                    c0538b.mo2084c().mo1242N();
                    String str3 = c0538b.f2479V;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    c0538b.f2479V = str;
                    c0538b.f2478U = oy5Var;
                } else {
                    C0538b c0538b2 = iv5Var.f7556a;
                    c0538b2.mo2084c().mo1242N();
                    String str4 = c0538b2.f2479V;
                    if (str4 == null || str4.equals(str)) {
                        c0538b2.f2479V = str;
                        c0538b2.f2478U = null;
                    }
                }
                break;
            case 1:
                zx5 zx5Var = (zx5) obj3;
                String str5 = (String) obj4;
                String str6 = (String) obj2;
                zx5Var.m12102Z(this.f10195d, this.f10196e, str5, str6);
                break;
            default:
                Bundle bundle = (Bundle) obj4;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                zy5 zy5Var = (zy5) obj3;
                j46 j46Var = ((gu5) zy5Var.f19021a).f6173x;
                gu5.m4321k(j46Var);
                zy5Var.m12124U((oy5) obj2, (oy5) obj, this.f10195d, true, j46Var.m6288Y("screen_view", bundle, null, false));
                break;
        }
    }

    public /* synthetic */ lu5(Object obj, String str, String str2, Object obj2, long j, int i) {
        this.f10192a = i;
        this.f10193b = str;
        this.f10194c = str2;
        this.f10196e = obj2;
        this.f10195d = j;
        this.f10197f = obj;
    }
}
