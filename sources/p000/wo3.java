package p000;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wo3 extends mz0 {
    private static final vo3 Companion = new vo3();

    /* JADX INFO: renamed from: e */
    public static final da3 f18483e;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f18484b;

    /* JADX INFO: renamed from: c */
    public final mz0 f18485c;

    /* JADX INFO: renamed from: d */
    public final bb4 f18486d;

    static {
        da3.Companion.getClass();
        f18483e = ca3.m1890a("/");
    }

    public wo3(ClassLoader classLoader) {
        v32 v32Var = mz0.f10890a;
        v32Var.getClass();
        this.f18484b = classLoader;
        this.f18485c = v32Var;
        this.f18486d = new bb4(new C2465le(this, 19));
    }

    /* JADX INFO: renamed from: W */
    public static boolean m11050W(c15 c15Var) {
        c15Var.getClass();
        return vo3.m10699a(Companion, c15Var.f1954a);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: L */
    public final List mo3269L(da3 da3Var) throws FileNotFoundException {
        da3 da3Var2 = f18483e;
        da3Var2.getClass();
        String strM4565s = AbstractC0500c.m1722b(da3Var2, da3Var, true).m2945c(da3Var2).f3548a.m4565s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (c93 c93Var : (List) this.f18486d.getValue()) {
            mz0 mz0Var = (mz0) c93Var.f2126a;
            da3 da3Var3 = (da3) c93Var.f2127b;
            try {
                List listMo3269L = mz0Var.mo3269L(da3Var3.m2946d(strM4565s));
                ArrayList<da3> arrayList = new ArrayList();
                for (Object obj : listMo3269L) {
                    if (vo3.m10699a(Companion, (da3) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                for (da3 da3Var4 : arrayList) {
                    Companion.getClass();
                    da3Var4.getClass();
                    String strReplace = o74.m7995p1(da3Var4.f3548a.m4565s(), da3Var3.f3548a.m4565s()).replace('\\', '/');
                    strReplace.getClass();
                    arrayList2.add(da3Var2.m2946d(strReplace));
                }
                h10.m4392v0(arrayList2, linkedHashSet);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return h10.m4386b1(linkedHashSet);
        }
        gu0.m4314e(da3Var, "file not found: ");
        return null;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: S */
    public final C1466g5 mo3270S(da3 da3Var) {
        da3Var.getClass();
        if (!vo3.m10699a(Companion, da3Var)) {
            return null;
        }
        da3 da3Var2 = f18483e;
        da3Var2.getClass();
        String strM4565s = AbstractC0500c.m1722b(da3Var2, da3Var, true).m2945c(da3Var2).f3548a.m4565s();
        for (c93 c93Var : (List) this.f18486d.getValue()) {
            C1466g5 c1466g5Mo3270S = ((mz0) c93Var.f2126a).mo3270S(((da3) c93Var.f2127b).m2946d(strM4565s));
            if (c1466g5Mo3270S != null) {
                return c1466g5Mo3270S;
            }
        }
        return null;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: T */
    public final u32 mo3271T(da3 da3Var) throws FileNotFoundException {
        if (!vo3.m10699a(Companion, da3Var)) {
            gu0.m4314e(da3Var, "file not found: ");
            return null;
        }
        da3 da3Var2 = f18483e;
        da3Var2.getClass();
        String strM4565s = AbstractC0500c.m1722b(da3Var2, da3Var, true).m2945c(da3Var2).f3548a.m4565s();
        Iterator it = ((List) this.f18486d.getValue()).iterator();
        while (it.hasNext()) {
            c93 c93Var = (c93) it.next();
            try {
                return ((mz0) c93Var.f2126a).mo3271T(((da3) c93Var.f2127b).m2946d(strM4565s));
            } catch (FileNotFoundException unused) {
            }
        }
        gu0.m4314e(da3Var, "file not found: ");
        return null;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: U */
    public final x34 mo3272U(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: V */
    public final h44 mo3273V(da3 da3Var) throws IOException {
        da3Var.getClass();
        if (!vo3.m10699a(Companion, da3Var)) {
            gu0.m4314e(da3Var, "file not found: ");
            return null;
        }
        da3 da3Var2 = f18483e;
        da3Var2.getClass();
        URL resource = this.f18484b.getResource(AbstractC0500c.m1722b(da3Var2, da3Var, false).m2945c(da3Var2).f3548a.m4565s());
        if (resource == null) {
            gu0.m4314e(da3Var, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return ym4.m11674G(inputStream);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: b */
    public final x34 mo3274b(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: i */
    public final void mo3275i(da3 da3Var, da3 da3Var2) throws IOException {
        da3Var.getClass();
        da3Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: o */
    public final void mo3276o(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: p */
    public final void mo3277p(da3 da3Var) throws IOException {
        da3Var.getClass();
        throw new IOException(this + " is read-only");
    }
}
