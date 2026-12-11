package p000;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: bl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0483bl {

    /* JADX INFO: renamed from: a */
    public String f1607a;

    /* JADX INFO: renamed from: b */
    public Object f1608b;

    /* JADX INFO: renamed from: c */
    public Object f1609c;

    /* JADX INFO: renamed from: d */
    public Object f1610d;

    /* JADX INFO: renamed from: e */
    public Object f1611e;

    /* JADX INFO: renamed from: f */
    public Serializable f1612f;

    /* JADX INFO: renamed from: g */
    public Object f1613g;

    /* JADX INFO: renamed from: h */
    public Object f1614h;

    /* JADX INFO: renamed from: i */
    public Object f1615i;

    /* JADX INFO: renamed from: j */
    public Object f1616j;

    /* JADX INFO: renamed from: a */
    public void m1511a(String str, String str2) {
        HashMap map = (HashMap) this.f1614h;
        if (map != null) {
            map.put(str, str2);
        } else {
            C0522cg.m1953m("Property \"autoMetadata\" has not been set");
        }
    }

    /* JADX INFO: renamed from: b */
    public C0527cl m1512b() {
        String strConcat = this.f1607a == null ? " transportName" : "";
        if (((sr0) this.f1611e) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.f1612f) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.f1613g) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f1614h) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new C0527cl(this.f1607a, (Integer) this.f1609c, (sr0) this.f1611e, ((Long) this.f1612f).longValue(), ((Long) this.f1613g).longValue(), (HashMap) this.f1614h, (Integer) this.f1610d, (String) this.f1608b, (byte[]) this.f1615i, (byte[]) this.f1616j);
        }
        C0522cg.m1953m("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022 A[Catch: all -> 0x0017, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x000f, B:13:0x001a, B:14:0x001c, B:16:0x0022, B:17:0x003f, B:18:0x0043), top: B:25:0x0003, inners: #0 }] */
    /* JADX INFO: renamed from: c */
    public ListenableFuture m1513c(u46 u46Var, Executor executor) {
        ListenableFuture listenableFuture;
        synchronized (this.f1614h) {
            ListenableFuture listenableFuture2 = (ListenableFuture) this.f1616j;
            if (listenableFuture2 == null || !listenableFuture2.isDone()) {
                if (((ListenableFuture) this.f1616j) == null) {
                    this.f1616j = va1.m10627e(((bm0) this.f1615i).m1566v(ad6.m333a(new m75(this, 12)), (vw3) this.f1610d));
                }
                listenableFuture = (ListenableFuture) this.f1616j;
            } else {
                try {
                    va1.m10624b((ListenableFuture) this.f1616j);
                } catch (ExecutionException unused) {
                    this.f1616j = null;
                }
                if (((ListenableFuture) this.f1616j) == null) {
                    this.f1616j = va1.m10627e(((bm0) this.f1615i).m1566v(ad6.m333a(new m75(this, 12)), (vw3) this.f1610d));
                }
                listenableFuture = (ListenableFuture) this.f1616j;
            }
            throw th;
        }
        return ((bm0) this.f1615i).m1566v(ad6.m333a(new by3(this, listenableFuture, u46Var, executor)), vm0.f17763a);
    }

    /* JADX INFO: renamed from: d */
    public o85 m1514d(Uri uri) throws IOException {
        z96 z96Var = (z96) this.f1609c;
        String str = this.f1607a;
        l66 l66Var = (l66) this.f1611e;
        try {
            try {
                p06 p06Var = (p06) this.f1613g;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5);
                sb.append("Read ");
                sb.append(str);
                String string = sb.toString();
                p06Var.getClass();
                xb6 xb6VarM8716a = p06.m8716a(string);
                try {
                    InputStream inputStreamM11687T = ym4.m11687T(l66Var.m7106b(uri));
                    try {
                        aa5 aa5VarM11541a = ((y95) ((qb5) z96Var.f20394a.mo285s(7))).m11541a(inputStreamM11687T, z96Var.f20395b);
                        if (inputStreamM11687T != null) {
                            inputStreamM11687T.close();
                        }
                        xb6VarM8716a.close();
                        return aa5VarM11541a;
                    } catch (Throwable th) {
                        if (inputStreamM11687T != null) {
                            try {
                                inputStreamM11687T.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        xb6VarM8716a.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e) {
                throw i15.m4794z(l66Var, uri, e, str);
            }
        } catch (FileNotFoundException e2) {
            lb4 lb4VarM7106b = l66Var.m7106b(uri);
            if (((g76) lb4VarM7106b.f9770b).mo4065b((Uri) lb4VarM7106b.f9773e)) {
                throw e2;
            }
            return z96Var.f20394a;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m1515e(Uri uri, Object obj) throws IOException {
        String str = this.f1607a;
        l66 l66Var = (l66) this.f1611e;
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".tmp")).build();
        try {
            p06 p06Var = (p06) this.f1613g;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
            sb.append("Write ");
            sb.append(str);
            String string = sb.toString();
            p06Var.getClass();
            xb6 xb6VarM8716a = p06.m8716a(string);
            try {
                kx4 kx4Var = new kx4();
                try {
                    lb4 lb4VarM7106b = l66Var.m7106b(uriBuild);
                    ArrayList arrayListM7137w = lb4VarM7106b.m7137w(((g76) lb4VarM7106b.f9770b).mo4067d((Uri) lb4VarM7106b.f9773e));
                    new kx4[]{kx4Var}[0].m6984E(arrayListM7137w);
                    OutputStream outputStream = (OutputStream) arrayListM7137w.get(0);
                    try {
                        ((o85) obj).m8009b(outputStream);
                        if (((y66) kx4Var.f9528b) == null) {
                            throw new b10("Cannot sync underlying stream");
                        }
                        ((OutputStream) kx4Var.f9527a).flush();
                        ((y66) kx4Var.f9528b).f19454a.getFD().sync();
                        outputStream.close();
                        xb6VarM8716a.close();
                        lb4 lb4VarM7106b2 = l66Var.m7106b(uriBuild);
                        lb4 lb4VarM7106b3 = l66Var.m7106b(uri);
                        g76 g76Var = (g76) lb4VarM7106b2.f9770b;
                        if (g76Var != ((g76) lb4VarM7106b3.f9770b)) {
                            throw new b10("Cannot rename file across backends");
                        }
                        g76Var.mo4069f((Uri) lb4VarM7106b2.f9773e, (Uri) lb4VarM7106b3.f9773e);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw i15.m4794z(l66Var, uri, e, str);
                }
            } catch (Throwable th3) {
                try {
                    xb6VarM8716a.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e2) {
            lb4 lb4VarM7106b4 = l66Var.m7106b(uriBuild);
            if (((g76) lb4VarM7106b4.f9770b).mo4065b((Uri) lb4VarM7106b4.f9773e)) {
                try {
                    lb4 lb4VarM7106b5 = l66Var.m7106b(uriBuild);
                    ((g76) lb4VarM7106b5.f9770b).mo4068e((Uri) lb4VarM7106b5.f9773e);
                } catch (IOException e3) {
                    e2.addSuppressed(e3);
                }
            }
            throw e2;
        }
    }
}
