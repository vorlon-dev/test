package p000;

import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s66 implements g76 {
    @Override // p000.g76
    /* JADX INFO: renamed from: a */
    public final x66 mo4064a(Uri uri) throws b10 {
        File fileM11655r = yk3.m11655r(uri);
        return new x66(new FileInputStream(fileM11655r), fileM11655r);
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: b */
    public final boolean mo4065b(Uri uri) {
        return yk3.m11655r(uri).exists();
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: c */
    public final File mo4066c(Uri uri) {
        return yk3.m11655r(uri);
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: d */
    public final OutputStream mo4067d(Uri uri) throws IOException {
        File fileM11655r = yk3.m11655r(uri);
        im4.m4991j(fileM11655r);
        return new y66(new FileOutputStream(fileM11655r), fileM11655r);
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: e */
    public final void mo4068e(Uri uri) throws IOException {
        File fileM11655r = yk3.m11655r(uri);
        if (fileM11655r.isDirectory()) {
            throw new FileNotFoundException(String.format("%s is a directory", uri));
        }
        if (fileM11655r.delete()) {
            return;
        }
        if (!fileM11655r.exists()) {
            throw new FileNotFoundException(String.format("%s does not exist", uri));
        }
        throw new IOException(String.format("%s could not be deleted", uri));
    }

    @Override // p000.g76
    /* JADX INFO: renamed from: f */
    public final void mo4069f(Uri uri, Uri uri2) throws IOException {
        File fileM11655r = yk3.m11655r(uri);
        File fileM11655r2 = yk3.m11655r(uri2);
        im4.m4991j(fileM11655r2);
        if (!fileM11655r.renameTo(fileM11655r2)) {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }

    @Override // p000.g76
    public final String zzc() {
        return Constants.FILE;
    }
}
