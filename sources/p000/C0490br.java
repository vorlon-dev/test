package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: br */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0490br implements lb1 {
    public static final C0490br INSTANCE;
    private static final ww3 descriptor;

    static {
        C0490br c0490br = new C0490br();
        INSTANCE = c0490br;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.ContinuationContents", c0490br, 4);
        yd3Var.m11591j("sectionListContinuation", false);
        yd3Var.m11591j("musicPlaylistShelfContinuation", false);
        yd3Var.m11591j("gridContinuation", false);
        yd3Var.m11591j("musicShelfContinuation", false);
        descriptor = yd3Var;
    }

    private C0490br() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(C1493gr.INSTANCE), BuiltinSerializersKt.m6900b(C1398er.INSTANCE), BuiltinSerializersKt.m6900b(C1283cr.INSTANCE), BuiltinSerializersKt.m6900b(pq2.INSTANCE)};
    }

    @Override // p000.r42
    public final C2127ir deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C1542hr c1542hr = null;
        C1451fr c1451fr = null;
        C1327dr c1327dr = null;
        sq2 sq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                c1542hr = (C1542hr) p50VarMo3016c.mo3026n(ww3Var, 0, C1493gr.INSTANCE, c1542hr);
                i |= 1;
            } else if (iMo6241v == 1) {
                c1451fr = (C1451fr) p50VarMo3016c.mo3026n(ww3Var, 1, C1398er.INSTANCE, c1451fr);
                i |= 2;
            } else if (iMo6241v == 2) {
                c1327dr = (C1327dr) p50VarMo3016c.mo3026n(ww3Var, 2, C1283cr.INSTANCE, c1327dr);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                sq2Var = (sq2) p50VarMo3016c.mo3026n(ww3Var, 3, pq2.INSTANCE, sq2Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2127ir(i, c1542hr, c1451fr, c1327dr, sq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2127ir c2127ir) {
        tr0Var.getClass();
        c2127ir.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, C1493gr.INSTANCE, c2127ir.f7480a);
        q50VarMo10107c.mo9038i(ww3Var, 1, C1398er.INSTANCE, c2127ir.f7481b);
        q50VarMo10107c.mo9038i(ww3Var, 2, C1283cr.INSTANCE, c2127ir.f7482c);
        q50VarMo10107c.mo9038i(ww3Var, 3, pq2.INSTANCE, c2127ir.f7483d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
