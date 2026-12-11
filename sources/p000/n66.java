package p000;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC0536a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n66 implements g76 {

    /* JADX INFO: renamed from: a */
    public final Context f11002a;

    /* JADX INFO: renamed from: d */
    public String f11005d;

    /* JADX INFO: renamed from: c */
    public final Object f11004c = new Object();

    /* JADX INFO: renamed from: b */
    public final s66 f11003b = new s66();

    public n66(tq0 tq0Var) {
        this.f11002a = tq0Var.f16331a;
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: a */
    public final x66 mo4064a(Uri uri) throws b10, u66 {
        if (m7674h(uri)) {
            throw new u66("Android backend cannot perform remote operations without a remote backend");
        }
        File fileM11655r = yk3.m11655r(m7673g(uri));
        return new x66(new FileInputStream(fileM11655r), fileM11655r);
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: b */
    public final boolean mo4065b(Uri uri) throws u66 {
        if (m7674h(uri)) {
            throw new u66("Android backend cannot perform remote operations without a remote backend");
        }
        return yk3.m11655r(m7673g(uri)).exists();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:55:0x0112, B:57:0x0116, B:60:0x012b, B:61:0x012d), top: B:80:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.g76
    /* JADX INFO: renamed from: c */
    public final File mo4066c(Uri uri) throws IOException {
        File externalFilesDir;
        Account account;
        File file;
        String str;
        if (m7674h(uri)) {
            gu0.m4318i("operation is not permitted in other authorities.");
            return null;
        }
        Context context = this.f11002a;
        if (!uri.getScheme().equals("android")) {
            throw new b10("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new b10(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new b10("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        String str2 = (String) arrayList.get(0);
        switch (str2.hashCode()) {
            case -1820761141:
                if (str2.equals("external")) {
                    externalFilesDir = context.getExternalFilesDir(null);
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            try {
                                if (this.f11005d == null) {
                                    this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                                }
                                str = this.f11005d;
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        if (!file.getAbsolutePath().startsWith(str)) {
                            throw new u66("Cannot access credential-protected data from direct boot");
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            case 94416770:
                if (str2.equals("cache")) {
                    externalFilesDir = context.getCacheDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            if (this.f11005d == null) {
                                this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f11005d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new u66("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            case 97434231:
                if (str2.equals("files")) {
                    externalFilesDir = t93.m9964H(context);
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            if (this.f11005d == null) {
                                this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f11005d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new u66("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            case 835260319:
                if (str2.equals("managed")) {
                    File file2 = new File(t93.m9964H(context), "managed");
                    if (arrayList.size() >= 3) {
                        try {
                            String str3 = (String) arrayList.get(2);
                            Account account2 = m66.f10381a;
                            if ("shared".equals(str3)) {
                                account = m66.f10381a;
                            } else {
                                int iIndexOf = str3.indexOf(58);
                                im4.m4974D(iIndexOf >= 0, "Malformed account", new Object[0]);
                                account = new Account(str3.substring(iIndexOf + 1), str3.substring(0, iIndexOf));
                            }
                            if (!m66.f10381a.equals(account)) {
                                throw new b10("AccountManager cannot be null");
                            }
                        } catch (IllegalArgumentException e) {
                            throw new b10(e);
                        }
                    }
                    externalFilesDir = file2;
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            if (this.f11005d == null) {
                                this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f11005d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new u66("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            case 988548496:
                if (str2.equals("directboot-cache")) {
                    externalFilesDir = context.createDeviceProtectedStorageContext().getCacheDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            if (this.f11005d == null) {
                                this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f11005d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new u66("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            case 991565957:
                if (str2.equals("directboot-files")) {
                    externalFilesDir = context.createDeviceProtectedStorageContext().getFilesDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!AbstractC0536a.m2050b(context)) {
                        synchronized (this.f11004c) {
                            if (this.f11005d == null) {
                                this.f11005d = t93.m9964H(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f11005d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new u66("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
            default:
                throw new b10(String.format("Path must start with a valid logical location: %s", uri));
        }
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: d */
    public final OutputStream mo4067d(Uri uri) {
        return this.f11003b.mo4067d(m7673g(uri));
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: e */
    public final void mo4068e(Uri uri) throws IOException {
        this.f11003b.mo4068e(m7673g(uri));
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: f */
    public final void mo4069f(Uri uri, Uri uri2) throws IOException {
        this.f11003b.mo4069f(m7673g(uri), m7673g(uri2));
    }

    /* JADX INFO: renamed from: g */
    public final Uri m7673g(Uri uri) throws IOException {
        if (m7674h(uri)) {
            throw new b10("Operation across authorities is not allowed.");
        }
        File fileMo4066c = mo4066c(uri);
        Uri.Builder builderPath = new Uri.Builder().scheme(Constants.FILE).authority("").path("/");
        er1 er1VarM5732i = ir1.m5732i();
        builderPath.path(fileMo4066c.getAbsolutePath());
        um3 um3VarM3438g = er1VarM5732i.m3438g();
        Pattern pattern = b76.f1375a;
        return builderPath.encodedFragment(um3VarM3438g.isEmpty() ? null : "transform=".concat(new d22("+").m2861b(um3VarM3438g))).build();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7674h(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f11002a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }

    @Override // p000.g76
    public final String zzc() {
        return "android";
    }
}
