package p000;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hl2 {

    /* JADX INFO: renamed from: a */
    public final bm0 f6694a;

    /* JADX INFO: renamed from: b */
    public final lx4 f6695b;

    /* JADX INFO: renamed from: c */
    public final HashMap f6696c;

    public hl2(Context context, lx4 lx4Var) {
        bm0 bm0Var = new bm0(context, 10);
        this.f6696c = new HashMap();
        this.f6694a = bm0Var;
        this.f6695b = lx4Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized xk4 m4526a(String str) {
        if (this.f6696c.containsKey(str)) {
            return (xk4) this.f6696c.get(str);
        }
        CctBackendFactory cctBackendFactoryM1556k = this.f6694a.m1556k(str);
        if (cctBackendFactoryM1556k == null) {
            return null;
        }
        lx4 lx4Var = this.f6695b;
        xk4 xk4VarCreate = cctBackendFactoryM1556k.create(new C3095zk((Context) lx4Var.f10255b, (dl4) lx4Var.f10256c, (dl4) lx4Var.f10257d, str));
        this.f6696c.put(str, xk4VarCreate);
        return xk4VarCreate;
    }
}
