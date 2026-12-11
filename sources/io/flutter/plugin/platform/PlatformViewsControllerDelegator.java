package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.systemchannels.PlatformViewCreationRequest;
import io.flutter.embedding.engine.systemchannels.PlatformViewTouch;
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel;
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel2;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.TextureRegistry;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class PlatformViewsControllerDelegator implements PlatformViewsAccessibilityDelegate, PlatformViewsChannel.PlatformViewsHandler {
    private final PlatformViewsChannel.PlatformViewsHandler channelHandler;
    private final PlatformViewsChannel2.PlatformViewsHandler channelHandler2;
    PlatformViewsController platformViewsController;
    PlatformViewsController2 platformViewsController2;

    public PlatformViewsControllerDelegator(PlatformViewsController platformViewsController, PlatformViewsController2 platformViewsController2, PlatformViewsChannel.PlatformViewsHandler platformViewsHandler, PlatformViewsChannel2.PlatformViewsHandler platformViewsHandler2) {
        this.platformViewsController = platformViewsController;
        this.platformViewsController2 = platformViewsController2;
        this.channelHandler = platformViewsHandler;
        this.channelHandler2 = platformViewsHandler2;
    }

    public void attach(Context context, TextureRegistry textureRegistry, DartExecutor dartExecutor) {
        this.platformViewsController.attach(context, textureRegistry, dartExecutor);
        this.platformViewsController2.attach(context, dartExecutor);
        this.platformViewsController.getPlatformViewsChannel().setPlatformViewsHandler(this);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public void attachAccessibilityBridge(AccessibilityBridge accessibilityBridge) {
        this.platformViewsController.attachAccessibilityBridge(accessibilityBridge);
        this.platformViewsController2.attachAccessibilityBridge(accessibilityBridge);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void clearFocus(int i) {
        if (this.platformViewsController2.getPlatformViewById(i) != null) {
            this.channelHandler2.clearFocus(i);
        } else {
            this.channelHandler.clearFocus(i);
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void createForPlatformViewLayer(PlatformViewCreationRequest platformViewCreationRequest) {
        this.channelHandler.createForPlatformViewLayer(platformViewCreationRequest);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public long createForTextureLayer(PlatformViewCreationRequest platformViewCreationRequest) {
        return this.channelHandler.createForTextureLayer(platformViewCreationRequest);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void createPlatformViewHcpp(PlatformViewCreationRequest platformViewCreationRequest) {
        this.channelHandler2.createPlatformView(platformViewCreationRequest);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public void detachAccessibilityBridge() {
        this.platformViewsController.detachAccessibilityBridge();
        this.platformViewsController2.detachAccessibilityBridge();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void dispose(int i) {
        if (this.platformViewsController2.getPlatformViewById(i) != null) {
            this.channelHandler2.dispose(i);
        } else {
            this.channelHandler.dispose(i);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public View getPlatformViewById(int i) {
        return this.platformViewsController2.getPlatformViewById(i) != null ? this.platformViewsController2.getPlatformViewById(i) : this.platformViewsController.getPlatformViewById(i);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public boolean isHcppEnabled() {
        return this.platformViewsController2.isHcppEnabled();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void offset(int i, double d, double d2) {
        if (this.platformViewsController2.getPlatformViewById(i) != null) {
            return;
        }
        this.channelHandler.offset(i, d, d2);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void onRejectGesture(int i, long j) {
        if (this.platformViewsController2.getPlatformViewById(i) != null) {
            this.channelHandler2.onRejectGesture(i, j);
        } else {
            this.channelHandler.onRejectGesture(i, j);
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void onTouch(PlatformViewTouch platformViewTouch) {
        if (this.platformViewsController2.getPlatformViewById(platformViewTouch.viewId) != null) {
            this.channelHandler2.onTouch(platformViewTouch);
        } else {
            this.channelHandler.onTouch(platformViewTouch);
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void resize(PlatformViewsChannel.PlatformViewResizeRequest platformViewResizeRequest, PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
        if (this.platformViewsController2.getPlatformViewById(platformViewResizeRequest.viewId) != null) {
            return;
        }
        this.channelHandler.resize(platformViewResizeRequest, platformViewBufferResized);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void setDirection(int i, int i2) {
        if (this.platformViewsController2.getPlatformViewById(i) != null) {
            this.channelHandler2.setDirection(i, i2);
        } else {
            this.channelHandler.setDirection(i, i2);
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformViewsChannel.PlatformViewsHandler
    public void synchronizeToNativeViewHierarchy(boolean z) {
        this.channelHandler.synchronizeToNativeViewHierarchy(z);
    }

    @Override // io.flutter.plugin.platform.PlatformViewsAccessibilityDelegate
    public boolean usesVirtualDisplay(int i) {
        return this.platformViewsController2.getPlatformViewById(i) != null ? this.platformViewsController2.usesVirtualDisplay(i) : this.platformViewsController.usesVirtualDisplay(i);
    }

    public PlatformViewsControllerDelegator(PlatformViewsController platformViewsController, PlatformViewsController2 platformViewsController2) {
        this(platformViewsController, platformViewsController2, platformViewsController.channelHandler, platformViewsController2.channelHandler);
    }
}
