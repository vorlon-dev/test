package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y14 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19328a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f19329b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a24 f19330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y14(a24 a24Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f19328a = i;
        this.f19330c = a24Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f19328a;
        a24 a24Var = this.f19330c;
        switch (i) {
            case 0:
                y14 y14Var = new y14(a24Var, continuation, 0);
                y14Var.f19329b = obj;
                return y14Var;
            default:
                y14 y14Var2 = new y14(a24Var, continuation, 1);
                y14Var2.f19329b = obj;
                return y14Var2;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        fy3 fy3Var = (fy3) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19328a) {
            case 0:
                break;
        }
        return ((y14) create(fy3Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i = this.f19328a;
        a24 a24Var = this.f19330c;
        vz1.getCOROUTINE_SUSPENDED();
        switch (i) {
            case 0:
                AbstractC2425a.m6890b(obj);
                fy3 fy3Var = (fy3) this.f19329b;
                a24Var.f40d.getClass();
                return fy3.m3981a(fy3Var, null, ue4.m10375a(), null, 5);
            default:
                AbstractC2425a.m6890b(obj);
                fy3 fy3Var2 = (fy3) this.f19329b;
                bg3 bg3Var = a24Var.f42f;
                boolean zM126e = a24Var.m126e(fy3Var2);
                Map mapM1458b = fy3Var2.f5461c;
                if (mapM1458b != null) {
                    bg3Var.getClass();
                    z = false;
                    if (!bg3Var.f1525f) {
                        ArrayList<cg3> arrayListM11156c = AbstractC2985x2.m11156c(bg3Var.f1520a);
                        ArrayList arrayList = new ArrayList();
                        for (cg3 cg3Var : arrayListM11156c) {
                            zf3 zf3Var = (zf3) mapM1458b.get(cg3Var.f2240a);
                            c93 c93Var = zf3Var != null ? new c93(cg3Var, zf3Var) : null;
                            if (c93Var != null) {
                                arrayList.add(c93Var);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            z = true;
                        } else {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    c93 c93Var2 = (c93) it.next();
                                    cg3 cg3Var2 = (cg3) c93Var2.f2126a;
                                    zf3 zf3Var2 = (zf3) c93Var2.f2127b;
                                    boolean zM7903b = nz1.m7903b(bg3Var.m1457a(), cg3Var2.f2240a);
                                    int i2 = cg3Var2.f2241b;
                                    if (zM7903b) {
                                        if (i2 != zf3Var2.f20483a || !nz1.m7903b((String) bg3Var.f1523d.getValue(), zf3Var2.f20484b)) {
                                        }
                                    } else if (i2 != zf3Var2.f20483a) {
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        }
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean zM125d = a24Var.m125d(fy3Var2);
                if (z) {
                    mapM1458b = bg3Var.m1458b(nr0.f11321a);
                } else if (zM125d) {
                    mapM1458b = bg3Var.m1458b(mapM1458b);
                }
                iy3 iy3Var = z ? null : fy3Var2.f5459a;
                if (!zM126e && !z) {
                    return zM125d ? fy3.m3981a(fy3Var2, null, null, bg3Var.m1458b(mapM1458b), 3) : fy3Var2;
                }
                iy3 iy3VarM9709a = a24Var.f38b.m9709a(iy3Var);
                qy3 qy3Var = (qy3) a24Var.f39c;
                ym4.m11704s(u30.m10266a(qy3Var.f14459e), null, new oy3(qy3Var, iy3VarM9709a, null), 3);
                bg3Var.f1525f = true;
                return new fy3(iy3VarM9709a, null, mapM1458b);
        }
    }
}
