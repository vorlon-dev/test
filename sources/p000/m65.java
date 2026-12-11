package p000;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m65 {

    /* JADX INFO: renamed from: a */
    public static final n65 f10380a;

    static {
        n65 n65Var;
        try {
            n65Var = s65.f15216a;
        } catch (NoClassDefFoundError unused) {
            n65Var = null;
        }
        if (n65Var == null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 3; i++) {
                String str = n65.f11001a[i];
                try {
                    n65Var = (n65) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    th = th;
                    sb.append('\n');
                    sb.append(str);
                    sb.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb.append(th);
                }
            }
            throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
        }
        f10380a = n65Var;
    }
}
