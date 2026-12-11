package io.flutter.embedding.engine.image;

import io.flutter.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import p000.ju0;
import p000.nu0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class ExifMetadataReader {
    private static final String TAG = "ExifMetadataReader";

    public static void read(byte[] bArr, Metadata metadata) {
        int iM6587e;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                nu0 nu0Var = new nu0(byteArrayInputStream);
                ju0 ju0VarM7846c = nu0Var.m7846c("Orientation");
                if (ju0VarM7846c == null) {
                    iM6587e = 1;
                } else {
                    try {
                        iM6587e = ju0VarM7846c.m6587e(nu0Var.f11392e);
                    } catch (NumberFormatException unused) {
                        iM6587e = 1;
                    }
                }
                metadata.orientation = iM6587e;
                byteArrayInputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            Log.m5011e(TAG, "Failed to read EXIF metadata", e);
        }
    }
}
