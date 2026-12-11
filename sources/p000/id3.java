package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class id3 implements lb1 {
    public static final id3 INSTANCE;
    private static final ww3 descriptor;

    static {
        id3 id3Var = new id3();
        INSTANCE = id3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.VideoDetails", id3Var, 8);
        yd3Var.m11591j("videoId", false);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("author", false);
        yd3Var.m11591j("channelId", false);
        yd3Var.m11591j("lengthSeconds", false);
        yd3Var.m11591j("musicVideoType", false);
        yd3Var.m11591j("viewCount", false);
        yd3Var.m11591j("thumbnail", false);
        descriptor = yd3Var;
    }

    private id3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), e74Var, e74Var, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), ie4.INSTANCE};
    }

    @Override // p000.r42
    public final jd3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        jd3 jd3Var = null;
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        String str = null;
        String str2 = null;
        String strMo3021i2 = null;
        String strMo3021i3 = null;
        String str3 = null;
        String str4 = null;
        je4 je4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                    i |= 4;
                    break;
                case 3:
                    strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo3021i3 = p50VarMo3016c.mo3021i(ww3Var, 4);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str3);
                    i |= 32;
                    break;
                case 6:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str4);
                    i |= 64;
                    break;
                case 7:
                    je4Var = (je4) p50VarMo3016c.mo3035x(ww3Var, 7, ie4.INSTANCE, je4Var);
                    i |= 128;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return jd3Var;
            }
            jd3Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new jd3(i, strMo3021i, str, str2, strMo3021i2, strMo3021i3, str3, str4, je4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, jd3 jd3Var) {
        tr0Var.getClass();
        jd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, jd3Var.f8355a);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, jd3Var.f8356b);
        y64Var.mo9038i(ww3Var, 2, e74Var, jd3Var.f8357c);
        y64Var.m11502z(ww3Var, 3, jd3Var.f8358d);
        y64Var.m11502z(ww3Var, 4, jd3Var.f8359e);
        y64Var.mo9038i(ww3Var, 5, e74Var, jd3Var.f8360f);
        y64Var.mo9038i(ww3Var, 6, e74Var, jd3Var.f8361g);
        y64Var.m11501y(ww3Var, 7, ie4.INSTANCE, jd3Var.f8362h);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
