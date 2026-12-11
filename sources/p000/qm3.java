package p000;

import java.lang.reflect.Method;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class qm3 {

    /* JADX INFO: renamed from: b */
    public static final boolean f14242b;

    /* JADX INFO: renamed from: a */
    public final Pattern f14243a;

    static {
        boolean z = false;
        try {
            try {
                Class<?> cls = Class.forName("fa3", false, qm3.class.getClassLoader());
                try {
                    Class<?> cls2 = Class.forName("java.lang.Module");
                    Method method = Class.class.getMethod("getModule", null);
                    Object objInvoke = method.invoke(qm3.class, null);
                    Object objInvoke2 = method.invoke(cls, null);
                    if (!((Boolean) cls2.getMethod("canRead", cls2).invoke(objInvoke, objInvoke2)).booleanValue()) {
                        cls2.getMethod("addReads", cls2).invoke(objInvoke, objInvoke2);
                    }
                } catch (ClassNotFoundException unused) {
                }
                z = true;
            } catch (ClassNotFoundException unused2) {
            }
        } catch (ReflectiveOperationException e) {
            System.err.println("Warning: (bug? please report) couldn't access re2j from jsoup due to modules: " + e);
        }
        f14242b = z;
    }

    public qm3(Pattern pattern) {
        this.f14243a = pattern;
    }

    /* JADX INFO: renamed from: a */
    public static qm3 m9292a(String str) {
        if (!f14242b || !Boolean.parseBoolean(System.getProperty("jsoup.useRe2j", "true"))) {
            try {
                return new qm3(Pattern.compile(str));
            } catch (PatternSyntaxException e) {
                throw new pq4("Pattern syntax error: " + e.getMessage());
            }
        }
        try {
            return new zk3(fa3.m3584a(str));
        } catch (OutOfMemoryError | StackOverflowError e2) {
            throw new pq4("Pattern complexity error: " + e2.getMessage());
        } catch (RuntimeException e3) {
            throw new pq4("Pattern syntax error: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public om3 mo9293b(String str) {
        return new nm3(this.f14243a.matcher(str), 0);
    }

    public String toString() {
        return this.f14243a.toString();
    }
}
