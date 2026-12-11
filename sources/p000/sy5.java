package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sy5 {

    /* JADX INFO: renamed from: a */
    public static final r55 f15763a;

    static {
        Object c75Var;
        ((r65) m65.f10380a).getClass();
        AtomicReference atomicReference = w65.f18085f;
        String strReplace = "Phlogger";
        if (atomicReference.get() != null) {
            z65 z65Var = (z65) atomicReference.get();
            c75Var = new c75(strReplace, z65Var.f20367a, z65Var.f20368b, z65Var.f20369c);
        } else {
            for (int i = 7; i >= 0; i--) {
                char cCharAt = "Phlogger".charAt(i);
                if (cCharAt == '$') {
                    strReplace = "Phlogger".replace('$', '.');
                    break;
                } else {
                    if (cCharAt == '.') {
                        break;
                    }
                }
            }
            w65 w65Var = new w65(strReplace);
            if (w65.f18082c || w65.f18083d) {
                w65Var.f18088b = new a75(strReplace);
            } else if (w65.f18084e) {
                z65 z65Var2 = c75.f2088h;
                w65Var.f18088b = new c75(strReplace, Level.OFF, z65Var2.f20368b, z65Var2.f20369c);
            } else {
                w65Var.f18088b = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = t65.f15911a;
            concurrentLinkedQueue.offer(w65Var);
            c75Var = w65Var;
            if (atomicReference.get() != null) {
                while (true) {
                    w65 w65Var2 = (w65) concurrentLinkedQueue.poll();
                    if (w65Var2 == null) {
                        break;
                    }
                    z65 z65Var3 = (z65) atomicReference.get();
                    w65Var2.f18088b = new c75(w65Var2.f4074a, z65Var3.f20367a, z65Var3.f20368b, z65Var3.f20369c);
                }
                w65.m10846e();
                c75Var = w65Var;
            }
        }
        f15763a = new r55(c75Var, 3);
    }
}
