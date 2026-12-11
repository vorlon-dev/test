package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rd3 implements lb1 {
    public static final rd3 INSTANCE;
    private static final ww3 descriptor;

    static {
        rd3 rd3Var = new rd3();
        INSTANCE = rd3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.PlaylistPanelRenderer", rd3Var, 8);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("titleText", false);
        yd3Var.m11591j("shortBylineText", false);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("isInfinite", false);
        yd3Var.m11591j("numItemsToShow", false);
        yd3Var.m11591j("playlistId", false);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private rd3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = ud3.f16913i;
        e74 e74Var = e74.f4140a;
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var), w52VarArr[3].getValue(), BuiltinSerializersKt.m6900b(C0489bq.f1675a), BuiltinSerializersKt.m6900b(fy1.f5452a), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b((r42) w52VarArr[7].getValue())};
    }

    @Override // p000.r42
    public final ud3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = ud3.f16913i;
        ud3 ud3Var = null;
        boolean z = true;
        List list = null;
        String str = null;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        List list2 = null;
        Boolean bool = null;
        Integer num = null;
        String str2 = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                    i |= 1;
                    break;
                case 1:
                    wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var);
                    i |= 2;
                    break;
                case 2:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 2, vr3.INSTANCE, wr3Var2);
                    i |= 4;
                    break;
                case 3:
                    list2 = (List) p50VarMo3016c.mo3035x(ww3Var, 3, (r42) w52VarArr[3].getValue(), list2);
                    i |= 8;
                    break;
                case 4:
                    bool = (Boolean) p50VarMo3016c.mo3026n(ww3Var, 4, C0489bq.f1675a, bool);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 5, fy1.f5452a, num);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str2);
                    i |= 64;
                    break;
                case 7:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 7, (r42) w52VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return ud3Var;
            }
            ud3Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ud3(i, str, wr3Var, wr3Var2, list2, bool, num, str2, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ud3 ud3Var) {
        tr0Var.getClass();
        ud3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = ud3.f16913i;
        e74 e74Var = e74.f4140a;
        q50VarMo10107c.mo9038i(ww3Var, 0, e74Var, ud3Var.f16914a);
        vr3 vr3Var = vr3.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 1, vr3Var, ud3Var.f16915b);
        q50VarMo10107c.mo9038i(ww3Var, 2, vr3Var, ud3Var.f16916c);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 3, (r42) w52VarArr[3].getValue(), ud3Var.f16917d);
        q50VarMo10107c.mo9038i(ww3Var, 4, C0489bq.f1675a, ud3Var.f16918e);
        q50VarMo10107c.mo9038i(ww3Var, 5, fy1.f5452a, ud3Var.f16919f);
        q50VarMo10107c.mo9038i(ww3Var, 6, e74Var, ud3Var.f16920g);
        q50VarMo10107c.mo9038i(ww3Var, 7, (r42) w52VarArr[7].getValue(), ud3Var.f16921h);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
