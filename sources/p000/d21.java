package p000;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import p008j$.nio.file.Files;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.p010io.FileRetargetClass;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d21 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ d21 f3391a = new d21();

    /* JADX INFO: renamed from: a */
    public static tg0 m2857a(d21 d21Var, hx3 hx3Var, kl5 kl5Var, s80 s80Var, l91 l91Var) {
        mr0 mr0Var = mr0.f10746a;
        int i = 3;
        Continuation continuation = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            ez0 ez0Var = new ez0(hx3Var, new C2771s(s80Var, 20), l91Var);
            rf0.Companion.getClass();
            return new tg0(ez0Var, jd1.m6413S(new C2131iv(mr0Var, continuation, i)), kl5Var, s80Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            ez0 ez0Var2 = new ez0(hx3Var, new C2440ky(23), l91Var);
            rf0.Companion.getClass();
            return new tg0(ez0Var2, jd1.m6413S(new C2131iv(mr0Var, continuation, i)), kl5Var, s80Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2858b(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && nz1.m7903b(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            a34.m137j(parentFile, "Failed to delete conflicting file: ");
            return;
        }
        if (parentFile.isDirectory()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            if (parentFile.mkdirs() || parentFile.isDirectory()) {
                return;
            }
            a34.m137j(parentFile, "Failed to create directory: ");
            return;
        }
        try {
            Files.createDirectories(FileRetargetClass.toPath(parentFile), new FileAttribute[0]);
        } catch (Exception e) {
            throw new IOException("Failed to create directory: " + parentFile, e);
        }
    }
}
