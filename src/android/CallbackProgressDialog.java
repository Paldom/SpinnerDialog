package hu.dpal.phonegap.plugins;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.MotionEvent;

/** A spinner that stays open, and reports each tap and each Back press. */
class CallbackProgressDialog extends ProgressDialog {

	private final CallbackContext callbackContext;

	CallbackProgressDialog(Context context, CallbackContext callbackContext) {
		super(context);
		this.callbackContext = callbackContext;
		setCancelable(false);
	}

	private void sendCallback() {
		PluginResult result = new PluginResult(PluginResult.Status.OK);
		result.setKeepCallback(true);
		callbackContext.sendPluginResult(result);
	}

	@Override
	public void onBackPressed() {
		sendCallback();
	}

	@Override
	public boolean onTouchEvent(MotionEvent event) {
		if (event.getAction() == MotionEvent.ACTION_DOWN) {
			sendCallback();
			return true;
		}
		return false;
	}

	@Override
	protected void onStop() {
		super.onStop();
		// Makes the web view forget the callback without calling it.
		callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.NO_RESULT));
	}

}
