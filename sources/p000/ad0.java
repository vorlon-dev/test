package p000;

import android.os.Build;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ad0 {

    /* JADX INFO: renamed from: e */
    public static final Charset f202e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f */
    public static final int f203f = 15;

    /* JADX INFO: renamed from: g */
    public static final zc0 f204g = new zc0();

    /* JADX INFO: renamed from: h */
    public static final C2955we f205h = new C2955we(4);

    /* JADX INFO: renamed from: i */
    public static final fb0 f206i = new fb0(3);

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f207a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final kz0 f208b;

    /* JADX INFO: renamed from: c */
    public final C2527ml f209c;

    /* JADX INFO: renamed from: d */
    public final gb0 f210d;

    public ad0(kz0 kz0Var, C2527ml c2527ml, gb0 gb0Var) {
        this.f208b = kz0Var;
        this.f209c = c2527ml;
        this.f210d = gb0Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m326b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m327f(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f202e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m328g(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f202e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final tc0 m329a(String str, C1318dk c1318dk) {
        String str2 = c1318dk.f3746b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? c1318dk : (tc0) Optional.of(this.f208b.m7010d(str, "profiling-manager-info")).filter(new jb0(1)).flatMap(new ib0(1)).map(new d60(c1318dk, 1)).orElse(c1318dk);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m330c() {
        ArrayList arrayList = new ArrayList();
        kz0 kz0Var = this.f208b;
        arrayList.addAll(kz0.m7008h(((File) kz0Var.f9549f).listFiles()));
        arrayList.addAll(kz0.m7008h(((File) kz0Var.f9550v).listFiles()));
        C2955we c2955we = f205h;
        Collections.sort(arrayList, c2955we);
        List listM7008h = kz0.m7008h(((File) kz0Var.f9548e).listFiles());
        Collections.sort(listM7008h, c2955we);
        arrayList.addAll(listM7008h);
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final NavigableSet m331d() {
        return new TreeSet(kz0.m7008h(((File) this.f208b.f9547d).list())).descendingSet();
    }

    /* JADX INFO: renamed from: e */
    public final void m332e(tc0 tc0Var, String str, boolean z) {
        kz0 kz0Var = this.f208b;
        int i = this.f209c.m7523b().f3351a.f18893b;
        f204g.getClass();
        try {
            m328g(kz0Var.m7010d(str, n32.m7633i("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f207a.getAndIncrement())), z ? "_" : "")), zc0.f20426a.m6875u(tc0Var));
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e);
        }
        fb0 fb0Var = new fb0(4);
        kz0Var.getClass();
        File file = new File((File) kz0Var.f9547d, str);
        file.mkdirs();
        List<File> listM7008h = kz0.m7008h(file.listFiles(fb0Var));
        Collections.sort(listM7008h, new C2955we(5));
        int size = listM7008h.size();
        for (File file2 : listM7008h) {
            if (size <= i) {
                return;
            }
            kz0.m7007g(file2);
            size--;
        }
    }
}
