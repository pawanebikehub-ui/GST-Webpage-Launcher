package in.pawan.gstlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.content.ActivityNotFoundException;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String GST_URL =
        "https://services.gst.gov.in/services/searchtp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        openGSTWebsite();
    }

    private void openGSTWebsite() {

        Intent intent = new Intent(
            Intent.ACTION_VIEW,
            Uri.parse(GST_URL)
        );

        intent.setPackage("com.android.chrome");

        try {
            startActivity(intent);

        } catch (ActivityNotFoundException e) {

            intent.setPackage(null);

            try {
                startActivity(intent);
            } catch (ActivityNotFoundException ex) {
                Toast.makeText(
                    this,
                    "No browser installed!",
                    Toast.LENGTH_LONG
                ).show();
            }
        }

        finish();
    }
}
