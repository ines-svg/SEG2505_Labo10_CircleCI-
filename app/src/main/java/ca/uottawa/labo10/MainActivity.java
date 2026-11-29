package ca.uottawa.labo10;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int count;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        count = state == null ? 0 : state.getInt("count", 0);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        TextView title = new TextView(this);
        title.setText("SEG 2505 - Laboratoire 10");
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        TextView counter = new TextView(this);
        counter.setTextSize(20);
        counter.setText(Counter.message(count));
        Button button = new Button(this);
        button.setText("Ajouter un clic");
        button.setOnClickListener(view -> {
            count++;
            counter.setText(Counter.message(count));
        });
        layout.addView(title);
        layout.addView(counter);
        layout.addView(button);
        setContentView(layout);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt("count", count);
        super.onSaveInstanceState(state);
    }
}
