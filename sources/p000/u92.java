package p000;

import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u92 extends r92 {

    /* JADX INFO: renamed from: a */
    public final f72 f16838a;

    /* JADX INFO: renamed from: b */
    public final t92 f16839b;

    public u92(f72 f72Var, ss4 ss4Var) {
        this.f16838a = f72Var;
        t71 t71Var = t92.f15956d;
        ss4Var.getClass();
        t71Var.getClass();
        pd0 pd0Var = pd0.f13341b;
        pd0Var.getClass();
        lb4 lb4Var = new lb4(ss4Var, t71Var, pd0Var);
        C1337dz c1337dzM3701a = fm3.m3701a(t92.class);
        String strM3238e = c1337dzM3701a.m3238e();
        if (strM3238e != null) {
            this.f16839b = (t92) lb4Var.m7123h(c1337dzM3701a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM3238e));
        } else {
            C0522cg.m1952l("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10337b(String str, PrintWriter printWriter) {
        t92 t92Var = this.f16839b;
        if (t92Var.f15957b.f10970c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i = 0;
        while (true) {
            n44 n44Var = t92Var.f15957b;
            if (i >= n44Var.f10970c) {
                return;
            }
            s92 s92Var = (s92) n44Var.f10969b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(t92Var.f15957b.f10968a[i]);
            printWriter.print(": ");
            printWriter.println(s92Var.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(s92Var.f15254l);
            j55 j55Var = s92Var.f15254l;
            String strConcat = str2.concat("  ");
            j55Var.getClass();
            printWriter.print(strConcat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(j55Var.f8193a);
            if (j55Var.f8194b || j55Var.f8197e) {
                printWriter.print(strConcat);
                printWriter.print("mStarted=");
                printWriter.print(j55Var.f8194b);
                printWriter.print(" mContentChanged=");
                printWriter.print(j55Var.f8197e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (j55Var.f8195c || j55Var.f8196d) {
                printWriter.print(strConcat);
                printWriter.print("mAbandoned=");
                printWriter.print(j55Var.f8195c);
                printWriter.print(" mReset=");
                printWriter.println(j55Var.f8196d);
            }
            if (j55Var.f8199g != null) {
                printWriter.print(strConcat);
                printWriter.print("mTask=");
                printWriter.print(j55Var.f8199g);
                printWriter.print(" waiting=");
                j55Var.f8199g.getClass();
                printWriter.println(false);
            }
            if (j55Var.f8200h != null) {
                printWriter.print(strConcat);
                printWriter.print("mCancellingTask=");
                printWriter.print(j55Var.f8200h);
                printWriter.print(" waiting=");
                j55Var.f8200h.getClass();
                printWriter.println(false);
            }
            if (s92Var.f15256n != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(s92Var.f15256n);
                l50 l50Var = s92Var.f15256n;
                String strConcat2 = str2.concat("  ");
                l50Var.getClass();
                printWriter.print(strConcat2);
                printWriter.print("mDeliveredData=");
                printWriter.println(l50Var.f9678b);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            j55 j55Var2 = s92Var.f15254l;
            Object obj = s92Var.f7064e;
            Object obj2 = obj != i92.f7059k ? obj : null;
            j55Var2.getClass();
            StringBuilder sb = new StringBuilder(64);
            jd1.m6426e(obj2, sb);
            sb.append("}");
            printWriter.println(sb.toString());
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(s92Var.f7062c > 0);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        jd1.m6426e(this.f16838a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
