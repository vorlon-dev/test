package io.ktor.util;

import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import p000.f12;
import p000.fa0;
import p000.ia0;
import p000.rl5;
import p000.v74;
import p000.w94;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CoroutinesUtilsKt {
    public static final fa0 SilentSupervisor(f12 f12Var) {
        return rl5.m9600t(new w94(f12Var), new C2019xf907d825(ia0.f7095a));
    }

    public static /* synthetic */ fa0 SilentSupervisor$default(f12 f12Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f12Var = null;
        }
        return SilentSupervisor(f12Var);
    }

    public static final void printDebugTree(f12 f12Var, int i) {
        f12Var.getClass();
        System.out.println((Object) (v74.m10602P0(i, ServerSentEventKt.SPACE) + f12Var));
        Iterator it = f12Var.getChildren().iterator();
        while (it.hasNext()) {
            printDebugTree((f12) it.next(), i + 2);
        }
        if (i == 0) {
            System.out.println();
        }
    }

    public static /* synthetic */ void printDebugTree$default(f12 f12Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        printDebugTree(f12Var, i);
    }
}
