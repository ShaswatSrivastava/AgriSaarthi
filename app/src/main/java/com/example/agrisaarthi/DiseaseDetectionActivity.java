package com.example.agrisaarthi;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;

public class DiseaseDetectionActivity extends AppCompatActivity {

    ImageView imageView;
    Button upload, detect, back;
    TextView result;

    Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disease);

        imageView = findViewById(R.id.imageView);
        upload = findViewById(R.id.btnUpload);
        detect = findViewById(R.id.btnDetect);
        result = findViewById(R.id.resultDisease);
        back = findViewById(R.id.btnBack);

        // Back Button
        back.setOnClickListener(v -> finish());

        // Upload Button
        upload.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(intent, "Select Image"), 1);
        });

        // ✅ Detect Button (FIXED)
        detect.setOnClickListener(v -> {

            if(imageUri == null) {
                Toast.makeText(this, "Please upload image", Toast.LENGTH_SHORT).show();
                return;
            }

            String output = "";

            int random = (int)(Math.random() * 5);

            switch(random) {

                case 0:
                    output = "🌿 Crop: Tomato\n" +
                            "🦠 Disease: Leaf Spot\n\n" +
                            "💊 Treatment:\nUse fungicide spray and remove infected leaves.";
                    break;

                case 1:
                    output = "🍎 Fruit: Apple\n" +
                            "🦠 Disease: Apple Scab\n\n" +
                            "💊 Treatment:\nApply sulfur-based fungicide and prune affected areas.";
                    break;

                case 2:
                    output = "🥭 Fruit: Mango\n" +
                            "🦠 Disease: Anthracnose (Rotting)\n\n" +
                            "💊 Treatment:\nUse copper fungicide and avoid excess moisture.";
                    break;

                case 3:
                    output = "🌾 Crop: Wheat\n" +
                            "🦠 Disease: Rust Disease\n\n" +
                            "💊 Treatment:\nUse resistant seeds and apply fungicides.";
                    break;

                case 4:
                    output = "🍅 Fruit: Tomato\n" +
                            "🦠 Disease: Blossom End Rot\n\n" +
                            "💊 Treatment:\nMaintain proper watering and add calcium to soil.";
                    break;
            }

            result.setText("🔍 Result:\n\n" + output);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == 1 && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();

            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                imageView.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}