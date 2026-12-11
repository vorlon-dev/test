package p000;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class pe4 {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal f13390a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public void mo8113a(String str, Object... objArr) {
        m8887e(3, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: b */
    public void mo8114b(Exception exc, String str, Object... objArr) {
        m8887e(6, exc, str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: c */
    public /* synthetic */ String mo7723c() {
        ThreadLocal threadLocal = this.f13390a;
        String str = (String) threadLocal.get();
        if (str != null) {
            threadLocal.remove();
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7724d(int i, String str, String str2);

    /* JADX INFO: renamed from: e */
    public final void m8887e(int i, Exception exc, String str, Object... objArr) {
        String string;
        String strMo7723c = mo7723c();
        if (str.length() != 0) {
            if (objArr.length != 0) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            if (exc != null) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) str);
                sb.append('\n');
                StringWriter stringWriter = new StringWriter(256);
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
                exc.printStackTrace(printWriter);
                printWriter.flush();
                String string2 = stringWriter.toString();
                string2.getClass();
                sb.append(string2);
                string = sb.toString();
            } else {
                string = str;
            }
        } else {
            if (exc == null) {
                return;
            }
            StringWriter stringWriter2 = new StringWriter(256);
            PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter2, false);
            exc.printStackTrace(printWriter2);
            printWriter2.flush();
            string = stringWriter2.toString();
            string.getClass();
        }
        mo7724d(i, strMo7723c, string);
    }

    /* JADX INFO: renamed from: f */
    public void mo8115f(String str, Object... objArr) {
        m8887e(5, null, str, Arrays.copyOf(objArr, objArr.length));
    }
}
