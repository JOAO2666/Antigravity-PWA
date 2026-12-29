package android.webkit;
import android.content.Intent;
import android.net.Uri;
public class WebChromeClient {
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
        return false;
    }
    public static abstract class FileChooserParams {
        public static final int MODE_OPEN_MULTIPLE = 1;
        public abstract int getMode();
        public abstract String[] getAcceptTypes();
        public abstract Intent createIntent();
        public static Uri[] parseResult(int resultCode, Intent data) { return null; }
    }
}
