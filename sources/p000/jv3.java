package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jv3 implements lb1 {
    public static final jv3 INSTANCE;
    private static final ww3 descriptor;

    static {
        jv3 jv3Var = new jv3();
        INSTANCE = jv3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SectionListRenderer.Content", jv3Var, 9);
        yd3Var.m11591j("musicCarouselShelfRenderer", false);
        yd3Var.m11592k(new u80(new String[]{"musicImmersiveCarouselShelfRenderer"}, 2));
        yd3Var.m11591j("musicShelfRenderer", false);
        yd3Var.m11591j("musicCardShelfRenderer", false);
        yd3Var.m11591j("musicPlaylistShelfRenderer", false);
        yd3Var.m11591j("musicDescriptionShelfRenderer", false);
        yd3Var.m11591j("musicResponsiveHeaderRenderer", false);
        yd3Var.m11591j("musicEditablePlaylistDetailHeaderRenderer", false);
        yd3Var.m11591j("gridRenderer", false);
        yd3Var.m11591j("itemSectionRenderer", false);
        descriptor = yd3Var;
    }

    private jv3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ho2.INSTANCE), BuiltinSerializersKt.m6900b(pq2.INSTANCE), BuiltinSerializersKt.m6900b(zn2.INSTANCE), BuiltinSerializersKt.m6900b(jp2.INSTANCE), BuiltinSerializersKt.m6900b(po2.INSTANCE), BuiltinSerializersKt.m6900b(tp2.INSTANCE), BuiltinSerializersKt.m6900b(to2.INSTANCE), BuiltinSerializersKt.m6900b(xe1.INSTANCE), BuiltinSerializersKt.m6900b(j02.INSTANCE)};
    }

    @Override // p000.r42
    public final kv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        kv3 kv3Var = null;
        boolean z = true;
        m02 m02Var = null;
        oo2 oo2Var = null;
        sq2 sq2Var = null;
        go2 go2Var = null;
        kp2 kp2Var = null;
        qo2 qo2Var = null;
        yp2 yp2Var = null;
        yo2 yo2Var = null;
        ef1 ef1Var = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    oo2Var = (oo2) p50VarMo3016c.mo3026n(ww3Var, 0, ho2.INSTANCE, oo2Var);
                    i |= 1;
                    break;
                case 1:
                    sq2Var = (sq2) p50VarMo3016c.mo3026n(ww3Var, 1, pq2.INSTANCE, sq2Var);
                    i |= 2;
                    break;
                case 2:
                    go2Var = (go2) p50VarMo3016c.mo3026n(ww3Var, 2, zn2.INSTANCE, go2Var);
                    i |= 4;
                    break;
                case 3:
                    kp2Var = (kp2) p50VarMo3016c.mo3026n(ww3Var, 3, jp2.INSTANCE, kp2Var);
                    i |= 8;
                    break;
                case 4:
                    qo2Var = (qo2) p50VarMo3016c.mo3026n(ww3Var, 4, po2.INSTANCE, qo2Var);
                    i |= 16;
                    break;
                case 5:
                    yp2Var = (yp2) p50VarMo3016c.mo3026n(ww3Var, 5, tp2.INSTANCE, yp2Var);
                    i |= 32;
                    break;
                case 6:
                    yo2Var = (yo2) p50VarMo3016c.mo3026n(ww3Var, 6, to2.INSTANCE, yo2Var);
                    i |= 64;
                    break;
                case 7:
                    ef1Var = (ef1) p50VarMo3016c.mo3026n(ww3Var, 7, xe1.INSTANCE, ef1Var);
                    i |= 128;
                    break;
                case 8:
                    m02Var = (m02) p50VarMo3016c.mo3026n(ww3Var, 8, j02.INSTANCE, m02Var);
                    i |= 256;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return kv3Var;
            }
            kv3Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new kv3(i, oo2Var, sq2Var, go2Var, kp2Var, qo2Var, yp2Var, yo2Var, ef1Var, m02Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, kv3 kv3Var) {
        tr0Var.getClass();
        kv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ho2.INSTANCE, kv3Var.f9483a);
        q50VarMo10107c.mo9038i(ww3Var, 1, pq2.INSTANCE, kv3Var.f9484b);
        q50VarMo10107c.mo9038i(ww3Var, 2, zn2.INSTANCE, kv3Var.f9485c);
        q50VarMo10107c.mo9038i(ww3Var, 3, jp2.INSTANCE, kv3Var.f9486d);
        q50VarMo10107c.mo9038i(ww3Var, 4, po2.INSTANCE, kv3Var.f9487e);
        q50VarMo10107c.mo9038i(ww3Var, 5, tp2.INSTANCE, kv3Var.f9488f);
        q50VarMo10107c.mo9038i(ww3Var, 6, to2.INSTANCE, kv3Var.f9489g);
        q50VarMo10107c.mo9038i(ww3Var, 7, xe1.INSTANCE, kv3Var.f9490h);
        q50VarMo10107c.mo9038i(ww3Var, 8, j02.INSTANCE, kv3Var.f9491i);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
