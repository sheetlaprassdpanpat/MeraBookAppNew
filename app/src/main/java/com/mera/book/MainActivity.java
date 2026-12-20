package com.mera.book;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public class MainActivity extends Activity {
  protected void onCreate(Bundle b) {
    super.onCreate(b);
    TextView t = new TextView(this);
    t.setText("Mera Book App");
    t.setTextSize(28);
    t.setPadding(40,40,40,40);
    setContentView(t);
  }
}
