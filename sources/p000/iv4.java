package p000;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iv4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ iv4 f7553a = new iv4();

    /* JADX INFO: renamed from: b */
    public static final bb4 f7554b;

    /* JADX INFO: renamed from: c */
    public static final sn5 f7555c;

    static {
        fm3.m3701a(jv4.class).m3239f();
        f7554b = new bb4(C2553n6.f10984c);
        f7555c = sn5.f15605b;
    }

    /* JADX INFO: renamed from: a */
    public static gr3 m5754a(Context context) {
        context.getClass();
        av4 av4Var = (av4) f7554b.getValue();
        if (av4Var == null) {
            s24.Companion.getClass();
            if (s24.f15143c == null) {
                ReentrantLock reentrantLock = s24.f15144d;
                reentrantLock.lock();
                try {
                    if (s24.f15143c == null) {
                        p24 p24Var = null;
                        try {
                            p24.Companion.getClass();
                            gr4 gr4VarM7948c = o24.m7948c();
                            if (gr4VarM7948c != null) {
                                gr4.Companion.getClass();
                                gr4 gr4Var = gr4.f6100f;
                                gr4Var.getClass();
                                Object value = gr4VarM7948c.f6105e.getValue();
                                value.getClass();
                                Object value2 = gr4Var.f6105e.getValue();
                                value2.getClass();
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    p24 p24Var2 = new p24(context);
                                    if (p24Var2.m8730e()) {
                                        p24Var = p24Var2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        s24.f15143c = new s24(p24Var);
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            av4Var = s24.f15143c;
            av4Var.getClass();
        }
        int i = pw4.f13733a;
        gr3 gr3Var = new gr3(av4Var);
        f7555c.getClass();
        return gr3Var;
    }
}
