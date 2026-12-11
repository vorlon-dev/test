package p000;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yt4 extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final Object readValueOfType(byte b, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (b == -127) {
            Object value = readValue(byteBuffer);
            List list = value instanceof List ? (List) value : null;
            if (list != null) {
                of4.Companion.getClass();
                return new of4((Boolean) list.get(0));
            }
        } else {
            if (b != -126) {
                return super.readValueOfType(b, byteBuffer);
            }
            Object value2 = readValue(byteBuffer);
            List list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                i02.Companion.getClass();
                return new i02((Boolean) list2.get(0));
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        byteArrayOutputStream.getClass();
        if (obj instanceof of4) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(byteArrayOutputStream, jd1.m6413S(((of4) obj).f11792a));
        } else if (!(obj instanceof i02)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, jd1.m6413S(((i02) obj).f6888a));
        }
    }
}
