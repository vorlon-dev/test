package p000;

import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xj3 implements ry0 {

    /* JADX INFO: renamed from: c */
    public static final Charset f19023c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final File f19024a;

    /* JADX INFO: renamed from: b */
    public wj3 f19025b;

    public xj3(File file) {
        this.f19024a = file;
    }

    @Override // p000.ry0
    /* JADX INFO: renamed from: a */
    public final void mo6380a() {
        u30.m10294o(this.f19025b, "There was a problem closing the Crashlytics log file.");
        this.f19025b = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m11324b() {
        File file = this.f19024a;
        if (this.f19025b == null) {
            try {
                this.f19025b = new wj3(file);
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // p000.ry0
    /* JADX INFO: renamed from: i */
    public final String mo6388i() {
        C2990x7 c2990x7;
        byte[] bArr;
        boolean z = false;
        if (this.f19024a.exists()) {
            m11324b();
            wj3 wj3Var = this.f19025b;
            if (wj3Var == null) {
                c2990x7 = null;
            } else {
                int[] iArr = {0};
                byte[] bArr2 = new byte[wj3Var.m11035U()];
                try {
                    this.f19025b.m11040o(new kx4(bArr2, iArr, z));
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e);
                }
                c2990x7 = new C2990x7(bArr2, iArr[0], 4);
            }
        } else {
            c2990x7 = null;
        }
        if (c2990x7 == null) {
            bArr = null;
        } else {
            int i = c2990x7.f18754b;
            bArr = new byte[i];
            System.arraycopy((byte[]) c2990x7.f18755c, 0, bArr, 0, i);
        }
        if (bArr != null) {
            return new String(bArr, f19023c);
        }
        return null;
    }

    @Override // p000.ry0
    /* JADX INFO: renamed from: s */
    public final void mo6395s(long j, String str) {
        m11324b();
        if (this.f19025b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "...".concat(str.substring(str.length() - 16384));
            }
            this.f19025b.m11038b(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", ServerSentEventKt.SPACE).replaceAll("\n", ServerSentEventKt.SPACE)).getBytes(f19023c));
            while (!this.f19025b.m11041p() && this.f19025b.m11035U() > 65536) {
                this.f19025b.m11032Q();
            }
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
        }
    }
}
