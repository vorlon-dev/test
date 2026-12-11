package p000;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class az0 implements zy0 {

    /* JADX INFO: renamed from: a */
    public final String f1225a;

    /* JADX INFO: renamed from: b */
    public final HashMap f1226b = new HashMap();

    public az0(String str) {
        this.f1225a = str;
    }

    /* JADX INFO: renamed from: a */
    public final File m1299a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        if (iIndexOf == -1) {
            a73.m208s(uri, "Unable to find path from root: ");
            return null;
        }
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        File file = (File) this.f1226b.get(strDecode);
        if (file == null) {
            a73.m208s(uri, "Unable to find configured root for ");
            return null;
        }
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            String path = canonicalFile.getPath();
            String path2 = file.getPath();
            if (bz0.access$000(path).startsWith(bz0.access$000(path2) + '/')) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            a73.m208s(file2, "Failed to resolve canonical path for ");
            return null;
        }
    }
}
