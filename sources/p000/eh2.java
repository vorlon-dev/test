package p000;

import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eh2 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4407a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4408b;

    public /* synthetic */ eh2(Object obj, int i) {
        this.f4407a = i;
        this.f4408b = obj;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        switch (this.f4407a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                kl5 kl5Var = (kl5) this.f4408b;
                entry.getKey();
                return ((x91) kl5Var.f9339b).apply(entry.getValue());
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                hh2 hh2Var = (hh2) this.f4408b;
                hh2Var.getClass();
                entry2.getClass();
                return new fh2(entry2, hh2Var);
            case 2:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((z36) this.f4408b).f20283c)), (Throwable) obj);
                return null;
            case 3:
                p16 p16Var = (p16) obj;
                x96 x96Var = n46.f10971a;
                String str = (String) this.f4408b;
                i16 i16Var = (i16) p16Var.m8723t(str, k16.m6654u()).m282k();
                if (!Collections.unmodifiableList(((k16) i16Var.f18811b).m6655t()).contains("")) {
                    i16Var.m11220c();
                    ((k16) i16Var.f18811b).m6656v("");
                }
                n16 n16Var = (n16) p16Var.m282k();
                i16Var.m11220c();
                ((k16) i16Var.f18811b).m6657w("");
                k16 k16Var = (k16) i16Var.m11222e();
                n16Var.m11220c();
                ((p16) n16Var.f18811b).m8724v().put(str, k16Var);
                return (p16) n16Var.m11222e();
            default:
                y56 y56Var = (y56) this.f4408b;
                f16 f16Var = (f16) obj;
                kx4 kx4Var = new kx4();
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                try {
                    try {
                        synchronized (y56.f19430j) {
                            l66 l66Var = (l66) y56Var.f19435d.get();
                            Uri uri = y56Var.f19438g;
                            wx4 wx4Var = new wx4(f16Var.m3513t());
                            wx4Var.f18596c = new kx4[]{kx4Var};
                            l66Var.m7105a(uri, wx4Var);
                            y56Var.f19439h = f16Var.m3513t();
                            break;
                        }
                        synchronized (y56.f19431k) {
                            l66 l66Var2 = (l66) y56Var.f19435d.get();
                            Uri uri2 = y56Var.f19440i;
                            wx4 wx4Var2 = new wx4(f16Var.m3514u());
                            wx4Var2.f18596c = new kx4[]{kx4Var};
                            l66Var2.m7105a(uri2, wx4Var2);
                            f16Var.m3514u();
                            break;
                        }
                        StrictMode.setThreadPolicy(threadPolicy);
                        return null;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicy);
                    throw th;
                }
        }
    }
}
