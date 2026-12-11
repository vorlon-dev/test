package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jp2 implements lb1 {
    public static final jp2 INSTANCE;
    private static final ww3 descriptor;

    static {
        jp2 jp2Var = new jp2();
        INSTANCE = jp2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicPlaylistShelfRenderer", jp2Var, 4);
        yd3Var.m11591j("playlistId", false);
        yd3Var.m11591j("contents", true);
        yd3Var.m11591j("collapsedItemCount", true);
        yd3Var.m11591j("continuations", true);
        descriptor = yd3Var;
    }

    private jp2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = kp2.f9388e;
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), w52VarArr[1].getValue(), BuiltinSerializersKt.m6900b(fy1.f5452a), BuiltinSerializersKt.m6900b((r42) w52VarArr[3].getValue())};
    }

    @Override // p000.r42
    public final kp2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = kp2.f9388e;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        Integer num = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo6241v == 2) {
                num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 2, fy1.f5452a, num);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 3, (r42) w52VarArr[3].getValue(), list2);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new kp2(i, str, list, num, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, kp2 kp2Var) {
        tr0Var.getClass();
        kp2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = kp2.f9388e;
        e74 e74Var = e74.f4140a;
        String str = kp2Var.f9389a;
        List list = kp2Var.f9392d;
        Integer num = kp2Var.f9391c;
        List list2 = kp2Var.f9390b;
        q50VarMo10107c.mo9038i(ww3Var, 0, e74Var, str);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(list2, mr0.f10746a)) {
            ((y64) q50VarMo10107c).m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || num != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, fy1.f5452a, num);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || list != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, (r42) w52VarArr[3].getValue(), list);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
