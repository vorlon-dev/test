package io.flutter.embedding.engine.image;

import android.graphics.BitmapFactory;
import io.flutter.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class BitmapMetadataReader {
    private static final String TAG = "BitmapMetadataReader";

    public static void read(byte[] bArr, Metadata metadata) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            metadata.mimeType = options.outMimeType;
            metadata.originalHeight = options.outHeight;
            metadata.originalWidth = options.outWidth;
        } catch (Exception e) {
            Log.m5011e(TAG, "Failed to decode image for mime type", e);
        }
    }
}
