package io.flutter.plugins.urllauncher;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (b == -127) {
            Object value = readValue(byteBuffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return WebViewOptions.Companion.fromList(list);
            }
            return null;
        }
        if (b != -126) {
            return super.readValueOfType(b, byteBuffer);
        }
        Object value2 = readValue(byteBuffer);
        List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
        if (list2 != null) {
            return BrowserOptions.Companion.fromList(list2);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        byteArrayOutputStream.getClass();
        if (obj instanceof WebViewOptions) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(byteArrayOutputStream, ((WebViewOptions) obj).toList());
        } else if (!(obj instanceof BrowserOptions)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, ((BrowserOptions) obj).toList());
        }
    }
}
