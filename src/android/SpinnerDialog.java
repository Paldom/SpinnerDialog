package hu.dpal.phonegap.plugins;

import java.util.Stack;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.widget.ProgressBar;

public class SpinnerDialog extends CordovaPlugin {

	private final Stack<ProgressDialog> spinners = new Stack<ProgressDialog>();

	@Override
	public boolean execute(String action, JSONArray args, final CallbackContext callbackContext) throws JSONException {
		if (action.equals("show")) {
			final String title = args.isNull(0) ? null : args.getString(0);
			final String message = args.isNull(1) ? null : args.getString(1);
			final boolean isFixed = args.getBoolean(2);

			cordova.getActivity().runOnUiThread(new Runnable() {
				@Override
				public void run() {
					show(title, message, isFixed, callbackContext);
				}
			});
			return true;
		}

		if (action.equals("hide")) {
			cordova.getActivity().runOnUiThread(new Runnable() {
				@Override
				public void run() {
					if (!spinners.empty()) {
						spinners.pop().dismiss();
					}
					callbackContext.success();
				}
			});
			return true;
		}

		return false;
	}

	private void show(String title, String message, boolean isFixed, CallbackContext callbackContext) {
		Activity activity = cordova.getActivity();
		if (activity.isFinishing() || activity.isDestroyed()) {
			return;
		}

		ProgressDialog spinner = isFixed ? new CallbackProgressDialog(activity, callbackContext) : new ProgressDialog(activity);
		spinner.setTitle(title);
		spinner.setMessage(message);
		spinner.setIndeterminate(true);
		spinner.setOnCancelListener(new DialogInterface.OnCancelListener() {
			@Override
			public void onCancel(DialogInterface dialog) {
				dismissAll();
			}
		});

		boolean hasText = title != null || message != null;
		if (!hasText) {
			spinner.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		}
		spinner.show();
		if (!hasText) {
			spinner.setContentView(new ProgressBar(activity));
		}
		spinners.push(spinner);
	}

	private void dismissAll() {
		while (!spinners.empty()) {
			spinners.pop().dismiss();
		}
	}

	@Override
	public void onDestroy() {
		dismissAll();
		super.onDestroy();
	}

}
