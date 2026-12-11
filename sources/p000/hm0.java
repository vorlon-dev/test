package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hm0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public dr2 f6699a;

    /* JADX INFO: renamed from: b */
    public im0 f6700b;

    /* JADX INFO: renamed from: c */
    public int f6701c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ im0 f6702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm0(im0 im0Var, Continuation<? super hm0> continuation) {
        super(1, continuation);
        this.f6702d = im0Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new hm0(this.f6702d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((hm0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x0017, TryCatch #2 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0051, B:24:0x005f, B:26:0x0064, B:25:0x0062), top: B:40:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[Catch: all -> 0x0017, TryCatch #2 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0051, B:24:0x005f, B:26:0x0064, B:25:0x0062), top: B:40:0x0013 }] */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        im0 im0Var;
        fr2 fr2Var;
        dr2 dr2Var;
        dr2 dr2Var2;
        ro1 ro1Var;
        im0 im0Var2;
        jj3 jj3Var;
        boolean zMo2010i;
        o94 o94Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6701c;
        try {
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    im0Var = this.f6702d;
                    fr2Var = im0Var.f7306f;
                    this.f6699a = fr2Var;
                    this.f6700b = im0Var;
                    this.f6701c = 1;
                    if (fr2Var.m3855d(this) != coroutine_suspended) {
                    }
                    dr2Var = fr2Var;
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    im0Var2 = this.f6700b;
                    dr2Var2 = this.f6699a;
                    try {
                        AbstractC2425a.m6890b(obj);
                        dr2Var2 = dr2Var2;
                        jj3Var = (jj3) obj;
                        zMo2010i = im0Var2.f7304d.mo2010i();
                        kp1 kp1Var = im0Var2.f7305e;
                        String str = jj3Var.f8501a;
                        if (zMo2010i) {
                            o94Var = jj3Var.f8502b;
                        } else {
                            o94Var = o94.NO_PERMISSION;
                        }
                        ((a94) kp1Var).m235a(str, o94Var);
                        Unit unit = Unit.INSTANCE;
                        ((fr2) dr2Var2).m3857f(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        ((fr2) dr2Var2).m3857f(null);
                        throw th;
                    }
                }
                im0 im0Var3 = this.f6700b;
                dr2 dr2Var3 = this.f6699a;
                AbstractC2425a.m6890b(obj);
                im0Var = im0Var3;
                dr2Var = dr2Var3;
                Object objM4948a = ((ij3) ro1Var).m4948a(this);
                if (objM4948a != coroutine_suspended) {
                    im0Var2 = im0Var;
                    obj = objM4948a;
                    dr2Var2 = dr2Var;
                    jj3Var = (jj3) obj;
                    zMo2010i = im0Var2.f7304d.mo2010i();
                    kp1 kp1Var2 = im0Var2.f7305e;
                    String str2 = jj3Var.f8501a;
                    if (zMo2010i) {
                        o94Var = jj3Var.f8502b;
                    } else {
                        o94Var = o94.NO_PERMISSION;
                    }
                    ((a94) kp1Var2).m235a(str2, o94Var);
                    Unit unit2 = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    return Unit.INSTANCE;
                }
                dr2Var = fr2Var;
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                dr2Var2 = dr2Var;
                ((fr2) dr2Var2).m3857f(null);
                throw th;
            }
            dr2Var = fr2Var;
            ro1Var = im0Var.f7303c;
            this.f6699a = dr2Var;
            this.f6700b = im0Var;
            this.f6701c = 2;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
