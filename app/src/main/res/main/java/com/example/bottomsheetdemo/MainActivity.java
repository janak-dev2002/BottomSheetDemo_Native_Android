package com.example.bottomsheetdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button showBottomSheetButton = findViewById(R.id.show_bottom_sheet_button);
        showBottomSheetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBottomSheetDialog();
            }
        });
    }

    private void showBottomSheetDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View bottomSheetView = getLayoutInflater().inflate(R.layout.bottom_sheet_layout, null);
        bottomSheetDialog.setContentView(bottomSheetView);

        // Set up action card click listeners
        setupActionCards(bottomSheetView, bottomSheetDialog);

        // Set up button click listeners
        Button dismissButton = bottomSheetView.findViewById(R.id.dismiss_button);
        if (dismissButton != null) {
            dismissButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });
        }

        Button secondaryButton = bottomSheetView.findViewById(R.id.secondary_button);
        if (secondaryButton != null) {
            secondaryButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Learn More clicked! Check Material Design 3 guidelines.", Toast.LENGTH_LONG).show();
                }
            });
        }

        bottomSheetDialog.show();
    }

    private void setupActionCards(View bottomSheetView, BottomSheetDialog dialog) {
        // Get all action cards and set click listeners
        View[] actionCards = {
            bottomSheetView.findViewById(R.id.action_card_1),
            bottomSheetView.findViewById(R.id.action_card_2),
            bottomSheetView.findViewById(R.id.action_card_3),
            bottomSheetView.findViewById(R.id.action_card_4)
        };

        String[] actionMessages = {
            "Information card clicked! 📋",
            "Completed tasks viewed! ✅",
            "Favorites accessed! ⭐",
            "Settings opened! ⚙️"
        };

        for (int i = 0; i < actionCards.length; i++) {
            if (actionCards[i] != null) {
                final int index = i;
                actionCards[i].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MainActivity.this, actionMessages[index], Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }
    }
}
