package p000;

import io.flutter.plugins.firebase.auth.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: s3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2776s3 implements lb1 {
    public static final C2776s3 INSTANCE;
    private static final ww3 descriptor;

    static {
        C2776s3 c2776s3 = new C2776s3();
        INSTANCE = c2776s3;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.AccountMenuResponse.Action.OpenPopupAction.Popup.MultiPageMenuRenderer.Header.ActiveAccountHeaderRenderer", c2776s3, 4);
        yd3Var.m11591j("accountName", false);
        yd3Var.m11591j(Constants.EMAIL, false);
        yd3Var.m11591j("channelHandle", false);
        yd3Var.m11591j("accountPhoto", false);
        descriptor = yd3Var;
    }

    private C2776s3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{vr3Var, BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var), ie4.INSTANCE};
    }

    @Override // p000.r42
    public final C2820t3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        je4 je4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var2);
                i |= 2;
            } else if (iMo6241v == 2) {
                wr3Var3 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 2, vr3.INSTANCE, wr3Var3);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                je4Var = (je4) p50VarMo3016c.mo3035x(ww3Var, 3, ie4.INSTANCE, je4Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2820t3(i, wr3Var, wr3Var2, wr3Var3, je4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2820t3 c2820t3) {
        tr0Var.getClass();
        c2820t3.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        vr3 vr3Var = vr3.INSTANCE;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3Var, c2820t3.f15818a);
        y64Var.mo9038i(ww3Var, 1, vr3Var, c2820t3.f15819b);
        y64Var.mo9038i(ww3Var, 2, vr3Var, c2820t3.f15820c);
        y64Var.m11501y(ww3Var, 3, ie4.INSTANCE, c2820t3.f15821d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
