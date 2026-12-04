/*
 * Android 版 window.webkit.messageHandlers 兼容层（SOL-536）。
 *
 * 本地 H5（flashcard、swipe-flashcard、exam-prep）只调用 iOS 的
 * window.webkit.messageHandlers.<Name>.postMessage(message)。Android 在页面开始加载时注入本脚本，
 * 为每个注册的 handler 建同名对象，把消息序列化成 JSON 字符串转给 addJavascriptInterface 注入的
 * Java 对象，H5 不需要为 Android 改协议。原生回调 H5 的方式与 iOS 相同（evaluateJavascript）。
 *
 * 下面两个占位符（handler 名数组、Java 对象名）由 WebkitBridgeScripts.buildShim 在运行时替换，
 * 注释里不要再写占位符原文，模板中每个占位符只出现一次。
 */
(function () {
  var handlerNames = __HANDLER_NAMES__;
  var nativeName = __NATIVE_OBJECT__;
  var w = window;
  if (!w.webkit) { w.webkit = {}; }
  if (!w.webkit.messageHandlers) { w.webkit.messageHandlers = {}; }
  w.__solvelyAndroidBridge = true;
  handlerNames.forEach(function (name) {
    if (w.webkit.messageHandlers[name]) { return; }
    w.webkit.messageHandlers[name] = {
      postMessage: function (message) {
        var payload;
        try {
          payload = JSON.stringify(message === undefined ? null : message);
        } catch (e) {
          if (w.console && w.console.warn) { w.console.warn('[webkit-shim] unserializable message for ' + name); }
          return;
        }
        var target = w[nativeName];
        if (!target || typeof target.postMessage !== 'function') {
          if (w.console && w.console.warn) { w.console.warn('[webkit-shim] native bridge missing for ' + name); }
          return;
        }
        target.postMessage(name, payload);
      }
    };
  });
})();
