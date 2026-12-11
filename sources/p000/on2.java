package p000;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class on2 implements jy1 {
    public static final kn2 Companion = new kn2();

    /* JADX INFO: renamed from: a */
    public final fa0 f12795a;

    /* JADX INFO: renamed from: b */
    public final File f12796b;

    /* JADX INFO: renamed from: c */
    public final C2718qw f12797c;

    /* JADX INFO: renamed from: d */
    public final String f12798d;

    /* JADX INFO: renamed from: e */
    public final String f12799e;

    /* JADX INFO: renamed from: f */
    public final String f12800f;

    /* JADX INFO: renamed from: g */
    public final fr2 f12801g;

    /* JADX INFO: renamed from: h */
    public final bb4 f12802h;

    /* JADX INFO: renamed from: i */
    public final bb4 f12803i;

    public on2(File file, fa0 fa0Var) {
        fa0Var.getClass();
        file.getClass();
        this.f12795a = fa0Var;
        this.f12796b = file;
        sn2.Companion.getClass();
        this.f12797c = new C2718qw(new C2631ow(file, null, 7), jr0.f8629a, -2, EnumC2805ss.f15665a);
        this.f12798d = ".lock";
        this.f12799e = ".version";
        this.f12800f = "fcntl failed: EAGAIN";
        this.f12801g = new fr2();
        final int i = 0;
        this.f12802h = new bb4(new l91(this) { // from class: in2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ on2 f7323b;

            {
                this.f7323b = this;
            }

            @Override // p000.l91
            public final Object invoke() throws Throwable {
                Throwable th;
                ParcelFileDescriptor parcelFileDescriptorOpen;
                int i2 = i;
                on2 on2Var = this.f7323b;
                switch (i2) {
                    case 0:
                        File file2 = new File(on2Var.f12796b.getAbsolutePath() + on2Var.f12798d);
                        on2.m8551f(file2);
                        return file2;
                    default:
                        h14.f6286a.getClass();
                        File file3 = new File(on2Var.f12796b.getAbsolutePath() + on2Var.f12799e);
                        on2.m8551f(file3);
                        g14 g14Var = null;
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptorOpen.getClass();
                                NativeSharedCounter nativeSharedCounter = f14.f4735b;
                                if (nativeSharedCounter != null) {
                                    int fd = parcelFileDescriptorOpen.getFd();
                                    if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                                        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                                        if (jNativeCreateSharedCounter >= 0) {
                                            g14Var = new g14(nativeSharedCounter, jNativeCreateSharedCounter);
                                        } else {
                                            gu0.m4318i("Failed to mmap counter file");
                                        }
                                    } else {
                                        gu0.m4318i("Failed to truncate counter file");
                                    }
                                } else {
                                    C0522cg.m1953m("DataStore failed to load the native library to create SharedCounter.");
                                }
                                parcelFileDescriptorOpen.close();
                                return g14Var;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        this.f12803i = new bb4(new l91(this) { // from class: in2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ on2 f7323b;

            {
                this.f7323b = this;
            }

            @Override // p000.l91
            public final Object invoke() throws Throwable {
                Throwable th;
                ParcelFileDescriptor parcelFileDescriptorOpen;
                int i3 = i2;
                on2 on2Var = this.f7323b;
                switch (i3) {
                    case 0:
                        File file2 = new File(on2Var.f12796b.getAbsolutePath() + on2Var.f12798d);
                        on2.m8551f(file2);
                        return file2;
                    default:
                        h14.f6286a.getClass();
                        File file3 = new File(on2Var.f12796b.getAbsolutePath() + on2Var.f12799e);
                        on2.m8551f(file3);
                        g14 g14Var = null;
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptorOpen.getClass();
                                NativeSharedCounter nativeSharedCounter = f14.f4735b;
                                if (nativeSharedCounter != null) {
                                    int fd = parcelFileDescriptorOpen.getFd();
                                    if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                                        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                                        if (jNativeCreateSharedCounter >= 0) {
                                            g14Var = new g14(nativeSharedCounter, jNativeCreateSharedCounter);
                                        } else {
                                            gu0.m4318i("Failed to mmap counter file");
                                        }
                                    } else {
                                        gu0.m4318i("Failed to truncate counter file");
                                    }
                                } else {
                                    C0522cg.m1953m("DataStore failed to load the native library to create SharedCounter.");
                                }
                                parcelFileDescriptorOpen.close();
                                return g14Var;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m8551f(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                a34.m137j(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: a */
    public final Object mo6640a(sg0 sg0Var) {
        bb4 bb4Var = this.f12803i;
        if (bb4Var.isInitialized()) {
            g14 g14Var = (g14) ((h14) bb4Var.getValue());
            return new Integer(g14Var.f5502b.nativeIncrementAndGetCounterValue(g14Var.f5503c));
        }
        return ym4.m11678K(this.f12795a, new ln2(this, null, 1), sg0Var);
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: b */
    public final x21 mo6641b() {
        return this.f12797c;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e2, blocks: (B:61:0x00de, B:75:0x00f9, B:76:0x00fc), top: B:88:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f9 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #1 {all -> 0x00e2, blocks: (B:61:0x00de, B:75:0x00f9, B:76:0x00fc), top: B:88:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [ba1] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v10, types: [fr2] */
    /* JADX WARN: Type inference failed for: r2v13, types: [fr2] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [fr2] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, nn2] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [fr2] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Closeable, java.lang.Object] */
    @Override // p000.jy1
    /* JADX INFO: renamed from: c */
    public final Object mo6642c(ba1 ba1Var, z80 z80Var) throws Throwable {
        ?? nn2Var;
        ?? r1;
        ?? r2;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        FileInputStream fileInputStream;
        ?? r3;
        ?? r4;
        if (z80Var instanceof nn2) {
            nn2 nn2Var2 = (nn2) z80Var;
            int i = nn2Var2.f11281v;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn2Var2.f11281v = i - Integer.MIN_VALUE;
                nn2Var = nn2Var2;
            } else {
                nn2Var = new nn2(this, z80Var);
            }
        } else {
            nn2Var = new nn2(this, z80Var);
        }
        Object objInvoke = nn2Var.f11279e;
        ?? coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = nn2Var.f11281v;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objInvoke);
                fr2 fr2Var = this.f12801g;
                boolean zM3856e = fr2Var.m3856e();
                try {
                    if (zM3856e) {
                        FileInputStream fileInputStream2 = new FileInputStream((File) this.f12802h.getValue());
                        try {
                            try {
                                fileLockTryLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                            } catch (IOException e) {
                                String message2 = e.getMessage();
                                if ((message2 == null || !v74.m10604R0(message2, this.f12800f, false)) && ((message = e.getMessage()) == null || !v74.m10604R0(message, "Resource deadlock would occur", false))) {
                                    throw e;
                                }
                                fileLockTryLock = null;
                            }
                            try {
                                Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                                nn2Var.f11275a = fr2Var;
                                nn2Var.f11276b = fileInputStream2;
                                nn2Var.f11277c = fileLockTryLock;
                                nn2Var.f11278d = zM3856e;
                                nn2Var.f11281v = 2;
                                objInvoke = ba1Var.invoke(boolValueOf, nn2Var);
                                if (objInvoke != coroutine_suspended) {
                                    fileLock = fileLockTryLock;
                                    nn2Var = fr2Var;
                                    r1 = zM3856e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    AbstractC3062yw.m11776e(fileInputStream, null);
                                    if (r1 != 0) {
                                        nn2Var.m3857f(null);
                                    }
                                    return objInvoke;
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileLock = fileLockTryLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileLock = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } else {
                        Boolean bool = Boolean.FALSE;
                        nn2Var.f11275a = fr2Var;
                        nn2Var.f11278d = zM3856e;
                        nn2Var.f11281v = 1;
                        objInvoke = ba1Var.invoke(bool, nn2Var);
                        if (objInvoke != coroutine_suspended) {
                            r3 = fr2Var;
                            r4 = zM3856e;
                            if (r4 != 0) {
                                r3.m3857f(null);
                            }
                            return objInvoke;
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = fr2Var;
                    r1 = zM3856e;
                }
            } else if (i2 == 1) {
                r1 = nn2Var.f11278d;
                r2 = nn2Var.f11275a;
                try {
                    AbstractC2425a.m6890b(objInvoke);
                    r4 = r1;
                    r3 = r2;
                    if (r4 != 0) {
                        r3.m3857f(null);
                    }
                    return objInvoke;
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z = nn2Var.f11278d;
                fileLock = nn2Var.f11277c;
                fileInputStream = nn2Var.f11276b;
                fr2 fr2Var2 = nn2Var.f11275a;
                try {
                    AbstractC2425a.m6890b(objInvoke);
                    r1 = z;
                    nn2Var = fr2Var2;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    try {
                        AbstractC3062yw.m11776e(fileInputStream, null);
                        if (r1 != 0) {
                            nn2Var.m3857f(null);
                        }
                        return objInvoke;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    AbstractC3062yw.m11776e(coroutine_suspended, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                }
            }
        }
        r2 = nn2Var;
        if (r1 != 0) {
            r2.m3857f(null);
        }
        throw th;
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: d */
    public final Object mo6643d(z80 z80Var) {
        bb4 bb4Var = this.f12803i;
        if (bb4Var.isInitialized()) {
            g14 g14Var = (g14) ((h14) bb4Var.getValue());
            return new Integer(g14Var.f5502b.nativeGetCounterValue(g14Var.f5503c));
        }
        return ym4.m11678K(this.f12795a, new ln2(this, null, 0), z80Var);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[Catch: all -> 0x00bb, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00bb, blocks: (B:41:0x00b7, B:55:0x00d7, B:56:0x00da), top: B:73:0x0024, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[Catch: all -> 0x00bb, TRY_ENTER, TryCatch #5 {all -> 0x00bb, blocks: (B:41:0x00b7, B:55:0x00d7, B:56:0x00da), top: B:73:0x0024, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [n91] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, n91] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // p000.jy1
    /* JADX INFO: renamed from: e */
    public final Object mo6644e(n91 n91Var, z80 z80Var) throws Throwable {
        mn2 mn2Var;
        fr2 fr2Var;
        ?? r9;
        FileOutputStream fileOutputStream;
        Throwable th;
        Object obj;
        Object obj2;
        ?? r2;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        Object obj3;
        Object obj4;
        if (z80Var instanceof mn2) {
            mn2Var = (mn2) z80Var;
            int i = mn2Var.f10708f;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn2Var.f10708f = i - Integer.MIN_VALUE;
            } else {
                mn2Var = new mn2(this, z80Var);
            }
        } else {
            mn2Var = new mn2(this, z80Var);
        }
        Object obj5 = mn2Var.f10706d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = mn2Var.f10708f;
        try {
            try {
                try {
                    if (i2 == 0) {
                        AbstractC2425a.m6890b(obj5);
                        mn2Var.f10703a = n91Var;
                        fr2Var = this.f12801g;
                        mn2Var.f10704b = fr2Var;
                        mn2Var.f10708f = 1;
                        if (fr2Var.m3855d(mn2Var) != coroutine_suspended) {
                        }
                        r9 = n91Var;
                        obj5 = fr2Var;
                        return coroutine_suspended;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fileLock = (FileLock) mn2Var.f10705c;
                            closeable = (Closeable) mn2Var.f10704b;
                            dr2 dr2Var = (dr2) mn2Var.f10703a;
                            try {
                                AbstractC2425a.m6890b(obj5);
                                obj3 = dr2Var;
                                obj4 = obj5;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                try {
                                    AbstractC3062yw.m11776e(closeable, null);
                                    ((fr2) obj3).m3857f(null);
                                    return obj4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj5 = obj3;
                                    ((fr2) obj5).m3857f(null);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        }
                        closeable = (Closeable) mn2Var.f10705c;
                        obj2 = (dr2) mn2Var.f10704b;
                        n91 n91Var2 = (n91) mn2Var.f10703a;
                        try {
                            AbstractC2425a.m6890b(obj5);
                            r2 = n91Var2;
                            obj2 = obj2;
                            obj = obj5;
                            fileLock2 = (FileLock) obj;
                            try {
                                mn2Var.f10703a = obj2;
                                mn2Var.f10704b = closeable;
                                mn2Var.f10705c = fileLock2;
                                mn2Var.f10708f = 3;
                                objInvoke = r2.invoke(mn2Var);
                                if (objInvoke != coroutine_suspended) {
                                    obj3 = obj2;
                                    fileLock = fileLock2;
                                    obj4 = objInvoke;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    AbstractC3062yw.m11776e(closeable, null);
                                    ((fr2) obj3).m3857f(null);
                                    return obj4;
                                }
                                r9 = n91Var;
                                obj5 = fr2Var;
                                return coroutine_suspended;
                            } catch (Throwable th4) {
                                fileLock = fileLock2;
                                th = th4;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileLock = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    }
                    dr2 dr2Var2 = (dr2) mn2Var.f10704b;
                    n91 n91Var3 = (n91) mn2Var.f10703a;
                    AbstractC2425a.m6890b(obj5);
                    obj5 = dr2Var2;
                    r9 = n91Var3;
                    kn2 kn2Var = Companion;
                    mn2Var.f10703a = r9;
                    mn2Var.f10704b = obj5;
                    mn2Var.f10705c = fileOutputStream;
                    mn2Var.f10708f = 2;
                    Object objM6883a = kn2.m6883a(kn2Var, fileOutputStream, mn2Var);
                    if (objM6883a != coroutine_suspended) {
                        Object obj6 = obj5;
                        obj = objM6883a;
                        obj2 = obj6;
                        r2 = r9;
                        closeable = fileOutputStream;
                        fileLock2 = (FileLock) obj;
                        mn2Var.f10703a = obj2;
                        mn2Var.f10704b = closeable;
                        mn2Var.f10705c = fileLock2;
                        mn2Var.f10708f = 3;
                        objInvoke = r2.invoke(mn2Var);
                        if (objInvoke != coroutine_suspended) {
                            obj3 = obj2;
                            fileLock = fileLock2;
                            obj4 = objInvoke;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            AbstractC3062yw.m11776e(closeable, null);
                            ((fr2) obj3).m3857f(null);
                            return obj4;
                        }
                    }
                    r9 = n91Var;
                    obj5 = fr2Var;
                    return coroutine_suspended;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                r9 = n91Var;
                obj5 = fr2Var;
                fileOutputStream = new FileOutputStream((File) this.f12802h.getValue());
            } catch (Throwable th7) {
                th = th7;
                ((fr2) obj5).m3857f(null);
                throw th;
            }
        } catch (Throwable th8) {
            obj5 = mn2Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                AbstractC3062yw.m11776e(n91Var, th8);
                throw th9;
            }
        }
    }
}
