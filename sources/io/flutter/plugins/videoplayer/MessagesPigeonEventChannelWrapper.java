package io.flutter.plugins.videoplayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface MessagesPigeonEventChannelWrapper<T> {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        @Deprecated
        public static <T> void onCancel(MessagesPigeonEventChannelWrapper<T> messagesPigeonEventChannelWrapper, Object obj) {
            MessagesPigeonEventChannelWrapper.super.onCancel(obj);
        }

        @Deprecated
        public static <T> void onListen(MessagesPigeonEventChannelWrapper<T> messagesPigeonEventChannelWrapper, Object obj, PigeonEventSink<T> pigeonEventSink) {
            pigeonEventSink.getClass();
            MessagesPigeonEventChannelWrapper.super.onListen(obj, pigeonEventSink);
        }
    }

    default void onListen(Object obj, PigeonEventSink<T> pigeonEventSink) {
        pigeonEventSink.getClass();
    }

    default void onCancel(Object obj) {
    }
}
