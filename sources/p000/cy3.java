package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cy3 implements lb1 {
    public static final cy3 INSTANCE;
    private static final ww3 descriptor;

    static {
        cy3 cy3Var = new cy3();
        INSTANCE = cy3Var;
        yd3 yd3Var = new yd3("com.google.firebase.sessions.settings.SessionConfigs", cy3Var, 5);
        yd3Var.m11591j("sessionsEnabled", false);
        yd3Var.m11591j("sessionSamplingRate", false);
        yd3Var.m11591j("sessionTimeoutSeconds", false);
        yd3Var.m11591j("cacheDurationSeconds", false);
        yd3Var.m11591j("cacheUpdatedTimeSeconds", false);
        descriptor = yd3Var;
    }

    private cy3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(C0489bq.f1675a);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(jo0.f8586a);
        fy1 fy1Var = fy1.f5452a;
        return new r42[]{r42VarM6900b, r42VarM6900b2, BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(ve2.f17627a)};
    }

    @Override // p000.r42
    public final dy3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                bool = (Boolean) p50VarMo3016c.mo3026n(ww3Var, 0, C0489bq.f1675a, bool);
                i |= 1;
            } else if (iMo6241v == 1) {
                d = (Double) p50VarMo3016c.mo3026n(ww3Var, 1, jo0.f8586a, d);
                i |= 2;
            } else if (iMo6241v == 2) {
                num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 2, fy1.f5452a, num);
                i |= 4;
            } else if (iMo6241v == 3) {
                num2 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 3, fy1.f5452a, num2);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                l = (Long) p50VarMo3016c.mo3026n(ww3Var, 4, ve2.f17627a, l);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new dy3(i, bool, d, num, num2, l);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, dy3 dy3Var) {
        tr0Var.getClass();
        dy3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, C0489bq.f1675a, dy3Var.f3970a);
        q50VarMo10107c.mo9038i(ww3Var, 1, jo0.f8586a, dy3Var.f3971b);
        fy1 fy1Var = fy1.f5452a;
        q50VarMo10107c.mo9038i(ww3Var, 2, fy1Var, dy3Var.f3972c);
        q50VarMo10107c.mo9038i(ww3Var, 3, fy1Var, dy3Var.f3973d);
        q50VarMo10107c.mo9038i(ww3Var, 4, ve2.f17627a, dy3Var.f3974e);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
