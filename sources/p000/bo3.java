package p000;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bo3 {

    /* JADX INFO: renamed from: a */
    public static final int f1652a;

    /* JADX INFO: renamed from: b */
    public static final int f1653b;

    static {
        int i;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        int i2 = 2;
        if (property != null && !property.isEmpty()) {
            int i3 = 0;
            while (true) {
                if (i3 >= 3) {
                    i = 1;
                    break;
                } else {
                    if (strArr[i3].equalsIgnoreCase(property)) {
                        i = 2;
                        break;
                    }
                    i3++;
                }
            }
        } else {
            i = 1;
            break;
        }
        f1652a = i;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                i2 = 1;
            } else if (property2.equalsIgnoreCase("ERROR")) {
                i2 = 4;
            } else if (property2.equalsIgnoreCase("WARN")) {
                i2 = 3;
            }
        }
        f1653b = i2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1590a(String str, Throwable th) {
        m1591b().println("SLF4J(E): ".concat(str));
        m1591b().println("SLF4J(E): Reported exception:");
        th.printStackTrace(m1591b());
    }

    /* JADX INFO: renamed from: b */
    public static PrintStream m1591b() {
        return ba0.m1357C(f1652a) != 1 ? System.err : System.out;
    }

    /* JADX INFO: renamed from: c */
    public static final void m1592c(String str) {
        if (ba0.m1357C(3) >= ba0.m1357C(f1653b)) {
            m1591b().println("SLF4J(W): ".concat(str));
        }
    }
}
