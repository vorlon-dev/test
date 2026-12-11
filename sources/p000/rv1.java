package p000;

import java.util.ArrayList;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rv1 implements vl1 {
    public static final C2766a Companion = new C2766a(null);

    /* JADX INFO: renamed from: a */
    public final uk1 f15027a;

    /* JADX INFO: renamed from: b */
    public final mp1 f15028b;

    /* JADX INFO: renamed from: c */
    public final ul1 f15029c;

    public rv1(uk1 uk1Var, mp1 mp1Var, ul1 ul1Var) {
        uk1Var.getClass();
        mp1Var.getClass();
        ul1Var.getClass();
        this.f15027a = uk1Var;
        this.f15028b = mp1Var;
        this.f15029c = ul1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9668a(z80 z80Var) {
        uv1 uv1Var;
        if (z80Var instanceof uv1) {
            uv1Var = (uv1) z80Var;
            int i = uv1Var.f17269d;
            if ((i & Integer.MIN_VALUE) != 0) {
                uv1Var.f17269d = i - Integer.MIN_VALUE;
            } else {
                uv1Var = new uv1(this, z80Var);
            }
        } else {
            uv1Var = new uv1(this, z80Var);
        }
        Object obj = uv1Var.f17267b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = uv1Var.f17269d;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList = uv1Var.f17266a;
            AbstractC2425a.m6890b(obj);
            return arrayList;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList2 = new ArrayList();
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        wv1 wv1Var = new wv1(this, arrayList2, null);
        uv1Var.f17266a = arrayList2;
        uv1Var.f17269d = 1;
        return ym4.m11678K(cj0Var, wv1Var, uv1Var) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }

    /* JADX INFO: renamed from: rv1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2766a {
        public /* synthetic */ C2766a(si0 si0Var) {
            this();
        }

        private C2766a() {
        }
    }
}
