package io.ktor.util.date;

import io.flutter.plugins.firebase.crashlytics.Constants;
import p000.C0522cg;
import p000.fy1;
import p000.im4;
import p000.lb1;
import p000.nh0;
import p000.p50;
import p000.q50;
import p000.r42;
import p000.tr0;
import p000.ve2;
import p000.w52;
import p000.ww3;
import p000.yd3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class GMTDate$$serializer implements lb1 {
    public static final GMTDate$$serializer INSTANCE;
    private static final ww3 descriptor;

    static {
        GMTDate$$serializer gMTDate$$serializer = new GMTDate$$serializer();
        INSTANCE = gMTDate$$serializer;
        yd3 yd3Var = new yd3("io.ktor.util.date.GMTDate", gMTDate$$serializer, 9);
        yd3Var.m11591j("seconds", false);
        yd3Var.m11591j("minutes", false);
        yd3Var.m11591j("hours", false);
        yd3Var.m11591j("dayOfWeek", false);
        yd3Var.m11591j("dayOfMonth", false);
        yd3Var.m11591j("dayOfYear", false);
        yd3Var.m11591j("month", false);
        yd3Var.m11591j("year", false);
        yd3Var.m11591j(Constants.TIMESTAMP, false);
        descriptor = yd3Var;
    }

    private GMTDate$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = GMTDate.$childSerializers;
        fy1 fy1Var = fy1.f5452a;
        return new r42[]{fy1Var, fy1Var, fy1Var, w52VarArr[3].getValue(), fy1Var, fy1Var, w52VarArr[6].getValue(), fy1Var, ve2.f17627a};
    }

    @Override // p000.r42
    public final GMTDate deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = GMTDate.$childSerializers;
        GMTDate gMTDate = null;
        int i = 0;
        int iMo3024l = 0;
        int iMo3024l2 = 0;
        int iMo3024l3 = 0;
        int iMo3024l4 = 0;
        int iMo3024l5 = 0;
        int iMo3024l6 = 0;
        WeekDay weekDay = null;
        long jMo3029q = 0;
        boolean z = true;
        Month month = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iMo3024l2 = p50VarMo3016c.mo3024l(ww3Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo3024l3 = p50VarMo3016c.mo3024l(ww3Var, 2);
                    i |= 4;
                    break;
                case 3:
                    weekDay = (WeekDay) p50VarMo3016c.mo3035x(ww3Var, 3, (r42) w52VarArr[3].getValue(), weekDay);
                    i |= 8;
                    break;
                case 4:
                    iMo3024l4 = p50VarMo3016c.mo3024l(ww3Var, 4);
                    i |= 16;
                    break;
                case 5:
                    iMo3024l5 = p50VarMo3016c.mo3024l(ww3Var, 5);
                    i |= 32;
                    break;
                case 6:
                    month = (Month) p50VarMo3016c.mo3035x(ww3Var, 6, (r42) w52VarArr[6].getValue(), month);
                    i |= 64;
                    break;
                case 7:
                    iMo3024l6 = p50VarMo3016c.mo3024l(ww3Var, 7);
                    i |= 128;
                    continue;
                case 8:
                    jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 8);
                    i |= 256;
                    continue;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return gMTDate;
            }
            gMTDate = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new GMTDate(i, iMo3024l, iMo3024l2, iMo3024l3, weekDay, iMo3024l4, iMo3024l5, month, iMo3024l6, jMo3029q, null);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, GMTDate gMTDate) {
        tr0Var.getClass();
        gMTDate.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        GMTDate.write$Self$ktor_utils(gMTDate, q50VarMo10107c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ /* synthetic */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
