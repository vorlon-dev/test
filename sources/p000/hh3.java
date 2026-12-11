package p000;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hh3 extends InputStream implements g52, InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public MessageLite f6616a;

    /* JADX INFO: renamed from: b */
    public final Parser f6617b;

    /* JADX INFO: renamed from: c */
    public ByteArrayInputStream f6618c;

    public hh3(MessageLite messageLite, Parser parser) {
        this.f6616a = messageLite;
        this.f6617b = parser;
    }

    @Override // java.io.InputStream
    public final int available() {
        MessageLite messageLite = this.f6616a;
        if (messageLite != null) {
            return messageLite.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.f6618c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        MessageLite messageLite = this.f6616a;
        if (messageLite != null) {
            int serializedSize = messageLite.getSerializedSize();
            if (serializedSize == 0) {
                this.f6616a = null;
                this.f6618c = null;
                return -1;
            }
            if (i2 >= serializedSize) {
                CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(bArr, i, serializedSize);
                this.f6616a.writeTo(codedOutputStreamNewInstance);
                codedOutputStreamNewInstance.flush();
                codedOutputStreamNewInstance.checkNoSpaceLeft();
                this.f6616a = null;
                this.f6618c = null;
                return serializedSize;
            }
            this.f6618c = new ByteArrayInputStream(this.f6616a.toByteArray());
            this.f6616a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f6618c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f6616a != null) {
            this.f6618c = new ByteArrayInputStream(this.f6616a.toByteArray());
            this.f6616a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f6618c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }
}
