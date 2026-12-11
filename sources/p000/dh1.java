package p000;

import android.content.Context;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationServices;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dh1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public dr2 f3680a;

    /* JADX INFO: renamed from: b */
    public xg1 f3681b;

    /* JADX INFO: renamed from: c */
    public yl3 f3682c;

    /* JADX INFO: renamed from: d */
    public bm3 f3683d;

    /* JADX INFO: renamed from: e */
    public yl3 f3684e;

    /* JADX INFO: renamed from: f */
    public int f3685f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ xg1 f3686v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ yl3 f3687w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ bm3 f3688x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(xg1 xg1Var, yl3 yl3Var, bm3 bm3Var, Continuation<? super dh1> continuation) {
        super(2, continuation);
        this.f3686v = xg1Var;
        this.f3687w = yl3Var;
        this.f3688x = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new dh1(this.f3686v, this.f3687w, this.f3688x, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((dh1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:37:0x00c2, B:39:0x00ce, B:40:0x00e8), top: B:47:0x001b }] */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        xg1 xg1Var;
        bm3 bm3Var;
        yl3 yl3Var;
        dr2 dr2Var;
        dr2 dr2Var2;
        Object objReceive;
        yl3 yl3Var2;
        bm3 bm3Var2;
        xg1 xg1Var2;
        dr2 dr2Var3;
        yl3 yl3Var3;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f3685f;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                xg1Var = this.f3686v;
                fr2 fr2Var = xg1Var.f18951c;
                this.f3680a = fr2Var;
                this.f3681b = xg1Var;
                yl3 yl3Var4 = this.f3687w;
                this.f3682c = yl3Var4;
                bm3Var = this.f3688x;
                this.f3683d = bm3Var;
                this.f3685f = 1;
                if (fr2Var.m3855d(this) != coroutine_suspended) {
                    yl3Var = yl3Var4;
                    dr2Var = fr2Var;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                bm3 bm3Var3 = this.f3683d;
                yl3Var = this.f3682c;
                xg1 xg1Var3 = this.f3681b;
                dr2 dr2Var4 = this.f3680a;
                AbstractC2425a.m6890b(obj);
                bm3Var = bm3Var3;
                dr2Var = dr2Var4;
                xg1Var = xg1Var3;
            } else {
                if (i != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yl3Var2 = this.f3684e;
                bm3Var2 = this.f3683d;
                yl3Var3 = this.f3682c;
                xg1Var2 = this.f3681b;
                dr2Var2 = this.f3680a;
                try {
                    AbstractC2425a.m6890b(obj);
                    dr2Var3 = dr2Var2;
                    yl3Var2.f19827a = ((Boolean) obj).booleanValue();
                    dr2Var2 = dr2Var3;
                    if (yl3Var3.f19827a) {
                        xg1Var2.f18952d.m9398a(new ch1(xg1Var2));
                        xg1 xg1Var4 = (xg1) bm3Var2.f1638a;
                        ck1 ck1Var = xg1Var2.f18949a;
                        FusedLocationProviderClient fusedLocationProviderClient = xg1Var2.f18953e;
                        fusedLocationProviderClient.getClass();
                        new xg1.C3001b(xg1Var4, ck1Var, fusedLocationProviderClient);
                        dr2Var2 = dr2Var3;
                    }
                    Unit unit = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                }
            }
            if (xg1Var.f18953e != null) {
                pt4 pt4Var = new pt4();
                FusedLocationProviderClient fusedLocationProviderClient2 = xg1Var.f18953e;
                fusedLocationProviderClient2.getClass();
                fusedLocationProviderClient2.getLastLocation().addOnSuccessListener(new yg1()).addOnFailureListener(new zg1());
                this.f3680a = dr2Var;
                this.f3681b = xg1Var;
                this.f3682c = yl3Var;
                this.f3683d = bm3Var;
                this.f3684e = yl3Var;
                this.f3685f = 2;
                objReceive = pt4Var.f13669a.receive(this);
                if (objReceive != coroutine_suspended) {
                    yl3Var2 = yl3Var;
                    bm3Var2 = bm3Var;
                    xg1Var2 = xg1Var;
                    obj = objReceive;
                    dr2Var3 = dr2Var;
                    yl3Var3 = yl3Var2;
                    yl3Var2.f19827a = ((Boolean) obj).booleanValue();
                    dr2Var2 = dr2Var3;
                    if (yl3Var3.f19827a) {
                        xg1Var2.f18952d.m9398a(new ch1(xg1Var2));
                        xg1 xg1Var5 = (xg1) bm3Var2.f1638a;
                        ck1 ck1Var2 = xg1Var2.f18949a;
                        FusedLocationProviderClient fusedLocationProviderClient3 = xg1Var2.f18953e;
                        fusedLocationProviderClient3.getClass();
                        new xg1.C3001b(xg1Var5, ck1Var2, fusedLocationProviderClient3);
                        dr2Var2 = dr2Var3;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            try {
                try {
                    Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) xg1Var.f18949a).f3046e;
                    context.getClass();
                    xg1Var.f18953e = LocationServices.getFusedLocationProviderClient(context);
                    pt4 pt4Var2 = new pt4();
                    FusedLocationProviderClient fusedLocationProviderClient4 = xg1Var.f18953e;
                    fusedLocationProviderClient4.getClass();
                    fusedLocationProviderClient4.getLastLocation().addOnSuccessListener(new yg1()).addOnFailureListener(new zg1());
                    this.f3680a = dr2Var;
                    this.f3681b = xg1Var;
                    this.f3682c = yl3Var;
                    this.f3683d = bm3Var;
                    this.f3684e = yl3Var;
                    this.f3685f = 2;
                    try {
                        objReceive = pt4Var2.f13669a.receive(this);
                        if (objReceive != coroutine_suspended) {
                            yl3Var2 = yl3Var;
                            bm3Var2 = bm3Var;
                            xg1Var2 = xg1Var;
                            obj = objReceive;
                            dr2Var3 = dr2Var;
                            yl3Var3 = yl3Var2;
                            yl3Var2.f19827a = ((Boolean) obj).booleanValue();
                            dr2Var2 = dr2Var3;
                            if (yl3Var3.f19827a) {
                                xg1Var2.f18952d.m9398a(new ch1(xg1Var2));
                                xg1 xg1Var6 = (xg1) bm3Var2.f1638a;
                                ck1 ck1Var3 = xg1Var2.f18949a;
                                FusedLocationProviderClient fusedLocationProviderClient5 = xg1Var2.f18953e;
                                fusedLocationProviderClient5.getClass();
                                new xg1.C3001b(xg1Var6, ck1Var3, fusedLocationProviderClient5);
                                dr2Var2 = dr2Var3;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            ((fr2) dr2Var2).m3857f(null);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        dr2Var2 = dr2Var;
                        ((fr2) dr2Var2).m3857f(null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    dr2Var2 = dr2Var;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            } catch (Exception e) {
                qd2.m9189d("Huawei LocationServices getFusedLocationProviderClient failed! " + e);
                yl3Var.f19827a = false;
                dr2Var2 = dr2Var;
            }
        } catch (Throwable th4) {
            th = th4;
            dr2Var2 = dr2Var;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
        ((fr2) dr2Var2).m3857f(null);
        throw th;
    }
}
