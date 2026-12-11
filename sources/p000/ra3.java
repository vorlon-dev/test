package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ra3 extends hs4 {
    public static final C2736a Companion = new C2736a(null);

    /* JADX INFO: renamed from: b */
    public final bb4 f14666b = tx3.m10191s(C2737b.f14672a);

    /* JADX INFO: renamed from: c */
    public final bb4 f14667c = new bb4(new C2738c());

    /* JADX INFO: renamed from: d */
    public final e64 f14668d;

    /* JADX INFO: renamed from: e */
    public final jl3 f14669e;

    /* JADX INFO: renamed from: f */
    public final e64 f14670f;

    /* JADX INFO: renamed from: g */
    public String f14671g;

    /* JADX INFO: renamed from: ra3$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2737b extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C2737b f14672a = new C2737b();

        public C2737b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            m33.f10330a.getClass();
            return (ko3) m33.m7373e().mo3527a(ko3.class);
        }
    }

    /* JADX INFO: renamed from: ra3$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2738c extends o52 implements l91 {
        public C2738c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            C2736a c2736a = ra3.Companion;
            return (qa3) ((ko3) ra3.this.f14666b.getValue()).f9367g.getValue();
        }
    }

    public ra3() {
        Boolean bool = Boolean.FALSE;
        e64 e64VarM8856b = pd6.m8856b(bool);
        this.f14668d = e64VarM8856b;
        this.f14669e = new jl3(e64VarM8856b);
        this.f14670f = pd6.m8856b(bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m9487e(PermissionsActivity permissionsActivity, String str, String str2, z80 z80Var) {
        sa3 sa3Var;
        if (z80Var instanceof sa3) {
            sa3Var = (sa3) z80Var;
            int i = sa3Var.f15304f;
            if ((i & Integer.MIN_VALUE) != 0) {
                sa3Var.f15304f = i - Integer.MIN_VALUE;
            } else {
                sa3Var = new sa3(this, z80Var);
            }
        } else {
            sa3Var = new sa3(this, z80Var);
        }
        Object objM7376h = sa3Var.f15302d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = sa3Var.f15304f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM7376h);
            sa3Var.f15299a = this;
            sa3Var.f15300b = str;
            sa3Var.f15301c = str2;
            sa3Var.f15304f = 1;
            objM7376h = m33.m7376h(permissionsActivity, sa3Var);
            if (objM7376h == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = sa3Var.f15301c;
            str = sa3Var.f15300b;
            this = sa3Var.f15299a;
            AbstractC2425a.m6890b(objM7376h);
        }
        if (!((Boolean) objM7376h).booleanValue()) {
            e64 e64Var = this.f14668d;
            Boolean bool = Boolean.TRUE;
            e64Var.getClass();
            e64Var.m3323d(null, bool);
            return Boolean.FALSE;
        }
        if (str != null && str2 != null) {
            this.f14671g = str;
            return Boolean.TRUE;
        }
        e64 e64Var2 = this.f14668d;
        Boolean bool2 = Boolean.TRUE;
        e64Var2.getClass();
        e64Var2.m3323d(null, bool2);
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: ra3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2736a {
        public /* synthetic */ C2736a(si0 si0Var) {
            this();
        }

        private C2736a() {
        }
    }

    @Override // p000.hs4
    /* JADX INFO: renamed from: d */
    public final void mo4553d() {
    }
}
