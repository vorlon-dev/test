package io.flutter.embedding.engine.image;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class ImageDecoderHeifPre36Impl extends ImageDecoderDefaultImpl {
    private static final String TAG = "FlutterImageDecoderImplHeifPre36";

    public ImageDecoderHeifPre36Impl() {
        super(null);
    }

    @Override // io.flutter.embedding.engine.image.ImageDecoderDefaultImpl, io.flutter.embedding.engine.image.ImageDecoder
    public Bitmap decodeImage(ByteBuffer byteBuffer, Metadata metadata) {
        return ImageUtils.applyFlipIfNeeded(super.decodeImage(byteBuffer, metadata), metadata.orientation);
    }
}
