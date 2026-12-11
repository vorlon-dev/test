package com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js;

import com.pichillilorenzo.flutter_inappwebview_android.content_blocker.AbstractC1137a;
import com.pichillilorenzo.flutter_inappwebview_android.types.PluginScript;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserScriptInjectionTime;
import java.util.Set;
import p000.t93;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class InterceptAjaxRequestJS {
    public static final String INTERCEPT_AJAX_REQUEST_JS_PLUGIN_SCRIPT_GROUP_NAME = "IN_APP_WEBVIEW_INTERCEPT_AJAX_REQUEST_JS_PLUGIN_SCRIPT";

    public static String FLAG_VARIABLE_FOR_INTERCEPT_ONLY_ASYNC_AJAX_REQUESTS_JS_SOURCE() {
        return yk3.m11641b("._interceptOnlyAsyncAjaxRequests", new StringBuilder());
    }

    public static String FLAG_VARIABLE_FOR_ON_AJAX_PROGRESS() {
        return yk3.m11641b("._useOnAjaxProgress", new StringBuilder());
    }

    public static String FLAG_VARIABLE_FOR_ON_AJAX_READY_STATE_CHANGE() {
        return yk3.m11641b("._useOnAjaxReadyStateChange", new StringBuilder());
    }

    public static String FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE() {
        return yk3.m11641b("._useShouldInterceptAjaxRequest", new StringBuilder());
    }

    public static PluginScript INTERCEPT_AJAX_REQUEST_JS_PLUGIN_SCRIPT(Set<String> set, boolean z, boolean z2, boolean z3) {
        return new PluginScript(INTERCEPT_AJAX_REQUEST_JS_PLUGIN_SCRIPT_GROUP_NAME, INTERCEPT_AJAX_REQUEST_JS_SOURCE(z2, z3), UserScriptInjectionTime.AT_DOCUMENT_START, null, true, set, z);
    }

    public static String INTERCEPT_AJAX_REQUEST_JS_SOURCE(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("(function(ajax) {  var w = (window.top == null || window.top === window) ? window : window.top;  w.");
        sb.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sb.append(" = true;  w.");
        sb.append(FLAG_VARIABLE_FOR_ON_AJAX_READY_STATE_CHANGE());
        sb.append(" = ");
        sb.append(z);
        sb.append(";  w.");
        sb.append(FLAG_VARIABLE_FOR_ON_AJAX_PROGRESS());
        sb.append(" = ");
        sb.append(z2);
        sb.append(";  var send = ajax.prototype.send;  var open = ajax.prototype.open;  var setRequestHeader = ajax.prototype.setRequestHeader;  ajax.prototype._flutter_inappwebview_url = null;  ajax.prototype._flutter_inappwebview_method = null;  ajax.prototype._flutter_inappwebview_isAsync = null;  ajax.prototype._flutter_inappwebview_user = null;  ajax.prototype._flutter_inappwebview_password = null;  ajax.prototype._flutter_inappwebview_password = null;  ajax.prototype._flutter_inappwebview_already_onreadystatechange_wrapped = false;  ajax.prototype._flutter_inappwebview_request_headers = {};  function convertRequestResponse(request, callback) {    if (request.response != null && request.responseType != null) {      switch (request.responseType) {        case 'arraybuffer':          callback(new Uint8Array(request.response));          return;        case 'blob':          const reader = new FileReader();          reader.addEventListener('loadend', function() {              callback(new Uint8Array(reader.result));          });          reader.readAsArrayBuffer(blob);          return;        case 'document':          callback(request.response.documentElement.outerHTML);          return;        case 'json':          callback(request.response);          return;      };    }    callback(null);  };  ajax.prototype.open = function(method, url, isAsync, user, password) {    isAsync = (isAsync != null) ? isAsync : true;    this._flutter_inappwebview_url = url;    this._flutter_inappwebview_method = method;    this._flutter_inappwebview_isAsync = isAsync;    this._flutter_inappwebview_user = user;    this._flutter_inappwebview_password = password;    this._flutter_inappwebview_request_headers = {};    open.call(this, method, url, isAsync, user, password);  };  ajax.prototype.setRequestHeader = function(header, value) {    this._flutter_inappwebview_request_headers[header] = value;    setRequestHeader.call(this, header, value);  };  function handleEvent(e) {    var w = (window.top == null || window.top === window) ? window : window.top;    if (w.");
        sb.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sb.append(" === false || w.");
        sb.append(FLAG_VARIABLE_FOR_ON_AJAX_PROGRESS());
        sb.append(" == null || w.");
        sb.append(FLAG_VARIABLE_FOR_ON_AJAX_PROGRESS());
        sb.append(" === false) {      return;    }    var self = this;    if (w.");
        sb.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sb.append(" == null || w.");
        sb.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sb.append(" == true) {      var headers = this.getAllResponseHeaders();      var responseHeaders = {};      if (headers != null) {        var arr = headers.trim().split(/[\\r\\n]+/);        arr.forEach(function (line) {          var parts = line.split(': ');          var header = parts.shift();          var value = parts.join(': ');          responseHeaders[header] = value;        });      }      convertRequestResponse(this, function(response) {        var ajaxRequest = {          method: self._flutter_inappwebview_method,          url: self._flutter_inappwebview_url,          isAsync: self._flutter_inappwebview_isAsync,          user: self._flutter_inappwebview_user,          password: self._flutter_inappwebview_password,          withCredentials: self.withCredentials,          headers: self._flutter_inappwebview_request_headers,          readyState: self.readyState,          status: self.status,          responseURL: self.responseURL,          responseType: self.responseType,          response: response,          responseText: (self.responseType == 'text' || self.responseType == '') ? self.responseText : null,          responseXML: (self.responseType == 'document' && self.responseXML != null) ? self.responseXML.documentElement.outerHTML : null,          statusText: self.statusText,          responseHeaders, responseHeaders,          event: {            type: e.type,            loaded: e.loaded,            lengthComputable: e.lengthComputable,            total: e.total          }        };        window.");
        StringBuilder sbM2632a = AbstractC1137a.m2632a(sb, ".callHandler('onAjaxProgress', ajaxRequest).then(function(result) {          if (result != null) {            switch (result) {              case 0:                self.abort();                return;            };          }        });      });    }  };  ajax.prototype.send = function(data) {    var self = this;    var w = (window.top == null || window.top === window) ? window : window.top;    var canBeIntercepted = self._flutter_inappwebview_isAsync || w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_INTERCEPT_ONLY_ASYNC_AJAX_REQUESTS_JS_SOURCE());
        sbM2632a.append(" === false;    if (canBeIntercepted && (w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sbM2632a.append(" == null || w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sbM2632a.append(" == true)) {      if (w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_ON_AJAX_READY_STATE_CHANGE());
        sbM2632a.append(" === true && !this._flutter_inappwebview_already_onreadystatechange_wrapped) {        this._flutter_inappwebview_already_onreadystatechange_wrapped = true;        var realOnreadystatechange = this.onreadystatechange;        this.onreadystatechange = function() {          var w = (window.top == null || window.top === window) ? window : window.top;          if (w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sbM2632a.append(" == null || w.");
        sbM2632a.append(FLAG_VARIABLE_FOR_SHOULD_INTERCEPT_AJAX_REQUEST_JS_SOURCE());
        sbM2632a.append(" == true) {            var headers = this.getAllResponseHeaders();            var responseHeaders = {};            if (headers != null) {              var arr = headers.trim().split(/[\\r\\n]+/);              arr.forEach(function (line) {                var parts = line.split(': ');                var header = parts.shift();                var value = parts.join(': ');                responseHeaders[header] = value;              });            }            convertRequestResponse(this, function(response) {              var ajaxRequest = {                method: self._flutter_inappwebview_method,                url: self._flutter_inappwebview_url,                isAsync: self._flutter_inappwebview_isAsync,                user: self._flutter_inappwebview_user,                password: self._flutter_inappwebview_password,                withCredentials: self.withCredentials,                headers: self._flutter_inappwebview_request_headers,                readyState: self.readyState,                status: self.status,                responseURL: self.responseURL,                responseType: self.responseType,                response: response,                responseText: (self.responseType == 'text' || self.responseType == '') ? self.responseText : null,                responseXML: (self.responseType == 'document' && self.responseXML != null) ? self.responseXML.documentElement.outerHTML : null,                statusText: self.statusText,                responseHeaders: responseHeaders              };              window.");
        StringBuilder sbM2632a2 = AbstractC1137a.m2632a(sbM2632a, ".callHandler('onAjaxReadyStateChange', ajaxRequest).then(function(result) {                if (result != null) {                  switch (result) {                    case 0:                      self.abort();                      return;                  };                }                if (realOnreadystatechange != null) {                  realOnreadystatechange();                }              });            });          } else if (realOnreadystatechange != null) {            realOnreadystatechange();          }        };      }      this.addEventListener('loadstart', handleEvent);      this.addEventListener('load', handleEvent);      this.addEventListener('loadend', handleEvent);      this.addEventListener('progress', handleEvent);      this.addEventListener('error', handleEvent);      this.addEventListener('abort', handleEvent);      this.addEventListener('timeout', handleEvent);      ");
        t93.m9967b(".convertBodyRequest(data).then(function(data) {        var ajaxRequest = {          data: data,          method: self._flutter_inappwebview_method,          url: self._flutter_inappwebview_url,          isAsync: self._flutter_inappwebview_isAsync,          user: self._flutter_inappwebview_user,          password: self._flutter_inappwebview_password,          withCredentials: self.withCredentials,          headers: self._flutter_inappwebview_request_headers,          responseType: self.responseType        };        window.", sbM2632a2);
        StringBuilder sbM2632a3 = AbstractC1137a.m2632a(sbM2632a2, ".callHandler('shouldInterceptAjaxRequest', ajaxRequest).then(function(result) {          if (result != null) {            switch (result) {              case 0:                self.abort();                return;            };            if (result.data != null && !");
        t93.m9967b(".isString(result.data) && result.data.length > 0) {              var bodyString = ", sbM2632a3);
        t93.m9967b(".arrayBufferToString(result.data);              if (", sbM2632a3);
        t93.m9967b(".isBodyFormData(bodyString)) {                var formDataContentType = ", sbM2632a3);
        t93.m9967b(".getFormDataContentType(bodyString);                if (result.headers != null) {                  result.headers['Content-Type'] = result.headers['Content-Type'] == null ? formDataContentType : result.headers['Content-Type'];                } else {                  result.headers = { 'Content-Type': formDataContentType };                }              }            }            if (", sbM2632a3);
        sbM2632a3.append(JavaScriptBridgeJS.JAVASCRIPT_UTIL_VAR_NAME());
        sbM2632a3.append(".isString(result.data) || result.data == null) {              data = result.data;            } else if (result.data.length > 0) {              data = new Uint8Array(result.data);            }            self.withCredentials = result.withCredentials;            if (result.responseType != null && self._flutter_inappwebview_isAsync) {              self.responseType = result.responseType;            };            for (var header in result.headers) {              var value = result.headers[header];              var flutter_inappwebview_value = self._flutter_inappwebview_request_headers[header];              if (flutter_inappwebview_value == null) {                self._flutter_inappwebview_request_headers[header] = value;              } else {                self._flutter_inappwebview_request_headers[header] += ', ' + value;              }              setRequestHeader.call(self, header, value);            };            if ((self._flutter_inappwebview_method != result.method && result.method != null) ||                (self._flutter_inappwebview_url != result.url && result.url != null) ||                (self._flutter_inappwebview_isAsync != result.isAsync && result.isAsync != null) ||                (self._flutter_inappwebview_user != result.user && result.user != null) ||                (self._flutter_inappwebview_password != result.password && result.password != null)) {              self.abort();              self.open(result.method, result.url, result.isAsync, result.user, result.password);            }          }          send.call(self, data);        });      });    } else {      send.call(this, data);    }  };})(window.XMLHttpRequest);");
        return sbM2632a3.toString();
    }

    public static PluginScript createInterceptOnlyAsyncAjaxRequestsPluginScript(boolean z) {
        return new PluginScript(INTERCEPT_AJAX_REQUEST_JS_PLUGIN_SCRIPT_GROUP_NAME, "window." + FLAG_VARIABLE_FOR_INTERCEPT_ONLY_ASYNC_AJAX_REQUESTS_JS_SOURCE() + " = " + z + ";", UserScriptInjectionTime.AT_DOCUMENT_START, null, true, null, false);
    }
}
