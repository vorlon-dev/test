package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.StandardMethodCodec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MessagesKt {
    private static final StandardMethodCodec MessagesPigeonMethodCodec = new StandardMethodCodec(new MessagesPigeonCodec());

    public static final StandardMethodCodec getMessagesPigeonMethodCodec() {
        return MessagesPigeonMethodCodec;
    }
}
