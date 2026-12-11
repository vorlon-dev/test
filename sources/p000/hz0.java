package p000;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hz0 implements q00 {

    /* JADX INFO: renamed from: a */
    public final File f6864a;

    /* JADX INFO: renamed from: b */
    public final hx3 f6865b;

    /* JADX INFO: renamed from: c */
    public final jy1 f6866c;

    /* JADX INFO: renamed from: d */
    public final hy0 f6867d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f6868e;

    /* JADX INFO: renamed from: f */
    public final fr2 f6869f;

    public hz0(File file, hx3 hx3Var, jy1 jy1Var, hy0 hy0Var) {
        hx3Var.getClass();
        jy1Var.getClass();
        this.f6864a = file;
        this.f6865b = hx3Var;
        this.f6866c = jy1Var;
        this.f6867d = hy0Var;
        this.f6868e = new AtomicBoolean(false);
        this.f6869f = new fr2();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[Catch: all -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0074, blocks: (B:33:0x0073, B:42:0x0084, B:41:0x0081, B:38:0x007c), top: B:53:0x0024, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [hz0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [fg0] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX INFO: renamed from: a */
    public final Object m4749a(fg0 fg0Var, z80 z80Var) throws Throwable {
        fz0 fz0Var;
        ?? M3856e;
        Throwable th;
        cz0 cz0Var;
        ?? r7;
        if (z80Var instanceof fz0) {
            fz0Var = (fz0) z80Var;
            int i = fz0Var.f5470e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz0Var.f5470e = i - Integer.MIN_VALUE;
            } else {
                fz0Var = new fz0(this, z80Var);
            }
        } else {
            fz0Var = new fz0(this, z80Var);
        }
        Object obj = fz0Var.f5468c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = fz0Var.f5470e;
        fr2 fr2Var = this.f6869f;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = fz0Var.f5466a;
                cz0Var = fz0Var.f5467b;
                try {
                    AbstractC2425a.m6890b(obj);
                    r7 = this;
                    try {
                        cz0Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        fr2Var.m3857f(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        cz0Var.close();
                    } catch (Throwable th4) {
                        dc0.m2966G(th, th4);
                    }
                    throw th;
                }
            }
            AbstractC2425a.m6890b(obj);
            if (this.f6868e.get()) {
                C0522cg.m1953m("StorageConnection has already been disposed.");
                return null;
            }
            M3856e = fr2Var.m3856e();
            try {
                cz0 cz0Var2 = new cz0(this.f6864a, this.f6865b);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) M3856e);
                    fz0Var.f5467b = cz0Var2;
                    fz0Var.f5466a = M3856e;
                    fz0Var.f5470e = 1;
                    Object objInvoke = fg0Var.invoke(cz0Var2, boolValueOf, fz0Var);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                    r7 = M3856e == true ? 1 : 0;
                    cz0Var = cz0Var2;
                    cz0Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        fr2Var.m3857f(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = M3856e == true ? 1 : 0;
                    cz0Var = cz0Var2;
                    cz0Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (M3856e != 0) {
                    fr2Var.m3857f(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            M3856e = this;
            if (M3856e != 0) {
                fr2Var.m3857f(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x00fe, IOException -> 0x0101, TRY_ENTER, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: all -> 0x00fe, IOException -> 0x0101, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[Catch: all -> 0x00fe, IOException -> 0x0101, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[Catch: all -> 0x00fe, IOException -> 0x0101, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: all -> 0x00fe, IOException -> 0x0101, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: all -> 0x00fe, IOException -> 0x0101, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0101, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d3, B:51:0x00df, B:52:0x00fd, B:48:0x00d8, B:60:0x010f, B:67:0x011d, B:66:0x011a), top: B:83:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00df, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Object m4750b(sg0 sg0Var, z80 z80Var) throws Throwable {
        gz0 gz0Var;
        Object obj;
        File file;
        ba1 ba1Var;
        rz0 rz0Var;
        Throwable th;
        rz0 rz0Var2;
        Object obj2;
        File file2;
        boolean zRenameTo;
        if (z80Var instanceof gz0) {
            gz0Var = (gz0) z80Var;
            int i = gz0Var.f6253f;
            if ((i & Integer.MIN_VALUE) != 0) {
                gz0Var.f6253f = i - Integer.MIN_VALUE;
            } else {
                gz0Var = new gz0(this, z80Var);
            }
        } else {
            gz0Var = new gz0(this, z80Var);
        }
        Object obj3 = gz0Var.f6251d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = gz0Var.f6253f;
        File file3 = this.f6864a;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                AbstractC2425a.m6890b(obj3);
                                if (this.f6868e.get()) {
                                    C0522cg.m1953m("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        a34.m137j(file3, "Unable to create parent directories of ");
                                        return null;
                                    }
                                }
                                gz0Var.f6248a = sg0Var;
                                fr2 fr2Var = this.f6869f;
                                gz0Var.f6249b = fr2Var;
                                gz0Var.f6253f = 1;
                                Object objM3855d = fr2Var.m3855d(gz0Var);
                                ba1Var = sg0Var;
                                obj = fr2Var;
                                if (objM3855d != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                rz0Var2 = gz0Var.f6250c;
                                File file4 = (File) gz0Var.f6249b;
                                dr2 dr2Var = (dr2) gz0Var.f6248a;
                                try {
                                    AbstractC2425a.m6890b(obj3);
                                    obj2 = dr2Var;
                                    file2 = file4;
                                    Unit unit = Unit.INSTANCE;
                                    try {
                                        rz0Var2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            zRenameTo = rx1.m9694g(file2, file3);
                                        } else {
                                            zRenameTo = file2.renameTo(file3);
                                        }
                                        if (zRenameTo) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                    ((fr2) obj2).m3857f(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        rz0Var2.close();
                                    } catch (Throwable th4) {
                                        dc0.m2966G(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            dr2 dr2Var2 = (dr2) gz0Var.f6249b;
                            ba1 ba1Var2 = (ba1) gz0Var.f6248a;
                            AbstractC2425a.m6890b(obj3);
                            obj = dr2Var2;
                            ba1Var = ba1Var2;
                            gz0Var.f6248a = obj;
                            gz0Var.f6249b = file;
                            gz0Var.f6250c = rz0Var;
                            gz0Var.f6253f = 2;
                            if (ba1Var.invoke(rz0Var, gz0Var) != coroutine_suspended) {
                                obj2 = obj;
                                file2 = file;
                                rz0Var2 = rz0Var;
                                Unit unit3 = Unit.INSTANCE;
                                rz0Var2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = rx1.m9694g(file2, file3);
                                    } else {
                                        zRenameTo = file2.renameTo(file3);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                Unit unit4 = Unit.INSTANCE;
                                ((fr2) obj2).m3857f(null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            rz0Var2 = rz0Var;
                            rz0Var2.close();
                            throw th;
                        }
                        hx3 hx3Var = this.f6865b;
                        hx3Var.getClass();
                        rz0Var = new rz0(file, hx3Var);
                    } catch (IOException e) {
                        e = e;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    ((fr2) obj).m3857f(null);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                file = sg0Var;
                obj = gz0Var;
            }
        } catch (Throwable th7) {
            th = th7;
            obj = gz0Var;
            ((fr2) obj).m3857f(null);
            throw th;
        }
    }

    @Override // p000.q00
    public final void close() {
        this.f6868e.set(true);
        this.f6867d.invoke();
    }
}
