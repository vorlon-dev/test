package p000;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: pw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2675pw implements ra1 {

    /* JADX INFO: renamed from: a */
    public final fa0 f13720a;

    /* JADX INFO: renamed from: b */
    public final int f13721b;

    /* JADX INFO: renamed from: c */
    public final EnumC2805ss f13722c;

    public AbstractC2675pw(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        this.f13720a = fa0Var;
        this.f13721b = i;
        this.f13722c = enumC2805ss;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // p000.ra1
    /* JADX INFO: renamed from: b */
    public final x21 mo3321b(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        fa0 fa0Var2 = this.f13720a;
        fa0 fa0VarPlus = fa0Var.plus(fa0Var2);
        EnumC2805ss enumC2805ss2 = EnumC2805ss.f15665a;
        EnumC2805ss enumC2805ss3 = this.f13722c;
        int i2 = this.f13721b;
        if (enumC2805ss == enumC2805ss2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC2805ss = enumC2805ss3;
        }
        return (nz1.m7903b(fa0VarPlus, fa0Var2) && i == i2 && enumC2805ss == enumC2805ss3) ? this : mo3949e(fa0VarPlus, i, enumC2805ss);
    }

    /* JADX INFO: renamed from: c */
    public String mo7586c() {
        return null;
    }

    @Override // p000.x21
    public Object collect(y21 y21Var, Continuation continuation) throws Throwable {
        Object objM10298q = u30.m10298q(new C2631ow(y21Var, this, (Continuation) null, 0), continuation);
        return objM10298q == vz1.getCOROUTINE_SUSPENDED() ? objM10298q : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo3948d(pg3 pg3Var, Continuation continuation);

    /* JADX INFO: renamed from: e */
    public abstract AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss);

    /* JADX INFO: renamed from: f */
    public pl3 mo7587f(qa0 qa0Var) {
        int i = this.f13721b;
        if (i == -3) {
            i = -2;
        }
        ba1 c2131iv = new C2131iv(this, null, 1);
        og3 og3Var = new og3(vx5.m10770i(qa0Var, this.f13720a), pd6.m8854a(i, this.f13722c, 4), true, true);
        og3Var.m10544Q(sa0.f15292c, og3Var, c2131iv);
        return og3Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo7586c = mo7586c();
        if (strMo7586c != null) {
            arrayList.add(strMo7586c);
        }
        jr0 jr0Var = jr0.f8629a;
        fa0 fa0Var = this.f13720a;
        if (fa0Var != jr0Var) {
            arrayList.add("context=" + fa0Var);
        }
        int i = this.f13721b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        EnumC2805ss enumC2805ss = EnumC2805ss.f15665a;
        EnumC2805ss enumC2805ss2 = this.f13722c;
        if (enumC2805ss2 != enumC2805ss) {
            arrayList.add("onBufferOverflow=" + enumC2805ss2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return ba0.m1379r(sb, h10.m4367I0(arrayList, ", ", null, null, null, 62), ']');
    }
}
